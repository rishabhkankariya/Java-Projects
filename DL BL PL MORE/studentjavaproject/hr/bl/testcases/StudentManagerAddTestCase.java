import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.enums.*;
import java.util.*;
import java.text.*;
import java.math.*;
class StudentManagerAddTestCase
{
 public static void main(String gg[])
 {
  try
  {
    String name ="Rishabh Kankariya";
    DepartmentInterface department = new Department();
    department.setCode(3);
    Date dateOfBirth = new Date();
    String address ="ujjain";
    String religion ="jain";
    boolean isFromMp =true;
    BigDecimal Fee = new BigDecimal("100000");
    String panNumber="A123457";
    String aadharCardNumber="U123457";
    StudentInterface student;
    student = new Student();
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
    studentManager.addStudent(student);
    System.out.printf("Student Added With Student Id. %s\n",student.getStudentId());    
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