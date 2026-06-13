import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class DepartmentManagerGetByDepartmentTitleTestCase
{
 public static void main(String gg[])
 {
  String title = gg[0];
  try
  {
  DepartmentManagerInterface departmentManager;
  departmentManager = DepartmentManager.getDepartmentManager();
  
  DepartmentInterface department;
  department = departmentManager.getByDepartmentTitle(title);
  System.out.printf("Title %s Code %d",department.getTitle(),department.getCode());
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}