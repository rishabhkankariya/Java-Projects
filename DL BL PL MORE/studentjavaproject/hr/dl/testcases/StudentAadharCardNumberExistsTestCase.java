import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.text.*;
public class StudentAadharCardNumberExistsTestCase
{
  public static void main(String gg[])
  {
    String aadharCardNumber = gg[0];
    try
    {
      System.out.println("Student Aadhar Card Number: "+ aadharCardNumber +" exists : "+ new StudentDAO().aadharCardNumberExists(aadharCardNumber));
    }catch(DAOException daoexception) 
     {
      System.out.println(daoexception.getMessage());
     }
   }
}