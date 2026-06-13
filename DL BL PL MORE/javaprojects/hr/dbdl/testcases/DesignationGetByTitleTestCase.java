import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dto.*;
import com.imagine.machines.hr.dl.dao.*;

public class DesignationGetByTitleTestCase
{
  public static void main(String gg[])
  {
   String title = gg[0];
  try
   {
    DesignationDTOInterface designationDTO;
    DesignationDAOInterface designationDAO;
    designationDAO = new DesignationDAO();  
    designationDTO = designationDAO.getByTitle(title);
    System.out.printf("Title : %s,code : %d\n",designationDTO.getTitle(),designationDTO.getCode());    
   }catch(DAOException daoException)
    {
      System.out.println(daoException.getMessage());
    }
  }
}