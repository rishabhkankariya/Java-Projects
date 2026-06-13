import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
public class DepartmentGetByCodeTestCase
{
  public static void main(String gg[])
  {
   int code = Integer.parseInt(gg[0]);
    try
    {
    DepartmentDTOInterface departmentDTO;
    DepartmentDAOInterface departmentDAO;
    departmentDAO = new DepartmentDAO();
    departmentDTO = departmentDAO.getByDepartmentCode(code);
    System.out.printf("Code :%d ,Title %s\n",departmentDTO.getDepartmentCode(),departmentDTO.getDepartmentName());   
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
  }
}