import java.awt.*;
import java.awt.event.*;

class awt11 extends Frame
{
 private MenuBar mb;
 private Menu fileMenu ,editMenu;
 private Menu formatMenu ,viewMenu ,helpMenu ,zoomMenu;
 private MenuItem cutMenuItem ,copyMenuItem ,pasteMenuItem;
 private MenuItem newMenuItem ,openMenuItem ,saveMenuItem;
 private MenuItem wordWrapMenuItem , fontMenuItem; 
 private MenuItem zoomInMenuItem , zoomOutMenuItem;
 private MenuItem statusMenuItem;
 private MenuItem helpMenuItem ,aboutMenuItem;
 
 awt11()
 {
   newMenuItem = new MenuItem("New");
   openMenuItem = new MenuItem("Open");
   saveMenuItem = new MenuItem("Save");
   fileMenu = new Menu("File");
   fileMenu.add(newMenuItem);
   fileMenu.add(openMenuItem);
   fileMenu.add(saveMenuItem);
   
   cutMenuItem = new MenuItem("Cut");
   copyMenuItem = new MenuItem("Copy");
   pasteMenuItem = new MenuItem("Paste");
   editMenu = new Menu("Edit");
   editMenu.add(cutMenuItem);
   editMenu.add(copyMenuItem);
   editMenu.add(pasteMenuItem);
 
   statusMenuItem = new MenuItem("Status");
   zoomInMenuItem = new MenuItem("Zoom In");
   zoomOutMenuItem = new MenuItem("Zoom Out");
   zoomMenu = new Menu("Zoom");
   zoomMenu.add(zoomInMenuItem);
   zoomMenu.add(zoomOutMenuItem);
  
   viewMenu = new Menu("View"); 
   viewMenu.add(zoomMenu);
   viewMenu.add(statusMenuItem); 
   
   mb = new MenuBar();
   mb.add(fileMenu);
   mb.add(editMenu);
   mb.add(viewMenu);
   addListeners();
   setMenuBar(mb);
   setLocation(100,100);
   setSize(600,600);
   setVisible(true);
   setDefaultCloseOperation(EXIT_ON_CLOSE);
 }
  public void addListeners()
  {
    newMenuItem.addActionListener(new ActionListener(){
    public void actionPerformed(ActionEvent ev)
    {
     System.out.println("Do Something Related to new Option");
    }
   });
  }
}
class awt11psp
{
 public static void main(String gg[])
 {
  awt11 a = new awt11();
 }
}