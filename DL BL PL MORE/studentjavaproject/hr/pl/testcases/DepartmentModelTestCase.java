import java.awt.*;
import javax.swing.*;
import com.imagine.machines.hr.pl.model.*;
import com.imagine.machines.hr.bl.exceptions.*;
class DepartmentModelTestCase extends JFrame
{
 private JTable tb;
 private JScrollPane jsp;
 private DepartmentModel departmentModel;
 private Container container;
 DepartmentModelTestCase()
 {
  departmentModel = new DepartmentModel();
  tb = new JTable(departmentModel);
  jsp = new JScrollPane(tb,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED); 
  container = getContentPane();
  container.setLayout(new BorderLayout());
  container.add(jsp);
 
  setLocation(100,200);
  setSize(500,400);
  setVisible(true); 
  setDefaultCloseOperation(EXIT_ON_CLOSE);
 }
 public static void main(String gg[])
 {
  DepartmentModelTestCase dmtc = new DepartmentModelTestCase();
 }
}