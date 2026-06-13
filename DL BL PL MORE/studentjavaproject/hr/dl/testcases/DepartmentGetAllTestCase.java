import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
public class DepartmentGetAllTestCase
{
  public static void main(String gg[])
  {
    try
    {
    DepartmentDAOInterface departmentDAO;
    departmentDAO = new DepartmentDAO();
    Set<DepartmentDTOInterface> departments;
    departments = departmentDAO.getAll();
    departments.forEach((departmentDTO)->{
    System.out.printf("DepartmentCode : %d , DepartmentName %s\n",departmentDTO.getDepartmentCode(),departmentDTO.getDepartmentName());
    });
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
  }
}