import java.awt.*;
import java.awt.event.*;

class CloseButtonHandler extends WindowAdapter
{
 public void windowClosing(WindowEvent ev)
 {
  System.out.println("Window Closing Got Called");
  System.exit(0);
 }
}
class awt7_3 extends Frame
{
 awt7_3() 
 {
  super("Window Event Programming Example");
  CloseButtonHandler cbh = new CloseButtonHandler();
  addWindowListener(cbh);
  setLayout(new FlowLayout());
  setLocation(300,250);
  setSize(500,600);
  setVisible(true);
 }
}
class awt7_3psp
{
 public static void main(String gg[]) 
 {
  awt7_3 a = new awt7_3();
 }
}