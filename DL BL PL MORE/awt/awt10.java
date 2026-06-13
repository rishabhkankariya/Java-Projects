import java.awt.*;
import java.awt.event.*;

class MyOwnDrawingPad extends Canvas
{
 private int counter = 0;
 public boolean mouseDown(Event e,int x,int y)
 {
   counter++;
   System.out.println(counter+" ");
   return true;
 }
 public boolean mouseDrag(Event e,int x,int y)
 {
   counter++;
   System.out.println(counter+" ");
   return true;
 }
}
class awt10 extends Frame 
{
 private MyOwnDrawingPad mopd;
 awt10()
 {
   mopd = new MyOwnDrawingPad();
   setLayout(new BorderLayout());
   add(mopd,BorderLayout.CENTER);
   setLocation(100,100);
   setSize(600,600);
   setVisible(true);
 } 
}
class awt10psp
{
 public static void main(String gg[])
 {
  awt10 a = new awt10();
 }
}