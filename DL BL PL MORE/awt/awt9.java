import java.awt.*;
import java.awt.event.*;

class awt9 extends Frame implements MouseListener
{
 private TextArea ta;
 private Button b;
   
 awt9() 
 {
  ta = new TextArea();
  b = new Button("Press");
  setLayout(new FlowLayout());
  add(b); 
  b.addMouseListener(this);
  add(ta);
  addWindowListener(new WindowAdapter(){
  public void windowClosing(WindowEvent ev)
  {
   System.exit(0);
  }
  });
  setLocation(300,250);
  setSize(500,600);
  setVisible(true);
 }
 public  void mouseClicked(MouseEvent me)
  {
    ta.append("Click Count :"+me.getClickCount()+"\n");
    ta.append("x on Screen :"+me.getXOnScreen()+"\n");
    ta.append("y on Screen :"+me.getYOnScreen()+"\n");
    ta.append("x :"+me.getX()+"\n");
    ta.append("y :"+me.getY()+"\n");
    if(me.getButton()==me.BUTTON1)
    {
     System.out.println("Button 1 Clicked\n");
    }
    if(me.getButton()==me.BUTTON2)
    {
     System.out.println("Button 2 Clicked\n");
    }
    if(me.getButton()==me.BUTTON3)
    {
     System.out.println("Button 3 Clicked\n");
    }
    System.out.println("mouse Clicked got Called");
  }
  public  void mousePressed(MouseEvent me)
  {
    System.out.println("mouse Pressed got Called");
  }
  public  void mouseReleased(MouseEvent me)
  {
    System.out.println("mouse Released got Called");
  }
  public  void mouseEntered(MouseEvent me)
  {
    System.out.println("mouse Entered got Called");
  }
  public  void mouseExited(MouseEvent me)
  {
    System.out.println("mouse Exited got Called");
  }
}
class awt9psp
{
 public static void main(String gg[]) 
 {
  awt9 a = new awt9();
 }
}