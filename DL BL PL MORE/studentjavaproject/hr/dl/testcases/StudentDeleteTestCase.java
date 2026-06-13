import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class StudentDeleteTestCase
{
  public static void main(String gg[])
  {
    String studentId = gg[0];
    try
    {
      StudentDAOInterface studentDAO;
      studentDAO = new StudentDAO();
      StudentDTOInterface studentDTO;
      studentDAO.delete(studentId);      
      System.out.println("Student details Deleted");
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}