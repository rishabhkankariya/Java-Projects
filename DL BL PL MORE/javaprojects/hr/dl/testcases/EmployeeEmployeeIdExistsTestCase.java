import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class EmployeeEmployeeIdExistsTestCase
{
  public static void main(String gg[])
  {
    String employeeId = gg[0];
    try
    {
      System.out.println("Employee Id. : "+ employeeId +" exists : "+ new EmployeeDAO().EmployeeIdExists(employeeId));
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}