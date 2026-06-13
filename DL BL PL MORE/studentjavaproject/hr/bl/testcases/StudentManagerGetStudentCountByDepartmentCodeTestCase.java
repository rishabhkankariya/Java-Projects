import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class StudentManagerGetStudentCountByDepartmentCodeTestCase
{
 public static void main(String gg[])
 {
  int departmentCode = Integer.parseInt(gg[0]);
  try
  {
   StudentManagerInterface EmployeeManager;
   EmployeeManager = StudentManager.getStudentManager();

   System.out.println("Number Of Student Against Department: "+EmployeeManager.getStudentCountByDepartmentCode(departmentCode));
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}