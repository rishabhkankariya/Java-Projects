import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dto.*;
import com.imagine.machines.hr.dl.dao.*;

public class DepartmentAddTestCase
{
  public static void main(String gg[])
  {
   String departmentName = gg[0];
   try
   {
    DepartmentDTOInterface departmentDTO;
    departmentDTO = new DepartmentDTO();

    departmentDTO.setDepartmentName(departmentName);
    DepartmentDAOInterface departmentDAO;
    departmentDAO = new DepartmentDAO();
  
    departmentDAO.add(departmentDTO);
    
    System.out.println("Department: "+ departmentName +" added with code as :"+departmentDTO.getDepartmentCode());    
   }catch(DAOException daoException)
    {
      System.out.println(daoException.getMessage());
    }
  }
}