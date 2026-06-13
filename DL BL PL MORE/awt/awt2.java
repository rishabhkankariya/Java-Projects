import java.awt.*;
class awt2 extends Frame
{
 private Button b1,b2,b3,b4,b5,b6; 
 awt2()
 {
   super("My Second Awt Example");
   b1 = new Button("One");
   b2 = new Button("two");
   b3 = new Button("three"); 
   b4 = new Button("four");
   b5 = new Button("Five");
   b6 = new Button("Size");
   
   GridLayout gl = new GridLayout(3,3);
   setLayout(gl);
   add(b1);
   add(b2);
   add(b3);
   add(b4);
   add(b5);
   add(b6);
   setLocation(300,200);
   setSize(500,300);
   setVisible(true);
 }
}
class awt2psp
{
 public static void main(String gg[])
 {
  awt2 a = new awt2();
 }
}