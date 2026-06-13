import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
public class DepartmentCodeExistsTestCase
{
  public static void main(String gg[])
  {
    int DepartmentCode = Integer.parseInt(gg[0]);
   try
   {
    DepartmentDAOInterface departmentDAO;
    departmentDAO = new DepartmentDAO();
    System.out.println(DepartmentCode+" exists :"+departmentDAO.departmentCodeExists(DepartmentCode));
   }catch(DAOException daoexception) 
    {
      System.out.println(daoexception.getMessage());
    }
  }
}