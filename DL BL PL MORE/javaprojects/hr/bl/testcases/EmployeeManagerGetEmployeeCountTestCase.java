import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class  EmployeeManagerGetEmployeeCountTestCase
{
 public static void main(String gg[])
 {
  try
  {
    EmployeeManagerInterface  employeeManager;
    employeeManager =  EmployeeManager.getEmployeeManager();
    System.out.println("Number Of  Employee: "+ employeeManager.getEmployeeCount());
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}