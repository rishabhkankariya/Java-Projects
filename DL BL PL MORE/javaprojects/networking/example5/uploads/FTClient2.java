import java.net.*;
import java.io.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.table.*;
import java.util.*;

class FileUploadEvent {
    private String uploaderId;
    private File file;
    private long numberOfBytesUploaded;

    public FileUploadEvent() {
        this.uploaderId = null;
        this.file = null;
        this.numberOfBytesUploaded = 0;
    }

    public void setUploaderId(String uploaderId) {
        this.uploaderId = uploaderId;
    }

    public String getUploaderId() {
        return this.uploaderId;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public File getFile() {
        return file;
    }

    public void setNumberOfBytesUploaded(long numberOfBytesUploaded) {
        this.numberOfBytesUploaded = numberOfBytesUploaded;
    }

    public long getNumberOfBytesUploaded() {
        return this.numberOfBytesUploaded;
    }
}

interface FileUploadListener {
    public void fileUploadStatusChanged(FileUploadEvent fileUploadEvent);
}

class FileModel extends AbstractTableModel {
    private ArrayList<File> files;

    FileModel() {
        this.files = new ArrayList<>();
    }

    public ArrayList<File> getFiles() {
        return files;
    }

    public int getRowCount() {
        return this.files.size();
    }

    public int getColumnCount() {
        return 2;
    }

    public String getColumnName(int c) {
        if (c == 0) return "S.No";
        return "File";
    }

    public Class getColumnClass(int c) {
        if (c == 0) return Integer.class;
        return String.class;
    }

    public boolean isCellEditable(int r, int c) {
        return false;
    }

    public Object getValueAt(int r, int c) {
        if (c == 0) return (r + 1);
        return this.files.get(r).getAbsolutePath();
    }

    public void add(File file) {
        this.files.add(file);
        fireTableDataChanged();
    }
}

class FTClientFrame extends JFrame {
    private String host;
    private int portNumber;
    private FileSelectionPanel fileSelectionPanel;
    private FileUploadViewPanel fileUploadViewPanel;
    private Container container;

