import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class EmployeeManagerDesignationAllotedTestCase
{
 public static void main(String gg[])
 {
  int designationCode = Integer.parseInt(gg[0]);
  try
  {
   EmployeeManagerInterface employeeManager;
   employeeManager = EmployeeManager.getEmployeeManager();
   
   System.out.println("Employee with designation code : "+designationCode+" exists : "+employeeManager.designationAlloted(designationCode));
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}