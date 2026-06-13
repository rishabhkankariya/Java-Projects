import java.awt.*;
import java.awt.event.*;

class awt8 extends Frame implements ItemListener
{
 private Checkbox cb1;
 private Checkbox cb2;
 private TextArea ta;
   
 awt8() 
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
  cb1.addItemListener(this);
  cb2.addItemListener(this);
  addWindowListener(new WindowAdapter(){
  public void windowClosing(WindowEvent ev){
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
 public void itemStateChanged(ItemEvent ev)
 {
   if(ev.getItemSelectable()==cb1)
   {
    System.out.println("State 0f Reading Changed To: "+cb1.getState());
   }
   if(ev.getItemSelectable()==cb2)
   {
    System.out.println("State 0f Cooking Changed To: "+cb2.getState());
   }
   updateStates();
 }
}
class awt8psp
{
 public static void main(String gg[]) 
 {
  awt8 a = new awt8();
 }
}