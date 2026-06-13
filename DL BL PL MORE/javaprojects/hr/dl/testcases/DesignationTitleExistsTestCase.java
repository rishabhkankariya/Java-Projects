import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
public class DesignationTitleExistsTestCase
{
  public static void main(String gg[])
  {
   String title = gg[0];
    try
    {
    DesignationDAOInterface designationDAO;
    designationDAO = new DesignationDAO();
    System.out.printf(title+" exists :"+designationDAO.titleExists(title));
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
  }
}