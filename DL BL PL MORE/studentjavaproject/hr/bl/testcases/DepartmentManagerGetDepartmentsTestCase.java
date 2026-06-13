import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class DepartmentManagerGetDepartmentsTestCase
{
 public static void main(String gg[])
 {
  try
  {
   DepartmentManagerInterface departmentManager;
   departmentManager = DepartmentManager.getDepartmentManager();
   Set <DepartmentInterface>departments;
   departments = departmentManager.getDepartments();
   departments.forEach((department)->{
     System.out.printf("DepartmentCode %d DepartmentName %s\n",department.getCode(),department.getTitle());
   });
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}