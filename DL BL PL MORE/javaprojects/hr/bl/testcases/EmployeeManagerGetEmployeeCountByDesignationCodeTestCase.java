import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class EmployeeManagerGetEmployeeCountByDesignationCodeTestCase
{
 public static void main(String gg[])
 {
  int designationCode = Integer.parseInt(gg[0]);
  try
  {
   EmployeeManagerInterface employeeManager;
   employeeManager = EmployeeManager.getEmployeeManager();

   System.out.println("Number Of Employee Against Designation: "+employeeManager.getEmployeeCountByDesignationCode(designationCode));
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}