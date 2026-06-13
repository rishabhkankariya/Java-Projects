import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import java.util.*;
class EmployeeManagerRemoveTestCase
{
 public static void main(String gg[])
 {
  String employeeId = gg[0];
  try
  {
    EmployeeManagerInterface employeeManager;
    employeeManager = EmployeeManager.getEmployeeManager(); 
    employeeManager.removeEmployee(employeeId);
    System.out.println("Employee Removed!!\n");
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