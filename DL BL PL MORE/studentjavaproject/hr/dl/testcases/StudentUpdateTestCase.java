import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.enums.*;
import java.text.*;
import java.math.*;
import java.util.*;
public class StudentUpdateTestCase
{
  public static void main(String gg[])
  {
    String studentId = gg[0];
    String studentName = gg[1];    
    int departmentCode = Integer.parseInt(gg[2]);  
    SimpleDateFormat sdf;
    sdf = new SimpleDateFormat("dd/MM/yyyy");
    Date studentdateOfBirth = null;
    try
    {
      studentdateOfBirth = sdf.parse(gg[3]);   
    }catch(ParseException pe)
    {
     System.out.println(pe.getMessage());
     return;
    }
    char studentgender = gg[4].charAt(0); 
    String studentAddress=gg[5];
    String studentReligion=gg[6];
    boolean studentIsFromMp = Boolean.parseBoolean(gg[7]);
    BigDecimal studentFee = new BigDecimal(gg[8]);
    String panNumber = gg[9]; 
    String aadharCardNumber = gg[10];
    try
    {
      StudentDTOInterface studentDTO;
      studentDTO = new StudentDTO(); 
      studentDTO.setStudentId(studentId);
      studentDTO.setStudentName(studentName);
      studentDTO.setDepartmentCode(departmentCode);
      studentDTO.setStudentDateOfBirth(studentdateOfBirth);
      if(studentgender=='M')
      {
       studentDTO.setStudentGender(GENDER.MALE);
      }
      if(studentgender=='F')
      {
       studentDTO.setStudentGender(GENDER.FEMALE);
      }
      studentDTO.setStudentAddress(studentAddress);
      studentDTO.setStudentReligion(studentReligion);
      studentDTO.setStudentIsFromMp(studentIsFromMp);
      studentDTO.setStudentFee(studentFee);
      studentDTO.setPanNumber(panNumber);
      studentDTO.setAadharCardNumber(aadharCardNumber);
      
      StudentDAOInterface studentDAO;
      studentDAO = new StudentDAO();
      studentDAO.update(studentDTO);
      System.out.println("Student details Updated");
     }catch(DAOException daoException)
      { 
        System.out.println(daoException.getMessage());
      }
  }
}	