import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class EmployeeGetByCountTestCase
{
  public static void main(String gg[])
  {
    try
    {
    System.out.println("Number of Employees : "+new EmployeeDAO().getCount());
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}