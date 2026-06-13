import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class  StudentManagerGetStudentCountTestCase
{
 public static void main(String gg[])
 {
  try
  {
    StudentManagerInterface  studentManager;
    studentManager =  StudentManager.getStudentManager();
    System.out.println("Number Of  Student: "+ studentManager.getStudentCount());
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}