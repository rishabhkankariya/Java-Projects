import com.imagine.machines.hr.bl.interfaces.managers.*; 
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import java.util.*;

class StudentManagerGetStudentByDepartmentCodeTestCase
{
 public static void main(String gg[])
 { 
  int departmentCode = Integer.parseInt(gg[0]); 
  try
  {
   StudentManagerInterface studentManager;
   studentManager = StudentManager.getStudentManager();
   Set <StudentInterface>students;
   students = studentManager.getStudentByDepartmentCode(departmentCode);
   students.forEach((student)->{
   System.out.println("Student Id: "+student.getStudentId());
   System.out.println("Student Name: "+student.getStudentName());
   System.out.println("Student Department Code: "+student.getDepartment().getCode());
   System.out.println("Student Department Title: "+student.getDepartment().getTitle());
   System.out.println("Student Date of Birth: "+student.getStudentDateOfBirth());
   System.out.println("Student Gender: "+student.getStudentGender());
   System.out.println("Student Address: "+student.getStudentAddress());
   System.out.println("Student Religion: "+student.getStudentReligion());
   System.out.println("Student isFromMp: "+student.getStudentIsFromMp());
   System.out.println("Student Fee: "+student.getStudentFee());
   System.out.println("Student PAN Number: "+student.getPanNumber());
   System.out.println("Student Aadhar Card Number: "+student.getAadharCardNumber());
   System.out.println("***********************************");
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