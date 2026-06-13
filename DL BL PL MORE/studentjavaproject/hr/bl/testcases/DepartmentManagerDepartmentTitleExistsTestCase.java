import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class DepartmentManagerDepartmentTitleExistsTestCase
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
  System.out.printf(title +" Exists: " +departmentManager.departmentTitleExists(title));
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}