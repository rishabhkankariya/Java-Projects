import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dto.*;
import com.imagine.machines.hr.dl.dao.*;

public class DepartmentGetByDepartmentNameTestCase
{
  public static void main(String gg[])
  {
   String DepartmentName = gg[0];
   try
   {
    DepartmentDTOInterface departmentDTO;
    DepartmentDAOInterface departmentDAO;
    departmentDAO = new DepartmentDAO();  
    departmentDTO = departmentDAO.getByDepartmentName(DepartmentName);
    System.out.printf("DepartmentName: %s,DepartmentCode : %d\n",departmentDTO.getDepartmentName(),departmentDTO.getDepartmentCode());    
   }catch(DAOException daoException)
    {
      System.out.println(daoException.getMessage());
    }
  }
}