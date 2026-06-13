import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class StudentPanNumberExistsTestCase
{
  public static void main(String gg[])
  {
    String panNumber = gg[0];
    try
    {
      System.out.println("Student Pan Number : "+ panNumber +" exists : "+ new StudentDAO().panNumberExists(panNumber));
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}