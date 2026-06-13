import java.net.*;
import java.io.*;

class RequestProcessor extends Thread {
    private Socket socket;

    RequestProcessor(Socket socket) {
        this.socket = socket;
        start();
    }

    public void run() {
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

            // Receive header
            while (j < bytesToReceive) {
                bytesReadCount = is.read(tmp);
                if (bytesReadCount == -1) continue;
                for (k = 0; k < bytesReadCount; k++) {
                    header[i] = tmp[k];
                    i++;
                }
                j = j + bytesReadCount;
            }

            // Parse lengthOfFile
            int lengthOfFile = 0;
            i = 0;
            while (header[i] != ',') {
                lengthOfFile = lengthOfFile * 10 + (header[i] - '0'); // Fixed parsing logic
                i++;
            }
            i++;

            // Parse fileName
            StringBuffer sb = new StringBuffer();
            while (i <= 1023) {
                sb.append((char) header[i]);
                i++;
            }
            String fileName = sb.toString().trim();

            System.out.println("Receiving File: " + fileName + " of length: " + lengthOfFile);

            // Ensure the uploads directory exists
            File uploadsDir = new File("uploads");
            if (!uploadsDir.exists()) {
                uploadsDir.mkdirs(); // Create the directory if it does not exist
            }

            // Create file
            File file = new File("uploads" + File.separator + fileName);
            if (file.exists()) file.delete();
            FileOutputStream fos = new FileOutputStream(file);

            // Send acknowledgment
            byte ack[] = new byte[1];
            ack[0] = 1;
            os.write(ack, 0, 1);
            os.flush();

            // Receive file content
            int chunkSize = 4096;
            byte bytes[] = new byte[chunkSize];
            long m = 0;
            while (m < lengthOfFile) {
                bytesReadCount = is.read(bytes);
                if (bytesReadCount == -1) continue;
                fos.write(bytes, 0, bytesReadCount);
                fos.flush();
                m = m + bytesReadCount;
            }
            fos.close();

            // Send final acknowledgment
            ack[0] = 1;
            os.write(ack, 0, 1);
            os.flush();

            System.out.println("File Saved To " + file.getAbsolutePath());
            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class FTServer {
    private ServerSocket serverSocket;

    FTServer() {
        try {
            serverSocket = new ServerSocket(5500);
            startListening();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private void startListening() {
        try {
            Socket socket;
            RequestProcessor requestProcessor;

            while (true) {
                System.out.println("Server is ready to accept request on port 5500");
                socket = serverSocket.accept();
                requestProcessor = new RequestProcessor(socket);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String gg[]) {
        FTServer server = new FTServer();
    }
}
