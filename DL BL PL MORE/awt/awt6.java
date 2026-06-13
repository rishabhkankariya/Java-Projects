import java.awt.*;
import java.awt.event.*;
class awt6 extends Frame implements ActionListener
{
 private Button b1,b2;
 private Label l1; 
 awt6()
 {
  super("My First Event Programming Example");
  b1 = new Button("One");
  b2 = new Button("Two");
  l1 = new Label("                       "); 
  
  b1.addActionListener(this); // (this) is of type awt6
  b2.addActionListener(this); // (this) is of type awt6
  //parameter variable of addActioneListener is type of awt6
  //hence awt6 had to implements ActionListener
  setLayout(new FlowLayout());
  add(b1);
  add(b2);
  add(l1);
  setLocation(300,250);
  setSize(500,100);
  setVisible(true);
 }
 // the following method has been decalared in ActionListener
 // Since We Are Implementing ActionListener
 // We Have to provie the implementation of 
 // action performed with ActionEvent as Parameter.
 public void actionPerformed(ActionEvent ev)
 {
  if(ev.getSource()==b1)
  {
    l1.setText("One Clicked");
    System.out.println("Button With Text As One got Called");
  }
  if(ev.getSource()==b2)
  {
    l1.setText("Two Clicked");
    System.out.println("Button With Text As Two got Called");
  }
  // System.out.println("Action Performed got Called");
 } 
}
class awt6psp
{
 public static void main(String gg[])
 {
   awt6 a = new awt6();   
 }
}