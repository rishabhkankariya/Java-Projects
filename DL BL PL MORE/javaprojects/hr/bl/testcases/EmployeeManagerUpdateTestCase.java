import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.enums.*;
import java.util.*;
import java.text.*;
import java.math.*;
class EmployeeManagerUpdateTestCase
{
 public static void main(String gg[])
 {
  try
  {
    String employeeId = "A10000002";
    String name ="YASH";
    DesignationInterface designation = new Designation();
    designation.setCode(3);
    Date dateOfBirth = new Date();
    boolean isIndian =true;
    BigDecimal basicSalary = new BigDecimal("20000");
    String panNumber="A123456";
    String aadharCardNumber="U123456";
    EmployeeInterface employee;
    employee = new Employee();
    employee.setEmployeeId(employeeId);
    employee.setName(name); 
    employee.setDesignation(designation);
    employee.setDateOfBirth(dateOfBirth);
    employee.setGender(GENDER.MALE);
    employee.setIsIndian(isIndian);
    employee.setBasicSalary(basicSalary);
    employee.setPANNumber(panNumber);
    employee.setAadharCardNumber(aadharCardNumber);
    EmployeeManagerInterface employeeManager;
    employeeManager = EmployeeManager.getEmployeeManager();
    employeeManager.updateEmployee(employee);
    System.out.println("Employee Updated");    
  }catch(BLException blException)
   {
    if(blException.hasGenericException()) System.out.println(blException.getGenericException());
     List<String> properties =blException.getProperties();
     for(String property:properties)
     {
      System.out.println(blException.getException(property));
     }
   }
 }
}