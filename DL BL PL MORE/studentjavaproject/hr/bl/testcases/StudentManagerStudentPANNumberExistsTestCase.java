import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class StudentManagerStudentPANNumberExistsTestCase
{
 public static void main(String gg[])
 {
  String panNumber = gg[0];
  try
  {
   StudentManagerInterface studentManager;
   studentManager =  StudentManager.getStudentManager();
   System.out.printf(panNumber +" Exists: " +studentManager.studentPANNumberExists(panNumber));
  }catch(BLException blException)
   {
   List<String>properties = blException.getProperties();
   properties.forEach((property)->{
   System.out.println(blException.getException(property));
   });
   }
  }
}