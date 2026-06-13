import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.enums.*;
import java.util.*;
import java.text.*;
import java.math.*;
class StudentManagerUpdateTestCase
{
 public static void main(String gg[])
 {
  try
  {
    String studentId = "A10000001";
    String name ="YASH Ji";
    DepartmentInterface department = new Department();
    department.setCode(3);
    Date dateOfBirth = new Date();
    String address ="130-B Manchhaman Colony Ujjain";
    String religion ="JAIN";
    boolean isFromMp =true;
    BigDecimal Fee = new BigDecimal("100000");
    String panNumber="A12346";
    String aadharCardNumber="U12346";
    StudentInterface student;
    student = new Student();
    student.setStudentId(studentId);
    student.setStudentName(name); 
    student.setDepartment(department);
    student.setStudentDateOfBirth(dateOfBirth);
    student.setStudentGender(GENDER.MALE);
    student.setStudentAddress(address);
    student.setStudentReligion(religion);
    student.setStudentIsFromMp(isFromMp);
    student.setStudentFee(Fee);
    student.setPanNumber(panNumber);
    student.setAadharCardNumber(aadharCardNumber);
    StudentManagerInterface studentManager;
    studentManager = StudentManager.getStudentManager();
    studentManager.updateStudent(student);
    System.out.println("Student Updated");    
  }catch(BLException blException)
   {
    if(blException.hasGenericException()) System.out.println(blException.getGenericException());
     List<String> properties =blException.getProperties();
     for(String property:properties)
     {
      System.out.println(blException.getException(property));
     }
   }
 }
}