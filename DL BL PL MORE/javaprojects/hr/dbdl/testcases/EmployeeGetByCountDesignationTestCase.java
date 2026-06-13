import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class EmployeeGetByCountDesignationTestCase
{
  public static void main(String gg[])
  {
    int designationCode = Integer.parseInt(gg[0]);
    try
    {
    System.out.println("Number of Employees : "+new EmployeeDAO().getCountByDesignation(designationCode));
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}