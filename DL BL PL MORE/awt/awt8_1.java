import java.awt.*;
import java.awt.event.*;

class awt8_1 extends Frame 
{
 private Checkbox cb1;
 private Checkbox cb2;
 private TextArea ta;
   
 awt8_1() 
 {
  super("CheckBox Event Programming Example");
  cb1 = new Checkbox("Reading");
  cb2 = new Checkbox("Cooking");
  ta = new TextArea();

  setLayout(new FlowLayout());
  add(cb1);
  add(cb2);
  add(ta); 
  
  updateStates();
  cb1.addItemListener(new ItemListener(){
  public void itemStateChanged(ItemEvent ev)
  {
   System.out.println("State of Reading Changed to : "+cb1.getState());
   updateStates();
  }
  });
  cb2.addItemListener(new ItemListener(){
  public void itemStateChanged(ItemEvent ev)
  {
   System.out.println("State of Cooking Changed to : "+cb2.getState());
   updateStates();
  }
  });
  addWindowListener(new WindowAdapter(){
  public void windowClosing(WindowEvent ev)
  {
   System.out.println(cb1.getState()+","+cb2.getState());
   System.exit(0);
  }
  });
  setLocation(300,250);
  setSize(500,600);
  setVisible(true);
 }
 public void updateStates()
 {
  ta.setText("");
  if(cb1.getState()) ta.append("Reading : Checked\n");
  else ta.append("Reading : Unchecked\n");
  if(cb2.getState()) ta.append("Cooking : Checked\n");
  else ta.append("Cooking : Unchecked\n");
 }
}
class awt8_1psp
{
 public static void main(String gg[]) 
 {
  awt8_1 a = new awt8_1();
 }
}