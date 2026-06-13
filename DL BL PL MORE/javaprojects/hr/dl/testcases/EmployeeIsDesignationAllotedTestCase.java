import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class EmployeeIsDesignationAllotedTestCase
{
  public static void main(String gg[])
  {
    int designationCode = Integer.parseInt(gg[0]);
    try
    {
      EmployeeDAOInterface employeeDAO;
      employeeDAO = new EmployeeDAO();
      System.out.println("Employee with designation code : "+designationCode+" exists : "+employeeDAO.isDesignationAlloted(designationCode));
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}