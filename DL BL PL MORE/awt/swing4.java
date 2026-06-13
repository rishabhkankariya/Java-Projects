import java.awt.*;
import java.io.*;
import javax.swing.*;
import java.awt.event.*;
class swing4 extends JFrame
{
 private Container container;
 private JButton b1,b2,b3,b4,b5;
 swing4()
 {
  container = getContentPane();
  container.setLayout(new FlowLayout());
  //following line for desktop dimensions
  b1 = new JButton(new ImageIcon("icon1.png"));
  b2 = new JButton(new ImageIcon("icon2.jpg"));
  b3 = new JButton("OPEN");
  b4 = new JButton("CLOSE");
  b5 = new JButton("Save As");
  container.add(b1);
  container.add(b2);
  container.add(b3);
  container.add(b4);
  container.add(b5);
  addListeners();
  Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
  int width =1000;
  int height = 560;
  setSize(width,height);
  int x =(d.width/2)-(width/2);
  int y =(d.height/2)-(height/2);
  setLocation(x,y);
  setVisible(true); 
  setDefaultCloseOperation(EXIT_ON_CLOSE); 
 }
 private void addListeners()
 {
  b1.addActionListener(new ActionListener(){
  public void actionPerformed(ActionEvent ev)
  {
   JOptionPane.showMessageDialog(swing4.this,"SOME MESSAGE");
  }
  });
  b2.addActionListener(new ActionListener(){
  public void actionPerformed(ActionEvent ev)
  {
   JOptionPane.showMessageDialog(swing4.this,"SOME MESSAGE","cool",JOptionPane.PLAIN_MESSAGE);
  }
  });
  b3.addActionListener(new ActionListener(){
  public void actionPerformed(ActionEvent ev)
  {
   JPanel p1 = new JPanel();
   p1.add(new JLabel("Success!"));
   p1.setBorder(BorderFactory.createLineBorder(Color.green,2));
   JOptionPane.showMessageDialog(swing4.this,p1,"Great",JOptionPane.WARNING_MESSAGE);
  }
  });
  b4.addActionListener(new ActionListener(){
  public void actionPerformed(ActionEvent ev)
  {
   int SelectedOption = JOptionPane.showConfirmDialog(swing4.this,"NICE","HOME",JOptionPane.YES_NO_OPTION);
   if(SelectedOption == JOptionPane.YES_OPTION) 
   {
    System.out.println("Yes Your Are Clicking");
    DoSomething();   
   }
   if(SelectedOption == JOptionPane.NO_OPTION)
   {
    System.out.println("Nope Your Are Not Clicking");
    System.exit(0);
   }
  }
  }); 
  b5.addActionListener(new ActionListener(){
  public void actionPerformed(ActionEvent ev)
  {
   JFileChooser jfc = new JFileChooser();
   jfc.setAcceptAllFileFilterUsed(false);
   jfc.setCurrentDirectory(new File("."));
   jfc.addChoosableFileFilter(new javax.swing.filechooser.FileFilter(){
    public boolean accept(File file)
    {
      if(file.isDirectory()) return true;
      if(file.getName().endsWith(".java")) return true;
      return false;
    }
    public String getDescription()
    {
     return "Java Filter";
    }
   });
   int selectedOption = jfc.showSaveDialog(swing4.this);
   if(selectedOption == jfc.APPROVE_OPTION)
   {
    File file = jfc.getSelectedFile();
    System.out.println(file.getAbsolutePath());
   }
   else
   {
    System.out.println("You Are Not Saving The File");
    System.exit(0);
   } 
  }
  }); 
 }
 private void DoSomething()
 {
   JPanel p1 = new JPanel();
   p1.add(new JLabel("ENTERED INTO CHAT SECTION WELCOME"));
   p1.setBorder(BorderFactory.createLineBorder(Color.green,2));
   JOptionPane.showMessageDialog(swing4.this,p1,"Great",JOptionPane.WARNING_MESSAGE);
 }
}
class swing4psp
{
 public static void main(String gg[])
 {
   swing4 s = new swing4(); 
 }
}