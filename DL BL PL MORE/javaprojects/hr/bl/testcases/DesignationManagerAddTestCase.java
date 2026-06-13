import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import java.util.*;
class DesignationManagerAddTestCase
{
 public static void main(String gg[])
 {
  DesignationInterface designation = new Designation();
  designation.setTitle("Clerk");
  try
  {
    DesignationManagerInterface designationManager;
    designationManager = DesignationManager.getDesignationManager(); 
    designationManager.addDesignation(designation);
    System.out.println("Designation added with Code as: "+designation.getCode());    
  }catch(BLException blException)
   {
    if(blException.hasGenericException())
    {
      System.out.println(blException.getGenericException());
    }
     List<String> properties =blException.getProperties();
     for(String property:properties)
     {
      System.out.println(blException.getException(property));
     }
   }
 }
}