import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class DepartmentManagerGetDepartmentCountTestCase
{
 public static void main(String gg[])
 {
  try
  {
   DepartmentManagerInterface departmentManager;
   departmentManager = DepartmentManager.getDepartmentManager();

   System.out.println("Number Of Department: "+departmentManager.getDepartmentCount());
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}