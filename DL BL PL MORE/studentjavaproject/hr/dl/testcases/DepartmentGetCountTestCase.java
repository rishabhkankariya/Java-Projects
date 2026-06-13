import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dao.*;

public class DepartmentGetCountTestCase
{
  public static void main(String gg[])
  {
   try
   {
    DepartmentDAOInterface departmentDAO;
    departmentDAO = new DepartmentDAO();
    System.out.println("Department Count : "+departmentDAO.getCount());    
   }catch(DAOException daoException)
    {
      System.out.println(daoException.getMessage());
    }
  }
}