    FTClientFrame(String host, int portNumber) {
        this.host = host;
        this.portNumber = portNumber;
        fileSelectionPanel = new FileSelectionPanel();
        fileUploadViewPanel = new FileUploadViewPanel();
        container = getContentPane();
        container.setLayout(new GridLayout(1, 2));
        container.add(fileSelectionPanel);
        container.add(fileUploadViewPanel);
        setSize(1200, 600);
        setLocation(10, 20);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    class FileSelectionPanel extends JPanel implements ActionListener {
        private JLabel titleLabel;
        private FileModel model;
        private JTable table;
        private JScrollPane jsp;
        private JButton addFileButton;

        FileSelectionPanel() {
            setLayout(new BorderLayout());
            titleLabel = new JLabel("Selected Files");
            model = new FileModel();
            table = new JTable(model);
            jsp = new JScrollPane(table, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,
            ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            addFileButton = new JButton("Add File");
            addFileButton.addActionListener(this);
            add(titleLabel, BorderLayout.NORTH);
            add(jsp, BorderLayout.CENTER);
            add(addFileButton, BorderLayout.SOUTH);
        }

        public ArrayList<File> getFiles() {
            return model.getFiles();
        }

        public void actionPerformed(ActionEvent ev) {
            JFileChooser jfc = new JFileChooser();
            jfc.setCurrentDirectory(new File("."));
            int selectedOption = jfc.showOpenDialog(this);
            if (selectedOption == JFileChooser.APPROVE_OPTION) {
                File selectedFile = jfc.getSelectedFile();
                model.add(selectedFile);
            }
        }
    }

    class FileUploadViewPanel extends JPanel implements ActionListener, FileUploadListener {
        private JButton uploadFilesButton;
        private JPanel progressPanelsContainer;
        private JScrollPane jsp;
        private ArrayList<ProgressPanel> progressPanels;
        ArrayList<File> files;
        ArrayList<FileUploadThread> fileUploaders;

        FileUploadViewPanel() {
            uploadFilesButton = new JButton("Upload File");
            setLayout(new BorderLayout());
            add(uploadFilesButton, BorderLayout.NORTH);
            uploadFilesButton.addActionListener(this);
        }

        public void actionPerformed(ActionEvent ev) {
            files = fileSelectionPanel.getFiles();
            if (files.size() == 0) {
                JOptionPane.showMessageDialog(FTClientFrame.this, "No files Selected to upload");
                return;
            }
            progressPanelsContainer = new JPanel();
            progressPanelsContainer.setLayout(new GridLayout(files.size(), 1));
            progressPanels = new ArrayList<>();
            fileUploaders = new ArrayList<>();
            String uploaderId;

            for (File file : files) {
                uploaderId = UUID.randomUUID().toString();
                ProgressPanel progressPanel = new ProgressPanel(uploaderId, file);
                progressPanels.add(progressPanel);
                progressPanelsContainer.add(progressPanel);
                FileUploadThread fut = new FileUploadThread(this, uploaderId, file, host, portNumber);
                fileUploaders.add(fut);
            }
            jsp = new JScrollPane(progressPanelsContainer, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,
                    ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
            add(jsp, BorderLayout.CENTER);
            this.revalidate();
            this.repaint();
            for (FileUploadThread fileUploadThread : fileUploaders) {
                fileUploadThread.start();
            }
        }

        public void fileUploadStatusChanged(FileUploadEvent fileUploadEvent) {
            String uploaderId = fileUploadEvent.getUploaderId();
            long numberOfBytesUploaded = fileUploadEvent.getNumberOfBytesUploaded();
            for (ProgressPanel progressPanel : progressPanels) {
                if (progressPanel.getId().equals(uploaderId)) {
                    progressPanel.updateProgressBar(numberOfBytesUploaded);
                    break;
                }
            }
        }

        class ProgressPanel extends JPanel {
            private File file;
            private JLabel fileNameLabel;
            private JProgressBar progressBar;
            private long fileLength;
            private String id;

            public ProgressPanel(String id, File file) {
                this.id = id;
                this.file = file;
                this.fileLength = file.length();
                fileNameLabel = new JLabel("Uploading : " + file.getAbsolutePath());
                progressBar = new JProgressBar(0, 100);
                setLayout(new GridLayout(2, 1));
                add(fileNameLabel);
                add(progressBar);
            }

            public String getId() {
                return id;
            }

            public void updateProgressBar(long bytesUploaded) {
                int percentage = (int) ((bytesUploaded * 100) / fileLength);
                progressBar.setValue(percentage);
                if (percentage == 100) {
                    fileNameLabel.setText("Uploaded : " + file.getAbsolutePath());
                }
            }
        }
    }

    public static void main(String[] gg) {
        new FTClientFrame("localhost", 5500);
    }
}
class FileUploadThread extends Thread {
    private String id;
    File file;
    private String host; 
    private int portNumber; 
    private FileUploadListener fileUploadListener;

    FileUploadThread(FileUploadListener fileUploadListener, String id, File file, String host, int portNumber) {
        this.fileUploadListener = fileUploadListener;
        this.id = id;
        this.file = file;
        this.host = host;
        this.portNumber = portNumber;
    }

    public void run() {
        try {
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
            header[i] = (byte) ',';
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
            Socket socket = new Socket(host, portNumber);
            OutputStream os = socket.getOutputStream();
            os.write(header, 0, 1024);  // Send header
            os.flush();

            InputStream is = socket.getInputStream();
            byte ack[] = new byte[1];
            int bytesReadCount;

            // Wait for acknowledgment after sending the header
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
                long brc = j;

                // Notify the listener of the upload progress
                SwingUtilities.invokeLater(() -> {
                    FileUploadEvent fue = new FileUploadEvent();
                    fue.setUploaderId(id);
                    fue.setFile(file);
                    fue.setNumberOfBytesUploaded(brc); // Report bytes uploaded for this chunk
                    fileUploadListener.fileUploadStatusChanged(fue);
                });
            }
            fis.close();

            // Wait for final acknowledgment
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
