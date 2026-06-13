import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
public class DesignationCodeExistsTestCase
{
  public static void main(String gg[])
  {
   int code = Integer.parseInt(gg[0]);
    try
    {
    DesignationDAOInterface designationDAO;
    designationDAO = new DesignationDAO();
    System.out.printf(code+" exists :"+designationDAO.codeExists(code));
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
  }
}