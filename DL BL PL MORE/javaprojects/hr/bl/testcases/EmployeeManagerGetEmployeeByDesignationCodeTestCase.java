import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class EmployeeManagerGetEmployeeByDesignationCodeTestCase
{
 public static void main(String gg[])
 { 
  int designationCode = Integer.parseInt(gg[0]); 
  try
  {
   EmployeeManagerInterface employeeManager;
   employeeManager = EmployeeManager.getEmployeeManager();
   Set <EmployeeInterface>employees;
   employees = employeeManager.getEmployeeByDesignationCode(designationCode);
   employees.forEach((employee)->{
   System.out.println("Employee Id: "+employee.getEmployeeId());
   System.out.println("Employee Name: "+employee.getName());
   System.out.println("Employee Designation Code: "+employee.getDesignation().getCode());
   System.out.println("Employee Designation Title: "+employee.getDesignation().getTitle());
   System.out.println("Employee Date of Birth: "+employee.getDateOfBirth());
   System.out.println("Employee Gender: "+employee.getGender());
   System.out.println("Employee IsIndian: "+employee.getIsIndian());
   System.out.println("Employee Basic Salary: "+employee.getBasicSalary());
   System.out.println("Employee PAN Number: "+employee.getPANNumber());
   System.out.println("Employee Aadhar Card Number: "+employee.getAadharCardNumber());
   System.out.println("***********************************");
   });
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}