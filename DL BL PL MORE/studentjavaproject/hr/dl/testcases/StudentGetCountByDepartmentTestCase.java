import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class StudentGetCountByDepartmentTestCase
{
  public static void main(String gg[])
  {
    int departmentCode = Integer.parseInt(gg[0]);
    try
    {
    System.out.println("Number of Students through Department Code: "+new StudentDAO().getCountByDepartment(departmentCode));
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}