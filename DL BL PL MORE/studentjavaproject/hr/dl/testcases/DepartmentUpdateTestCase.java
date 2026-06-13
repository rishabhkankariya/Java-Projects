import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dto.*;
import com.imagine.machines.hr.dl.dao.*;
public class DepartmentUpdateTestCase
{
  public static void main(String gg[])
  {
   int DepartmentCode = Integer.parseInt(gg[0]);
   String DepartmentName = gg[1];
   try
   {
    DepartmentDTOInterface departmentDTO;
    departmentDTO = new DepartmentDTO();
    
    departmentDTO.setDepartmentCode(DepartmentCode);
    departmentDTO.setDepartmentName(DepartmentName);
    DepartmentDAOInterface departmentDAO;
    departmentDAO = new DepartmentDAO();
    departmentDAO.update(departmentDTO);
    System.out.println("Department updated");    
   }catch(DAOException daoException)
    {
     System.out.println(daoException.getMessage());
    }
  }
}