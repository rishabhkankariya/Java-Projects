import java.net.*;
import java.io.*;

class FTClient {
    public static void main(String gg[]) {
        try {
            if (gg.length == 0) {
                System.out.println("Please provide a valid file path as an argument.");
                return;
            }

            String fileName = gg[0];
            File file = new File(fileName);
            if (!file.exists()) {
                System.out.println("file: " + fileName + " does not exist");
                return;
            }
            if (file.isDirectory()) {
                System.out.println(fileName + " is a directory, not a file");
                return;
            }

            long lengthOfFile = file.length();
            String name = file.getName();
            byte header[] = new byte[1024];
            int i;
            long x, k;
            i = 0;
            k = lengthOfFile;

            // Build header
            String lengthString = Long.toString(k);
            for (char c : lengthString.toCharArray()) {
                header[i] = (byte) c;
                i++;
            }
            header[i] = (byte) ','; // Add delimiter
            i++;
            x = name.length();
            int r = 0;
            while (r < x) {
                header[i] = (byte) name.charAt(r);
                i++;
                r++;
            }
            while (i < 1023) {
                header[i] = (byte) 32;
                i++;
            }

            // Connect to server
            Socket socket = new Socket("localhost", 5500);
            OutputStream os = socket.getOutputStream();
            os.write(header, 0, 1024); // Send header
            os.flush();

            InputStream is = socket.getInputStream();
            byte ack[] = new byte[1];
            int bytesReadCount;
            while (true) {
                bytesReadCount = is.read(ack);
                if (bytesReadCount == -1) continue;
                break;
            }

            // Send file content
            FileInputStream fis = new FileInputStream(file);
            int chunkSize = 4096;
            byte bytes[] = new byte[chunkSize];
            int j = 0;
            while (j < lengthOfFile) {
                bytesReadCount = fis.read(bytes);
                os.write(bytes, 0, bytesReadCount);
                os.flush();
                j = j + bytesReadCount;
            }
            fis.close();

            // Wait for final acknowledgment
            while (true) {
                bytesReadCount = is.read(ack);
                if (bytesReadCount == -1) continue;
                break;
            }

            System.out.println("File " + fileName + " uploaded");
            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
