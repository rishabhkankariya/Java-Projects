import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class StudentStudentIdExistsTestCase
{
  public static void main(String gg[])
  {
    String studentId = gg[0];
    try
    {
      System.out.println("Student Id. : "+ studentId +" exists : "+ new StudentDAO().studentIdExists(studentId));
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}