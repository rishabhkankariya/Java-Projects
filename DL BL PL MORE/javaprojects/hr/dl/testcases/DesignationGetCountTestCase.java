import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dao.*;

public class DesignationGetCountTestCase
{
  public static void main(String gg[])
  {
   try
   {
    DesignationDAOInterface designationDAO;
    designationDAO = new DesignationDAO();
    System.out.println("Designation Count : "+designationDAO.getCount());    
   }catch(DAOException daoException)
    {
      System.out.println(daoException.getMessage());
    }
  }
}