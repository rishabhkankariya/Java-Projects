import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class EmployeeDeleteTestCase
{
  public static void main(String gg[])
  {
    String employeeId = gg[0];
    try
    {
      EmployeeDAOInterface employeeDAO;
      employeeDAO = new EmployeeDAO();
      EmployeeDTOInterface employeeDTO;
      employeeDAO.delete(employeeId);      
      System.out.println("Employee Deleted");
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}