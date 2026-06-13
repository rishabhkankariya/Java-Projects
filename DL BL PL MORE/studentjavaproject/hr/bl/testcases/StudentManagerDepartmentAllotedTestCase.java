import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class StudentManagerDepartmentAllotedTestCase
{
 public static void main(String gg[])
 {
  int departmentCode = Integer.parseInt(gg[0]);
  try
  {
   StudentManagerInterface studentManager;
   studentManager = StudentManager.getStudentManager();
   
   System.out.println("Student with department code : "+departmentCode+" exists : "+studentManager.departmentAlloted(departmentCode));
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}