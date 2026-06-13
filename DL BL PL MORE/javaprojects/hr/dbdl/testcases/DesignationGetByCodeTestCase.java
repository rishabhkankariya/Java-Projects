import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
public class DesignationGetByCodeTestCase
{
  public static void main(String gg[])
  {
   int code = Integer.parseInt(gg[0]);
    try
    {
    DesignationDTOInterface designationDTO;
    DesignationDAOInterface designationDAO;
    designationDAO = new DesignationDAO();
    designationDTO = designationDAO.getByCode(code);
    System.out.printf("Code :%d ,Title %s\n",designationDTO.getCode(),designationDTO.getTitle());   
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
  }
}