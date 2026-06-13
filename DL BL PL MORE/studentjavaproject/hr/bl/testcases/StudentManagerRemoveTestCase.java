import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import java.util.*;
class StudentManagerRemoveTestCase
{
 public static void main(String gg[])
 {
  String studentId = gg[0];
  try
  {
    StudentManagerInterface studentManager;
    studentManager = StudentManager.getStudentManager(); 
    studentManager.removeStudent(studentId);
    System.out.println("Student Removed!!\n");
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