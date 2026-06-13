import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class EmployeeManagerEmployeePANNumberExistsTestCase
{
 public static void main(String gg[])
 {
  String panNumber = gg[0];
  try
  {
   EmployeeManagerInterface employeeManager;
   employeeManager =  EmployeeManager.getEmployeeManager();
   System.out.printf(panNumber +" Exists: " +employeeManager.employeePANNumberExists(panNumber));
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}