import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.enums.*;
import java.util.*;
import java.text.*;
import java.math.*;
class EmployeeManagerAddTestCase
{
 public static void main(String gg[])
 {
  try
  {
    String name ="YASH JAIN";
    DesignationInterface designation = new Designation();
    designation.setCode(2);
    Date dateOfBirth = new Date();
    boolean isIndian =true;
    BigDecimal basicSalary = new BigDecimal("100000");
    String panNumber="A12346";
    String aadharCardNumber="U12346";
    EmployeeInterface employee;
    employee = new Employee();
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
    employeeManager.addEmployee(employee);
    System.out.printf("Employee Added With Employee Id. %s\n",employee.getEmployeeId());    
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