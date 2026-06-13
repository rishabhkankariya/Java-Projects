import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class StudentGetByDepartmentCodeTestCase
{
  public static void main(String gg[])
  {
    int departmentCode=Integer.parseInt(gg[0]);
    try
    {
      StudentDAOInterface studentDAO;
      studentDAO = new StudentDAO();
      Set<StudentDTOInterface> students;
      students = studentDAO.getByDepartmentCode(departmentCode);
      SimpleDateFormat simpleDateFormat; 
      simpleDateFormat  = new SimpleDateFormat("dd/MM/yyyy");
      for(StudentDTOInterface studentDTO : students)
      {
        System.out.println("Student ID : "+studentDTO.getStudentId());
        System.out.println("Student Name : "+studentDTO.getStudentName());
        System.out.println("Student Department Code : "+studentDTO.getDepartmentCode());
        System.out.println("Student Date of Birth : "+simpleDateFormat.format(studentDTO.getStudentDateOfBirth()));
        System.out.println("Student Address : "+studentDTO.getStudentAddress());  
        System.out.println("Student Gender : "+studentDTO.getStudentGender());
        System.out.println("Student Is From Mp : "+studentDTO.getStudentIsFromMp());
        System.out.println("Student Fees: "+studentDTO.getStudentFee().toPlainString());
        System.out.println("Student Pan Number : "+studentDTO.getPanNumber());
        System.out.println("Student Aadhar Card Number: "+studentDTO.getAadharCardNumber());
        System.out.println("********************************");
      }
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}