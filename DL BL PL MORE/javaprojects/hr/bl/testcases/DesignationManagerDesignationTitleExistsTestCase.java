import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class DesignationManagerDesignationTitleExistsTestCase
{
 public static void main(String gg[])
 {
  String title = gg[0];
  try
  {
  DesignationManagerInterface designationManager;
  designationManager = DesignationManager.getDesignationManager();
  
  DesignationInterface designation;
  designation = designationManager.getDesignationByTitle(title);
  System.out.println(title +" Exists: " +designationManager.designationTitleExists(title));
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}