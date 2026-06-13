import java.awt.*;
class HeadingPanel extends Panel
{
 private Label l1; 
 HeadingPanel()
 {
  l1 = new Label("Student (Add Module)");
  setLayout(new GridLayout(1,3));
  add(new Label("           "));
  add(l1);
  add(new Label("           "));
 } 
}
class GenderPanel extends Panel
{
 private CheckboxGroup cg;
 private Checkbox r1,r2;
 
 GenderPanel()
 {
  cg = new CheckboxGroup();
  r1 = new Checkbox("Male",cg,true);
  r2 = new Checkbox("Female",cg,false);
  setLayout(new GridLayout(1,3));
  add(r1);
  add(r2);
 }
}
class ButtonPanel extends Panel
{
 private Button b1,b2;
  
 ButtonPanel()
 {
  b1 = new Button("Save");
  b2 = new Button("Cancel");
  setLayout(new GridLayout(2,5));
  add(new Label("      "));
  add(b1);
  add(new Label("      "));
  add(b2);
  add(new Label("      "));

  add(new Label("      "));
  add(new Label("      "));
  add(new Label("      "));
  add(new Label("      "));
  add(new Label("      "));
 }
}
class InputPanel extends Panel
{
 private Label l1,l2,l3,l4,l5,l6;
 private TextField t1,t2;
 private Choice c1;
 private List lst1;
 private Checkbox cb1;
 private GenderPanel gp; 
 InputPanel() 
 { 
  l1 =new Label("RollNumber");
  t1 =new TextField(10);

  l2 =new Label("Name"); 
  t2 =new TextField(10);

  l3 =new Label("City"); 
  c1 =new Choice();
  c1.add("Ujjain");
  c1.add("Indore");
  c1.add("Dewas");
  c1.add("Mumbai");

  l4 =new Label("Hobbies");
  lst1 = new List(4,true);
  lst1.add("Swimming");
  lst1.add("Reading");
  lst1.add("Dancing");
  lst1.add("Movies");
  lst1.add("Dancing");
  lst1.add("Programming");
  lst1.add("origami");
  lst1.add("Cooking");


  l5 = new Label("Indian");
  cb1 = new Checkbox();
  
  l6 = new Label("Gender");
  gp = new GenderPanel();     
  
  setLayout(new GridLayout(6,2));
  add(l1);
  add(t1); 
  add(l2);
  add(t2);
  add(l3);
  add(c1);
  add(l4);
  add(lst1);
  add(l5);
  add(cb1);
  add(l6);
  add(gp);
 }
}
class awt5 extends Frame
{
 private HeadingPanel hp;
 private InputPanel ip;
 private ButtonPanel bp;

 awt5() 
 {
  hp = new HeadingPanel();
  ip = new InputPanel();
  bp = new ButtonPanel();
 
  BorderLayout bl =new BorderLayout();
  setLayout(bl);
      
  add(hp,BorderLayout.NORTH);
  add(ip,BorderLayout.CENTER);
  add(bp,BorderLayout.SOUTH);
  
  add(new Label("        "),BorderLayout.EAST); 
  add(new Label("        "),BorderLayout.WEST);
  setLocation(300,50);
  setSize(500,350);
  setVisible(true);
 }
}
class awt5psp
{
 public static void main(String gg[])
 {
  awt5 a = new awt5();
 }
}