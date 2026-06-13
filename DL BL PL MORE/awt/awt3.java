import java.awt.*;
class awt3 extends Frame
{
 private Button b1,b2,b3,b4,b5,b6; 
 awt3()
 {
   super("My third Awt Example");
   b1 = new Button("One");
   b2 = new Button("two");
   b3 = new Button("three"); 
   b4 = new Button("four");
   b5 = new Button("Five");
   
   BorderLayout bl = new BorderLayout();
   setLayout(bl);
   add(b1,BorderLayout.CENTER);
   add(b2,BorderLayout.NORTH);
   add(b3,BorderLayout.SOUTH);
   add(b4,BorderLayout.EAST);
   add(b5,BorderLayout.WEST);
   setLocation(300,200);
   setSize(500,300);
   setVisible(true);
 }
}
class awt3psp
{
 public static void main(String gg[])
 {
  awt3 a = new awt3();
 }
}