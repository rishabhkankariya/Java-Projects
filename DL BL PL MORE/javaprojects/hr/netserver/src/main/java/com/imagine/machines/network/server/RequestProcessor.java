package com.imagine.machines.network.server;
import com.imagine.machines.network.common.*;
import java.net.*;
import java.io.*;
class RequestProcessor extends Thread
{
  private RequestHandlerInterface requestHandler;
  private Socket socket;
  public RequestProcessor(Socket socket,RequestHandlerInterface requestHandler) 
  {
   this.socket=socket;
   this.requestHandler=requestHandler;
   start();
  }
  public void run()
  {
    try {
     InputStream is = socket.getInputStream();
     OutputStream os = socket.getOutputStream();
     int bytesToReceive = 1024;
     byte tmp[] = new byte[1024];
     byte header[] = new byte[1024];
     int bytesReadCount;
     int i, j, k;
     i = 0;
     j = 0;
     while (j < bytesToReceive) {
      bytesReadCount = is.read(tmp);
         if (bytesReadCount == -1) continue;
         for (k = 0; k < bytesReadCount; k++) {
                    header[i] = tmp[k];
                    i++;
                }
                j = j + bytesReadCount;
         }

            int requestLength = 0;
            i = 1;
            j = 1023;

            while (j >= 0) {
                requestLength = requestLength + (header[j] * i);
                i = i * 10;
                j--;
            }

            byte ack[] = new byte[1];
            ack[0] = 1;
            os.write(ack, 0, 1);
            os.flush();

            byte requestBytes[] = new byte[requestLength];
            bytesToReceive = requestLength;
            i = 0;
            j = 0;

            while (j < bytesToReceive) {
                bytesReadCount = is.read(tmp);
                if (bytesReadCount == -1) continue;
                for (k = 0; k < bytesReadCount; k++) {
                    requestBytes[i] = tmp[k];
                    i++;
                }
                j = j + bytesReadCount;
            }

            ByteArrayInputStream bais = new ByteArrayInputStream(requestBytes);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Request request = (Request) ois.readObject();
            Response response= requestHandler.process(request);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(response);
            oos.flush();

            byte objectBytes[] = baos.toByteArray();
            int responseLength = objectBytes.length;
            i = 1023;
            int x = responseLength;
            header = new byte[1024];

            while (x > 0) {
                header[i] = (byte) (x % 10);
                x = x / 10;
                i--;
            }

            os.write(header, 0, 1024);
            os.flush();

            while (true) {
                bytesReadCount = is.read(ack);
                if (bytesReadCount == -1) continue;
                break;
            }

            int bytesToSend = responseLength;
            int chunkSize = 1024;
            j = 0;

            while (j < bytesToSend) {
                if ((bytesToSend - j) < chunkSize) chunkSize = bytesToSend - j;
                os.write(objectBytes, j, chunkSize);
                os.flush();
                j = j + chunkSize;
            }

            while (true) {
                bytesReadCount = is.read(ack);
                if (bytesReadCount == -1) continue;
                break;
            }

            socket.close();
        } catch (Exception e) {
            System.out.println(e);
        }
  }
}