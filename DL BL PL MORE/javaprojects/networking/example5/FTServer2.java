import java.net.*;
import java.io.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
class RequestProcessor extends Thread 
{
    private Socket socket;
    private String id;
    private FTServerFrame fsf;
    RequestProcessor(Socket socket,String id,FTServerFrame fsf) {
        this.id = id;
        this.fsf = fsf;
        this.socket = socket;
        start();
    }

    public void run() {
        try {
            SwingUtilities.invokeLater(new Runnable(){
             public void run()
             {
              fsf.updateLog("Client connected and id alloted is : "+id);
             }
            });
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
            int lof = lengthOfFile;
            SwingUtilities.invokeLater(()->{
              fsf.updateLog("Receiving File: " + fileName + " of length: " + lof);
            });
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
            socket.close();
            SwingUtilities.invokeLater(()->{
             fsf.updateLog("File Saved To " + file.getAbsolutePath());
             fsf.updateLog("Connection with client whose id is : "+id+" closed");
            });
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class FTServer extends Thread
{
    private ServerSocket serverSocket;
    private FTServerFrame fsf;
    FTServer(FTServerFrame fsf) {
        this.fsf = fsf;
    }
    
    public void run()
    {
        try {
            serverSocket = new ServerSocket(5500);
            startListening();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void shutdown()
    {
      try
      {
       serverSocket.close();  
      }catch(Exception e)
       {
         System.out.println(e);         
       }
    }
    private void startListening() {
        try {
            Socket socket;
            RequestProcessor requestProcessor;

            while (true) {
                SwingUtilities.invokeLater(new Thread(){
                public void run()
                {
                 fsf.updateLog("Server Started And is Listening on port 5500");
                }
                });
                socket = serverSocket.accept();
                requestProcessor = new RequestProcessor(socket,UUID.randomUUID().toString(),fsf);
            }
        } catch (Exception e) {
            System.out.println("Server Stopped Listening");
        }
    }
  }
    class FTServerFrame extends JFrame implements ActionListener
    {
     private FTServer server;
     private JButton button;
     private Container container; 
     private JTextArea jta;
     private JScrollPane jsp;
     private boolean serverState = false;
     FTServerFrame()
     {
      container = getContentPane();
      button = new JButton("Start");
      container.setLayout(new BorderLayout());     
      jta = new JTextArea();
      jsp = new JScrollPane(jta,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
      container.add(jsp,BorderLayout.CENTER);
      container.add(button,BorderLayout.SOUTH);
      button.addActionListener(this);
      setLocation(100,100);
      setSize(500,500);
      setVisible(true);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     }
     public void updateLog(String message)
     {
      jta.append(message+"\n");
     }
     public void actionPerformed(ActionEvent ev)
     {
      if(serverState==false)
      {
      server = new FTServer(this);
      server.start();      
      serverState=true;
      button.setText("Stop");
      }
      else
      {     
       server.shutdown();
       serverState=false;
       button.setText("Start"); 
       jta.append("Server Stopped"+"\n");
      }
     } 
     public static void main(String gg[]) {
       FTServerFrame fsf = new FTServerFrame();
     }
}