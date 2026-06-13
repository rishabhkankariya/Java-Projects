import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class DepartmentManagerGetByDepartmentCodeTestCase
{
 public static void main(String gg[])
 {
  int code = Integer.parseInt(gg[0]);
  try
  {
  DepartmentManagerInterface departmentManager;
  departmentManager = DepartmentManager.getDepartmentManager();
  
  DepartmentInterface department;
  department = departmentManager.getByDepartmentCode(code);
  System.out.printf("DepartmentCode %d DepartmentName %s",department.getCode(),department.getTitle());
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}