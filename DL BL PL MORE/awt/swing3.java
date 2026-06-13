import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;
class StudentTableModel extends AbstractTableModel
{
 private Object data[][];
 private String title[];
 StudentTableModel()
 {
  populateDataStructures();
 }
 public int getRowCount()
 {
  return data.length;
 }
 public int getColumnCount() 
 {
  return title.length;
 }
 public String getColumnName(int columnIndex)
 {
  return title[columnIndex];
 }
 public Object getValueAt(int rowIndex,int columnIndex)
 {
  return data[rowIndex][columnIndex];
 }
 public boolean isCellEditable(int rowIndex,int columnIndex)
 {
  return false;
 }
 public Class getColumnClass(int columnIndex)
 {
  Class c = null;
  try
  {
    if(columnIndex==0 || columnIndex ==1)
    {
     c = Class.forName("java.lang.Integer");
    }
    if(columnIndex==2)
    {
     c = Class.forName("java.lang.String");
    }
  }catch(Exception e)
   {
    System.out.println(e); //this Should Never Happen
   }
  return c;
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
class swing3 extends JFrame
{
 private JTable table;
 private JScrollPane jsp;
 private StudentTableModel studentTableModel;
 private Container container;
 swing3()
 {
  studentTableModel = new StudentTableModel();
  table = new JTable(studentTableModel);
  Font font = new Font("Courier",Font.PLAIN,24);
  table.setFont(font);
  table.setRowHeight(30);
  JTableHeader header = table.getTableHeader();
  header.setFont(new Font("Cooper", Font.BOLD, 18));
  table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
  header.setResizingAllowed(false);
  header.setReorderingAllowed(false);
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
}
class swing3psp
{
 public static void main(String gg[])
 {
   swing3 s = new swing3(); 
 }
}