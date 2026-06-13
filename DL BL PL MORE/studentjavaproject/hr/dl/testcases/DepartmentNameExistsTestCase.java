import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
public class DepartmentNameExistsTestCase
{
  public static void main(String gg[])
  {
   String DepartmentName = gg[0];
    try
    {
    DepartmentDAOInterface departmentDAO;
    departmentDAO = new DepartmentDAO();
    System.out.printf(DepartmentName+" exists : "+departmentDAO.departmentNameExists(DepartmentName));
  }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
  }
}