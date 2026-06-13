import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class DesignationManagerGetDesignationCountTestCase
{
 public static void main(String gg[])
 {
  try
  {
   DesignationManagerInterface designationManager;
   designationManager = DesignationManager.getDesignationManager();

   System.out.println("Number Of Designation: "+designationManager.getDesignationCount());
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}