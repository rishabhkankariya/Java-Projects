import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class StudentIsDepartmentAllotedTestCase
{
  public static void main(String gg[])
  {
    int departmentCode = Integer.parseInt(gg[0]);
    try
    {
      StudentDAOInterface studentDAO;
      studentDAO = new StudentDAO();
      System.out.println("Student with department Code : "+departmentCode+" exists : "+studentDAO.isDepartmentAlloted(departmentCode));
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}