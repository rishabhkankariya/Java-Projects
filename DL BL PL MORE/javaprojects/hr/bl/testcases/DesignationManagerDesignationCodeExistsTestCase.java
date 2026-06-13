import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class DesignationManagerDesignationCodeExistsTestCase
{
 public static void main(String gg[])
 {
  int code = Integer.parseInt(gg[0]);
  try
  {
  DesignationManagerInterface designationManager;
  designationManager = DesignationManager.getDesignationManager();
  
  DesignationInterface designation;
  designation = designationManager.getDesignationByCode(code);
  System.out.printf(code +" Exists: " +designationManager.designationCodeExists(code));
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}