import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import java.util.*;
class DepartmentManagerUpdateTestCase
{
 public static void main(String gg[])
 {
  DepartmentInterface department = new Department();
  department.setCode(2);
  department.setTitle("PRPC");
  try
  {
    DepartmentManagerInterface departmentManager;
    departmentManager = DepartmentManager.getDepartmentManager(); 
    departmentManager.updateDepartment(department);
    System.out.println("Department Updated!!");
  }catch(BLException blException)
   {
    if(blException.hasGenericException())
    {
      System.out.println(blException.getGenericException());
    }
     List<String> properties =blException.getProperties();
     for(String property:properties)
     {
      System.out.println(blException.getException(property));
     }
   }
 }
}