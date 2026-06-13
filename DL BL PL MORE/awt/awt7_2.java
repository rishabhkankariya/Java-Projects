import java.awt.*;
import java.awt.event.*;

class awt7_2 extends Frame implements WindowListener
{
 awt7_2() 
 {
  super("Window Event Programming Example");
  addWindowListener(this);
  setLayout(new FlowLayout());
  setLocation(300,250);
  setSize(500,600);
  setVisible(true);
 }
 public void windowOpened(WindowEvent ev)
 {
  System.out.println("Window Opened Got Called");
 }
 public void windowActivated(WindowEvent ev)
 {
  System.out.println("Window Activated Got Called");
 }
 public void windowIconified(WindowEvent ev)
 {
  System.out.println("Window Iconified Got Called");
 }
 public void windowDeiconified(WindowEvent ev)
 {
  System.out.println("Window Deiconified Got Called");
 }
 public void windowClosed(WindowEvent ev)
 {
  System.out.println("Window Closed Got Called");
 }
 public void windowClosing(WindowEvent ev)
 {
  System.out.println("Window Closing Got Called");
  System.exit(0);
 }
 public void windowDeactivated(WindowEvent ev)
 {
  System.out.println("Window Deactivated Got Called");
 }
}
class awt7_2psp
{
 public static void main(String gg[]) 
 {
  awt7_2 a = new awt7_2();
 }
}