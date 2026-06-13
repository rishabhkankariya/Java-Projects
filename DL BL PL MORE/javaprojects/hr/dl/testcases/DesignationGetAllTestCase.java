import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
public class DesignationGetAllTestCase
{
  public static void main(String gg[])
  {
    try
    {
    DesignationDAOInterface designationDAO;
    designationDAO = new DesignationDAO();
    Set<DesignationDTOInterface> designations;
    designations = designationDAO.getAll();
    designations.forEach((designationDTO)->{
    System.out.printf("Code : %d , Title %s\n",designationDTO.getCode(),designationDTO.getTitle());
    });
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
  }
}