import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class DesignationManagerGetDesignationsTestCase
{
 public static void main(String gg[])
 {
  try
  {
   DesignationManagerInterface designationManager;
   designationManager = DesignationManager.getDesignationManager();
   Set <DesignationInterface>designations;
   designations = designationManager.getDesignations();
   designations.forEach((designation)->{
     System.out.printf("DesignationCode %d DesignationName %s\n",designation.getCode(),designation.getTitle());
   });
     System.out.println("*******************************");
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}