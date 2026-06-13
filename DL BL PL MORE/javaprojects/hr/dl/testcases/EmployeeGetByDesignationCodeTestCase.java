import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class EmployeeGetByDesignationCodeTestCase
{
  public static void main(String gg[])
  {
    int designationCode = Integer.parseInt(gg[0]);
    try
    {
      EmployeeDAOInterface employeeDAO;
      employeeDAO = new EmployeeDAO();
      Set<EmployeeDTOInterface> employees;
      employees = employeeDAO.getByDesignationCode(designationCode);
      SimpleDateFormat simpleDateFormat; 
      simpleDateFormat  = new SimpleDateFormat("dd/MM/yyyy");
      for(EmployeeDTOInterface employeeDTO : employees)
      {
        System.out.println("Employee ID : "+employeeDTO.getEmployeeId());
        System.out.println("Name : "+employeeDTO.getName());
        System.out.println("Designation Code : "+employeeDTO.getDesignationCode());
        System.out.println("Date of Birth : "+simpleDateFormat.format(employeeDTO.getDateOfBirth()));
        System.out.println("Gender : "+employeeDTO.getGender());
        System.out.println("Is Indian : "+employeeDTO.getIsIndian());
        System.out.println("Basic Salary  : "+employeeDTO.getBasicSalary().toPlainString());
        System.out.println("Pan Number : "+employeeDTO.getPANNumber());
        System.out.println("Aadhar Card Number: "+employeeDTO.getAadharCardNumber());
        System.out.println("********************************");
      }
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}