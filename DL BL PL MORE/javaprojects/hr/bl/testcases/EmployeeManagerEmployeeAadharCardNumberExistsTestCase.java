import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class EmployeeManagerEmployeeAadharCardNumberExistsTestCase
{
 public static void main(String gg[])
 {
  String aadharCardNumber = gg[0];
  try
  {
   EmployeeManagerInterface employeeManager;
   employeeManager =  EmployeeManager.getEmployeeManager();
   System.out.printf(aadharCardNumber +" Exists: " +employeeManager.employeeAadharCardNumberExists(aadharCardNumber));
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}