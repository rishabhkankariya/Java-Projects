import java.awt.*;
import java.awt.event.*;

class MyOwnDrawingPad extends Canvas
{
 private int LastX,LastY;
 MyOwnDrawingPad()
 {
  //setBackground(new Color(120,100,120));
  setBackground(Color.black);
  setForeground(Color.red);
 }
 public boolean mouseDown(Event e,int x,int y)
 {
   LastX = x;
   LastY = y; 
   return true;
 }
 public boolean mouseDrag(Event e,int x,int y)
 {
   Graphics g = getGraphics();
   g.drawLine(LastX,LastY,x,y);
   LastX = x;
   LastY = y;  
   return true;
 }
}
class awt10_1 extends Frame 
{
 private MyOwnDrawingPad mopd;
 awt10_1()
 {
   mopd = new MyOwnDrawingPad();
   setLayout(new BorderLayout());
   add(mopd,BorderLayout.CENTER);
   setLocation(100,100);
   setSize(600,600);
   setVisible(true);
 } 
}
class awt10_1psp
{
 public static void main(String gg[])
 {
  awt10_1 a = new awt10_1();
 }
}