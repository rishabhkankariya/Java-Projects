import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
public class DepartmentDeleteTestCase
{
  public static void main(String gg[])
  {
   int DepartmentCode = Integer.parseInt(gg[0]);
    try
    {
    DepartmentDAOInterface departmentDAO;
    departmentDAO = new DepartmentDAO();
    departmentDAO.delete(DepartmentCode);
    System.out.printf("Designation Deleted");   
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
  }
}