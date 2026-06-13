import java.awt.*;
import javax.swing.*;

class swing2 extends JFrame
{
 private JTable table;
 private JScrollPane jsp;
 private Object data[][]; 
 private String title[];
 private Container container;
 swing2()
 {
  populateDataStructures();
  table = new JTable(data,title);
  Font font = new Font("Courier",Font.PLAIN,24);
  table.setFont(font);
  table.setRowHeight(30);
  jsp = new JScrollPane(table,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
  container = getContentPane();
  container.setLayout(new BorderLayout());
  container.add(jsp);
  //following line for desktop dimensions
  Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
  int width = 600;
  int height = 600;
  setSize(width,height);
  int x =(d.width/2)-(width/2);
  int y =(d.height/2)-(height/2);
  setLocation(x,y);
  setVisible(true); 
  setDefaultCloseOperation(EXIT_ON_CLOSE); 
 }
 private void populateDataStructures() 
 {
   title = new String[3];
   title[0] = "S.No";
   title[1] = "Roll Number";
   title[2] = "Name";
   
   data = new Object[4][3];
   data[0][0] =1;//autoboxing 1 will be wrapped in Integer Object
   data[0][1] =101; //autoBoxing
   data[0][2] ="Rohit";
      
   data[1][0] =2;//autoboxing 2 will be wrapped in Integer Object
   data[1][1] =102;
   data[1][2] ="Gopal";
    
   data[2][0] =3;//autoboxing 3 will be wrapped in Integer Object
   data[2][1] =103;
   data[2][2] ="Sammer";
   
   data[3][0] =4;//autoboxing 4 will be wrapped in Integer Object
   data[3][1] =104;
   data[3][2] ="Vansh";
 }
}
class swing2psp
{
 public static void main(String gg[])
 {
   swing2 s = new swing2(); 
 }
}