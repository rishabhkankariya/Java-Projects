import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.enums.*;
import java.text.*;
import java.math.*;
import java.util.*;
public class StudentAddTestCase
{
  public static void main(String gg[])
  {
    String studentName = gg[0];
    int departmentCode = Integer.parseInt(gg[1]);
    SimpleDateFormat sdf;
    sdf = new SimpleDateFormat("dd/MM/yyyy");      
    Date dateOfBirth = null;
    try
    {
      dateOfBirth = sdf.parse(gg[2]);   
    }catch(ParseException pe)
    {
     System.out.println(pe.getMessage());
     return;
    }
    char gender = gg[3].charAt(0); 
    String studentAddress=gg[4];
    String studentReligion=gg[5];
    boolean isFromMp = Boolean.parseBoolean(gg[6]);
    BigDecimal studentFees = new BigDecimal(gg[7]);
    String panNumber = gg[8]; 
    String aadharCardNumber = gg[9];
    try
    {
      StudentDTOInterface studentDTO;
      studentDTO = new StudentDTO(); 
      studentDTO.setStudentName(studentName);
      studentDTO.setDepartmentCode(departmentCode);
      studentDTO.setStudentDateOfBirth(dateOfBirth);
      if(gender=='M')
      {
       studentDTO.setStudentGender(GENDER.MALE);
      }
      if(gender=='F')
      {
       studentDTO.setStudentGender(GENDER.FEMALE);
      }
      studentDTO.setStudentAddress(studentAddress);
      studentDTO.setStudentReligion(studentReligion);
      studentDTO.setStudentIsFromMp(isFromMp);
      studentDTO.setStudentFee(studentFees);
      studentDTO.setPanNumber(panNumber);
      studentDTO.setAadharCardNumber(aadharCardNumber);
      
      StudentDAOInterface studentDAO;
      studentDAO = new StudentDAO();
      studentDAO.add(studentDTO);
   
      System.out.println("Student added with Student Id as : "+studentDTO.getStudentId());
     }catch(DAOException daoException)
      { 
        System.out.println(daoException.getMessage());
      }
  }
}