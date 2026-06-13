package com.imagine.machines.hr.dl.dao;
import java.util.*;
import java.math.*;
import java.io.*;
import java.text.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.dto.*;
import com.imagine.machines.enums.*;
public class StudentDAO implements StudentDAOInterface
{
 private static final String FILE_NAME="student.data";
 public void add(StudentDTOInterface studentDTO) throws DAOException
 {
  if(studentDTO==null) throw new DAOException("Student is Null");
  String studentId;
  String studentName = studentDTO.getStudentName();
  if(studentName==null) throw new DAOException("Student Name is Null");
  studentName=studentName.trim();
  if(studentName.length()==0) throw new DAOException("Length of Name is Zero");
  
  int departmentCode=studentDTO.getDepartmentCode();
  if(departmentCode<=0) throw new DAOException("Invalid Department Code: "+departmentCode);
  
  DepartmentDAOInterface departmentDAO;
  departmentDAO = new DepartmentDAO();
  
  boolean isDepartmentCodeValid = departmentDAO.departmentCodeExists(departmentCode);
  if(isDepartmentCodeValid == false) throw new DAOException("Invalid Department Code: "+departmentCode);
  
  Date dateOfBirth = studentDTO.getStudentDateOfBirth();
  if(dateOfBirth==null) throw new DAOException("Date Of Birth is Null");
   
  char gender = studentDTO.getStudentGender();
  
  String studentAddress = studentDTO.getStudentAddress();
  if(studentAddress==null) throw new DAOException("Student Address is Null");
  studentAddress=studentAddress.trim();
  if(studentAddress.length()==0) throw new DAOException("Length of Address is Zero");
  
  String studentReligion = studentDTO.getStudentReligion(); 
  if(studentReligion==null) throw new DAOException("Student Religion is Null");
  studentReligion=studentReligion.trim();
  if(studentReligion.length()==0) throw new DAOException("Length of Religion is Zero");
   
  boolean isFromMp = studentDTO.getStudentIsFromMp();
 
  BigDecimal studentFees = studentDTO.getStudentFee();  
  if(studentFees==null) throw new DAOException("Student Fees Is Null");
  if(studentFees.signum()==-1) throw new DAOException("Student Fees Is Negative");
  
  String panNumber = studentDTO.getPanNumber();
  if(panNumber==null) throw new DAOException("Student PanNumber Is Null");
  panNumber = panNumber.trim();
  if(panNumber.length()==0) throw new DAOException("Length Of Student PanNumber is Zero");
  
  String aadharCardNumber = studentDTO.getAadharCardNumber();
  if(aadharCardNumber==null) throw new DAOException("Student aadharCardNumber Is Null");
  aadharCardNumber = aadharCardNumber.trim();
  if(aadharCardNumber.length()==0) throw new DAOException("Length Of Student aadharCardNumber is Zero"); 

  try
  {
     int LastGeneratedStudentId = 10000000;
     String LastGeneratedStudentIdString="";
     int recordCount = 0;
     String recordCountString="";
    
     File file = new File(FILE_NAME);
     
     RandomAccessFile randomAccessFile;
     randomAccessFile = new RandomAccessFile(file,"rw");
    
     if(randomAccessFile.length()==0)
     {
       LastGeneratedStudentIdString = String.format("%-10s","10000000");
       randomAccessFile.writeBytes(LastGeneratedStudentIdString+"\n");
       recordCountString = String.format("%-10s","0"); 
       randomAccessFile.writeBytes(recordCountString+"\n");
     }
     else
     {
       LastGeneratedStudentId = Integer.parseInt(randomAccessFile.readLine().trim());
       recordCount = Integer.parseInt(randomAccessFile.readLine().trim());
     } 
     boolean panNumberExists,aadharCardNumberExists; 
     panNumberExists = false;
     aadharCardNumberExists = false;
     String fPANNumber;
     String fAadharCardNumber;
     int x;
     while(randomAccessFile.getFilePointer()<randomAccessFile.length())
     {
       for(x=1; x<=9; x++) randomAccessFile.readLine();
       fPANNumber = randomAccessFile.readLine();
       fAadharCardNumber = randomAccessFile.readLine();
       
       if(panNumberExists==false && fPANNumber.equalsIgnoreCase(panNumber))
       {
         panNumberExists = true ;
       }
        if(aadharCardNumberExists==false && fAadharCardNumber.equalsIgnoreCase(aadharCardNumber))
       {
        aadharCardNumberExists = true ;
       }
       if(panNumberExists && aadharCardNumberExists) break;
     }
     if(panNumberExists && aadharCardNumberExists)
     {     
        randomAccessFile.close();
        throw new DAOException("Pan Number ("+panNumber+") and Aadhar card Number("+aadharCardNumber+") exists");
     } 
     if(panNumberExists) 
     {
       randomAccessFile.close(); 
       throw new DAOException("Pan Number ("+panNumber+") exists");
     } 
     if(aadharCardNumberExists)
     {
       randomAccessFile.close(); 
       throw new DAOException("Aadhar Card Number ("+aadharCardNumber+") exists"); 
     }
     LastGeneratedStudentId++;
     studentId ="A" + LastGeneratedStudentId;
     recordCount ++;
 
     randomAccessFile.writeBytes(studentId+"\n");
     randomAccessFile.writeBytes(studentName+"\n");
     randomAccessFile.writeBytes(departmentCode+"\n");
     
     SimpleDateFormat simpleDateFormat;
     simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
     
     randomAccessFile.writeBytes(simpleDateFormat.format(dateOfBirth)+"\n");
     randomAccessFile.writeBytes(gender+"\n");
     randomAccessFile.writeBytes(studentAddress+"\n");
     randomAccessFile.writeBytes(studentReligion+"\n");
     randomAccessFile.writeBytes(isFromMp+"\n");
     randomAccessFile.writeBytes(studentFees.toPlainString()+"\n"); 
     randomAccessFile.writeBytes(panNumber+"\n");
     randomAccessFile.writeBytes(aadharCardNumber+"\n");
     randomAccessFile.seek(0);
     LastGeneratedStudentIdString = String.format("%-10d",LastGeneratedStudentId);
     recordCountString = String.format("%-10d",recordCount);
     randomAccessFile.writeBytes(LastGeneratedStudentIdString+"\n");
     randomAccessFile.writeBytes(recordCountString+"\n");
     randomAccessFile.close();
     studentDTO.setStudentId(studentId);      
  }catch(IOException ioexception)
   {
     throw new DAOException(ioexception.getMessage());
   }
 }
public void update(StudentDTOInterface studentDTO) throws DAOException
{
  if(studentDTO==null) throw new DAOException("Student is Null");
  String studentId=studentDTO.getStudentId();
  if(studentId==null)throw new DAOException("Student Id is Null");
  if(studentId.length()==0)throw new DAOException("Length of Student Id is Zero");
  String studentName = studentDTO.getStudentName();
  if(studentName==null) throw new DAOException("Student Name is Null");
  studentName=studentName.trim();
  if(studentName.length()==0) throw new DAOException("Length of Name is Zero");
  
  int departmentCode=studentDTO.getDepartmentCode();
  if(departmentCode<=0) throw new DAOException("Invalid Department Code: "+departmentCode);
  
  DepartmentDAOInterface departmentDAO;
  departmentDAO = new DepartmentDAO();
  
  boolean isDepartmentCodeValid = departmentDAO.departmentCodeExists(departmentCode);
  if(isDepartmentCodeValid == false) throw new DAOException("Invalid Department Code: "+departmentCode);
  
  Date dateOfBirth = studentDTO.getStudentDateOfBirth();
  if(dateOfBirth==null) throw new DAOException("Date Of Birth is Null");
   
  char gender = studentDTO.getStudentGender();
  
  String studentAddress = studentDTO.getStudentAddress();
  if(studentAddress==null) throw new DAOException("Student Address is Null");
  studentAddress=studentAddress.trim();
  if(studentAddress.length()==0) throw new DAOException("Length of Address is Zero");
  
  String studentReligion = studentDTO.getStudentReligion(); 
  if(studentReligion==null) throw new DAOException("Student Religion is Null");
  studentReligion=studentReligion.trim();
  if(studentReligion.length()==0) throw new DAOException("Length of Religion is Zero");
   
  boolean isFromMp = studentDTO.getStudentIsFromMp();
 
  BigDecimal studentFees = studentDTO.getStudentFee();  
  if(studentFees==null) throw new DAOException("Student Fees Is Null");
  if(studentFees.signum()==-1) throw new DAOException("Student Fees Is Negative");
  
  String panNumber = studentDTO.getPanNumber();
  if(panNumber==null) throw new DAOException("Student PanNumber Is Null");
  panNumber = panNumber.trim();
  if(panNumber.length()==0) throw new DAOException("Length Of Student PanNumber is Zero");
  
  String aadharCardNumber = studentDTO.getAadharCardNumber();
  if(aadharCardNumber==null) throw new DAOException("Student aadharCardNumber Is Null");
  aadharCardNumber = aadharCardNumber.trim();
  if(aadharCardNumber.length()==0) throw new DAOException("Length Of Student aadharCardNumber is Zero");    
  try 
 {
  File file = new File(FILE_NAME); 
  if(file.exists()==false) throw new DAOException("Invalid Student Id. "+studentId);
  RandomAccessFile randomAccessFile;
  randomAccessFile = new RandomAccessFile(file,"rw");
 
  if(randomAccessFile.length()==0)
  {
    randomAccessFile.close();
    throw new DAOException("Invalid Student Id "+studentId);
  }
  randomAccessFile.readLine();
  randomAccessFile.readLine();
  SimpleDateFormat simpleDateFormat; 
  simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy"); 
  
  String fStudentId;  
  String fStudentName;
  int fStudentDepartmentCode;
  char fStudentGender;
  String fStudentAddress;
  String fStudentReligion;
  boolean fStudentIsFromMp;
  BigDecimal fStudentFee;
  String fPanNumber;
  String fAadharCardNumber;  
  int x;
  boolean studentIdFound=false; 
  boolean panNumberFound=false;
  boolean aadharCardNumberFound=false;
  String  panNumberFoundAgainstStudentId="";
  String  aadharCardNumberFoundAgainstStudentId="";
  long foundAt=0;
  while(randomAccessFile.getFilePointer()<randomAccessFile.length())
  {
    if(studentIdFound==false) foundAt = randomAccessFile.getFilePointer();
    fStudentId = randomAccessFile.readLine();
    for(x=1;x<=8;x++) randomAccessFile.readLine();
    fPanNumber = randomAccessFile.readLine();
    fAadharCardNumber = randomAccessFile.readLine();
    if(studentIdFound==false && fStudentId.equalsIgnoreCase(studentId))
    {
      studentIdFound = true;
    }
    if(panNumberFound==false && fPanNumber.equalsIgnoreCase(panNumber)) 
    {
     panNumberFound = true;
     panNumberFoundAgainstStudentId=fStudentId; 
    }
    if(aadharCardNumberFound == false && fAadharCardNumber.equalsIgnoreCase(aadharCardNumber))
    {
      aadharCardNumberFound= true;
      aadharCardNumberFoundAgainstStudentId=fStudentId; 
    }    
    if(studentIdFound && panNumberFound && aadharCardNumberFound) break;
  }
  if(studentIdFound==false)
  {
    randomAccessFile.close();
    throw new DAOException("Invalid Student Id. : "+studentId);
  }
  boolean panNumberExists = false;
  if(panNumberFound && panNumberFoundAgainstStudentId.equalsIgnoreCase(studentId)==false)
  {
   panNumberExists = true;
  } 
  boolean aadharCardNumberExists = false;
  if(aadharCardNumberFound && aadharCardNumberFoundAgainstStudentId.equalsIgnoreCase(studentId)==false) 
  {
    aadharCardNumberExists = true;
  } 
  if(panNumberExists && aadharCardNumberExists)
  {
    randomAccessFile.close();
    throw new DAOException("PAN Number ("+panNumber+") and Aadhar Card Number("+aadharCardNumber+")");
  }
  if(panNumberExists)
  {
    randomAccessFile.close();
    throw new DAOException("PAN Number(+panNumber+) exists");
  }
  if(aadharCardNumberExists)
  {
    randomAccessFile.close();
    throw new DAOException("Aadhar Card Number (+aadharCardNumber+) exists");
  }
  randomAccessFile.seek(foundAt);
  for(x=1;x<=11;x++) randomAccessFile.readLine();
  File tmpFile = new File("tmp.tmp");
  if(tmpFile.exists()) tmpFile.delete();
  RandomAccessFile tmpRandomAccessFile;
  tmpRandomAccessFile = new RandomAccessFile(tmpFile,"rw"); 
  while(randomAccessFile.getFilePointer()<randomAccessFile.length())
  {
   tmpRandomAccessFile.writeBytes(randomAccessFile.readLine()+"\n");
  } 
  randomAccessFile.seek(foundAt);
  randomAccessFile.writeBytes(studentId+"\n");
  randomAccessFile.writeBytes(studentName+"\n"); 
  randomAccessFile.writeBytes(departmentCode+"\n"); 
  randomAccessFile.writeBytes(simpleDateFormat.format(dateOfBirth)+"\n");
  randomAccessFile.writeBytes(gender+"\n");
  randomAccessFile.writeBytes(studentAddress+"\n");
  randomAccessFile.writeBytes(studentReligion+"\n");
  randomAccessFile.writeBytes(isFromMp+"\n");
  randomAccessFile.writeBytes(studentFees.toPlainString()+"\n");
  randomAccessFile.writeBytes(panNumber+"\n");
  randomAccessFile.writeBytes(aadharCardNumber+"\n");
  tmpRandomAccessFile.seek(0);
  while(tmpRandomAccessFile.getFilePointer()<tmpRandomAccessFile.length())
  {
   randomAccessFile.writeBytes(tmpRandomAccessFile.readLine()+"\n");
  }
  randomAccessFile.setLength(randomAccessFile.getFilePointer());
  tmpRandomAccessFile.setLength(0);
  randomAccessFile.close();
  tmpRandomAccessFile.close();
 }catch(IOException ioException)
  {
    throw new DAOException(ioException.getMessage());
  } 
}
public void delete(String studentId) throws DAOException
{
  if(studentId==null)throw new DAOException("Student Id is Null");
  if(studentId.length()==0)throw new DAOException("Length of Student Id is Zero");
  try 
 {
  File file = new File(FILE_NAME);
  if(file.exists()==false) throw new DAOException("Invalid Student Id. "+studentId);
  RandomAccessFile randomAccessFile;
  randomAccessFile = new RandomAccessFile(file,"rw");
  if(randomAccessFile.length()==0)
  {
    randomAccessFile.close();
    throw new DAOException("Invalid Student Id "+studentId);
  }
  randomAccessFile.readLine();
  int recordCount = Integer.parseInt(randomAccessFile.readLine().trim());
  
  String fStudentId;  
  int x;
  boolean studentIdFound=false; 
  long foundAt=0;
  while(randomAccessFile.getFilePointer()<randomAccessFile.length())
  {
    foundAt = randomAccessFile.getFilePointer();
    fStudentId = randomAccessFile.readLine();
    for(x=1;x<=10;x++) randomAccessFile.readLine();
    if(fStudentId.equalsIgnoreCase(studentId))
    {
      studentIdFound = true;
      break;
    }
  }    
    if(studentIdFound==false)
    {
     randomAccessFile.close();
     throw new DAOException("Invalid Student Id. : "+studentId);
    } 
  File tmpFile = new File("tmp.tmp");
  if(tmpFile.exists()) tmpFile.delete();
  RandomAccessFile tmpRandomAccessFile;
  tmpRandomAccessFile = new RandomAccessFile(tmpFile,"rw"); 
  while(randomAccessFile.getFilePointer()<randomAccessFile.length())
  {
   tmpRandomAccessFile.writeBytes(randomAccessFile.readLine()+"\n");
  }
  randomAccessFile.seek(foundAt);
  tmpRandomAccessFile.seek(0);
  while(tmpRandomAccessFile.getFilePointer()<tmpRandomAccessFile.length())
  {
   randomAccessFile.writeBytes(tmpRandomAccessFile.readLine()+"\n");
  }
  randomAccessFile.setLength(randomAccessFile.getFilePointer());
  recordCount--;
  String recordCountString = String.format("%-10d",recordCount);
  randomAccessFile.seek(0);
  randomAccessFile.readLine();
  randomAccessFile.writeBytes(recordCountString+"\n");
  randomAccessFile.close();
  tmpRandomAccessFile.setLength(0);
  tmpRandomAccessFile.close();
 }catch(IOException ioException)
  {
    throw new DAOException(ioException.getMessage());
  }
}
public Set<StudentDTOInterface> getAll() throws DAOException
{
  Set<StudentDTOInterface> students = new TreeSet<>();
  try
  {
    File file = new File(FILE_NAME);
    if(file.exists()==false) return students;
    RandomAccessFile randomAccessFile;
    randomAccessFile = new RandomAccessFile(file,"rw");
    if(randomAccessFile.length()==0) 
    {
      randomAccessFile.close();
      return students;
    }
    randomAccessFile.readLine();
    randomAccessFile.readLine();
    StudentDTOInterface studentDTO;
    SimpleDateFormat simpleDateFormat;
    simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
    char fGender;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
      studentDTO = new StudentDTO();
      studentDTO.setStudentId(randomAccessFile.readLine());
      studentDTO.setStudentName(randomAccessFile.readLine());
      studentDTO.setDepartmentCode(Integer.parseInt(randomAccessFile.readLine()));
      try  
      { 
       studentDTO.setStudentDateOfBirth(simpleDateFormat.parse(randomAccessFile.readLine())); 
      }catch(ParseException pe) 
       {
        //do nothing 
       }
       fGender = randomAccessFile.readLine().charAt(0);
       if(fGender=='M')
       {
         studentDTO.setStudentGender(GENDER.MALE);
       }
       if(fGender=='F')
       {
         studentDTO.setStudentGender(GENDER.FEMALE);
       }
       studentDTO.setStudentAddress(randomAccessFile.readLine());
       studentDTO.setStudentReligion(randomAccessFile.readLine());
       studentDTO.setStudentIsFromMp(Boolean.parseBoolean(randomAccessFile.readLine()));
       studentDTO.setStudentFee(new BigDecimal(randomAccessFile.readLine()));
       studentDTO.setPanNumber(randomAccessFile.readLine());
       studentDTO.setAadharCardNumber(randomAccessFile.readLine());
       students.add(studentDTO);
     }     
       randomAccessFile.close();
       return students;       
  }catch(IOException ioexception)
   {
    throw new DAOException(ioexception.getMessage());
   }
}
public Set<StudentDTOInterface> getByDepartmentCode(int departmentCode) throws DAOException
{ 
  if(new DepartmentDAO().departmentCodeExists(departmentCode)==false)
  { 
  throw new DAOException("Invalid department code : "+departmentCode);
  }
  Set<StudentDTOInterface> students = new TreeSet<>();
  try
  {
    File file = new File(FILE_NAME);
    if(file.exists()==false) return students;
    RandomAccessFile randomAccessFile;
    randomAccessFile = new RandomAccessFile(file,"rw");
    if(randomAccessFile.length()==0) 
    {
      randomAccessFile.close();
      return students;
    }
    randomAccessFile.readLine();
    randomAccessFile.readLine();
    StudentDTOInterface studentDTO;
    SimpleDateFormat simpleDateFormat;
    simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
    String fStudentId;
    String fStudentName;
    int fDepartmentCode;
    int x;
    char fGender;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
      fStudentId = randomAccessFile.readLine();
      fStudentName = randomAccessFile.readLine();
      fDepartmentCode = Integer.parseInt(randomAccessFile.readLine());    
      if(fDepartmentCode!=departmentCode)
      {  
        for(x=1;x<=8;x++) randomAccessFile.readLine();
        continue;
      }
      studentDTO = new StudentDTO();
      studentDTO.setStudentId(fStudentId);
      studentDTO.setStudentName(fStudentName);
      studentDTO.setDepartmentCode(fDepartmentCode);
      try  
      { 
       studentDTO.setStudentDateOfBirth(simpleDateFormat.parse(randomAccessFile.readLine())); 
      }catch(ParseException pe) 
       {
        //do nothing 
       }
       fGender = randomAccessFile.readLine().charAt(0);
       if(fGender=='M')
       {
         studentDTO.setStudentGender(GENDER.MALE);
       }
       if(fGender=='F')
       {
         studentDTO.setStudentGender(GENDER.FEMALE);
       }
       studentDTO.setStudentAddress(randomAccessFile.readLine());
       studentDTO.setStudentReligion(randomAccessFile.readLine());
       studentDTO.setStudentIsFromMp(Boolean.parseBoolean(randomAccessFile.readLine()));
       studentDTO.setStudentFee(new BigDecimal(randomAccessFile.readLine()));
       studentDTO.setPanNumber(randomAccessFile.readLine());
       studentDTO.setAadharCardNumber(randomAccessFile.readLine());
       students.add(studentDTO);
     }     
       randomAccessFile.close();
       return students;       
  }catch(IOException ioexception)
   {
    throw new DAOException(ioexception.getMessage());
   } 
}
public boolean isDepartmentAlloted(int departmentCode) throws DAOException
{
   try 
   {
     File file = new File(FILE_NAME);
     if(file.exists()== false) return false;
     RandomAccessFile randomAccessFile;
     randomAccessFile = new RandomAccessFile(file,"rw"); 
     if(randomAccessFile.length()==0)
     {
      randomAccessFile.close();
      return false;
     }
     randomAccessFile.readLine();
     randomAccessFile.readLine();
     int fDepartmentCode;
     int x;
     while(randomAccessFile.getFilePointer()<randomAccessFile.length())
     {
       randomAccessFile.readLine();
       randomAccessFile.readLine();
       fDepartmentCode = Integer.parseInt(randomAccessFile.readLine());
       if(fDepartmentCode == departmentCode)
       {
        randomAccessFile.close();
        return true; 
       }
       for(x=1;x<=8;x++) randomAccessFile.readLine();
       continue; 
     } 
      randomAccessFile.close();
      return false;
    }catch(IOException ioexception)
    {
      throw new DAOException(ioexception.getMessage());
    }    
 }
public StudentDTOInterface getByStudentId(String studentId) throws DAOException
{
   if(studentId==null) throw new DAOException("Invalid StudentId.: "+studentId);
   studentId=studentId.trim();
   if(studentId.length()==0) throw new DAOException("Invalid Student ID : Length of Student Id is Zero."); 
   
   try
   {
    File file = new File(FILE_NAME);
    if(file.exists()==false) throw new DAOException("Invalid Student ID. : "+studentId);
    RandomAccessFile randomAccessFile;
    randomAccessFile = new RandomAccessFile(file,"rw");
    if(randomAccessFile.length()==0)
    {
     randomAccessFile.close();
     throw new DAOException("Invalid Student Id. : "+studentId); 
    }
    randomAccessFile.readLine();
    randomAccessFile.readLine();
    StudentDTOInterface studentDTO;
    String fStudentId;
    SimpleDateFormat simpleDateFormat;
    simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
    int x;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
     fStudentId = randomAccessFile.readLine();
     if(fStudentId.equalsIgnoreCase(studentId))
     {
       studentDTO = new StudentDTO();
       studentDTO.setStudentId(fStudentId);
       studentDTO.setStudentName(randomAccessFile.readLine());
       studentDTO.setDepartmentCode(Integer.parseInt(randomAccessFile.readLine()));
       try 
       {
        studentDTO.setStudentDateOfBirth(simpleDateFormat.parse(randomAccessFile.readLine()));
       }catch(ParseException pe)
        {
          //do nothing
        }
       studentDTO.setStudentGender((randomAccessFile.readLine().charAt(0)=='M')?GENDER.MALE:GENDER.FEMALE);
       studentDTO.setStudentAddress(randomAccessFile.readLine());
       studentDTO.setStudentReligion(randomAccessFile.readLine());
       studentDTO.setStudentIsFromMp(Boolean.parseBoolean(randomAccessFile.readLine()));
       studentDTO.setStudentFee(new BigDecimal(randomAccessFile.readLine()));
       studentDTO.setPanNumber(randomAccessFile.readLine());
       studentDTO.setAadharCardNumber(randomAccessFile.readLine()); 
       randomAccessFile.close();
       return studentDTO;
     }
      for(x=1;x<=10;x++) randomAccessFile.readLine();
    }
     randomAccessFile.close(); 
     throw new DAOException("Invalid Student ID. : "+studentId);
   }catch(IOException ioexception)
    {
     throw new DAOException(ioexception.getMessage());
    }
}
public StudentDTOInterface getByPanNumber(String panNumber) throws DAOException
{
   if(panNumber==null) throw new DAOException("Invalid Student Pan Number : "+panNumber);
   panNumber=panNumber.trim();
   if(panNumber.length()==0) throw new DAOException("Invalid Student Pan Number : Length of Student Pan Number is Zero.");
   try
   {
    File file = new File(FILE_NAME);
    if(file.exists()==false) throw new DAOException("Invalid Student Pan Number : "+panNumber);
    RandomAccessFile randomAccessFile;
    randomAccessFile = new RandomAccessFile(file,"rw");
    if(randomAccessFile.length()==0)
    {
     randomAccessFile.close();
     throw new DAOException("Invalid Student Pan Number : "+panNumber); 
    }
    randomAccessFile.readLine();
    randomAccessFile.readLine();
    StudentDTOInterface studentDTO;
    String fStudentId;
    String fStudentName;
    int fStudentDepartmentCode;
    Date fStudentDateOfBirth;
    char fStudentGender;
    String fStudentAddress;
    String fStudentReligion;
    boolean fIsFromMp;
    BigDecimal fStudentFee;
    String fPanNumber;
    String fAadharCardNumber;
    SimpleDateFormat simpleDateFormat;
    simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
    int x;
    fStudentDateOfBirth = null;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
     fStudentId = randomAccessFile.readLine();
     fStudentName = randomAccessFile.readLine();
     fStudentDepartmentCode = Integer.parseInt(randomAccessFile.readLine());
     try
     {
       fStudentDateOfBirth = simpleDateFormat.parse(randomAccessFile.readLine());
     }catch(ParseException PEexception)  
      {
        //do nothing
      }
      fStudentGender = randomAccessFile.readLine().charAt(0);
      fStudentAddress = randomAccessFile.readLine();
      fStudentReligion = randomAccessFile.readLine();
      fIsFromMp = Boolean.parseBoolean(randomAccessFile.readLine());
      fStudentFee = new BigDecimal(randomAccessFile.readLine());
      fPanNumber = randomAccessFile.readLine();
      fAadharCardNumber = randomAccessFile.readLine();
      
     if(fPanNumber.equalsIgnoreCase(panNumber))
     {
       studentDTO = new StudentDTO();
       studentDTO.setStudentId(fStudentId);
       studentDTO.setStudentName(fStudentName);
       studentDTO.setDepartmentCode(fStudentDepartmentCode);
       studentDTO.setStudentDateOfBirth(fStudentDateOfBirth);
       studentDTO.setStudentGender((fStudentGender=='M')?GENDER.MALE:GENDER.FEMALE);
       studentDTO.setStudentAddress(fStudentAddress);
       studentDTO.setStudentReligion(fStudentReligion);
       studentDTO.setStudentIsFromMp(fIsFromMp);
       studentDTO.setStudentFee(fStudentFee);
       studentDTO.setPanNumber(fPanNumber);
       studentDTO.setAadharCardNumber(fAadharCardNumber); 
         
       randomAccessFile.close();
       return studentDTO;
     }
    }
     randomAccessFile.close(); 
     throw new DAOException("Invalid Student Pan Number : "+panNumber);
   }catch(IOException ioexception)
    {
     throw new DAOException(ioexception.getMessage());
    } 
 }
public StudentDTOInterface getByAadharCardNumber(String aadharCardNumber) throws DAOException
{
   if(aadharCardNumber==null) throw new DAOException("Invalid Student Aadhar Card Number : "+aadharCardNumber);
   aadharCardNumber=aadharCardNumber.trim();
   if(aadharCardNumber.length()==0) throw new DAOException("Invalid Student Aadhar Card Number : Length of Student Aadhar Card Number is Zero.");
   try
   {
    File file = new File(FILE_NAME);
    if(file.exists()==false) throw new DAOException("Invalid Student Aadhar Card Number : "+aadharCardNumber);
    RandomAccessFile randomAccessFile;
    randomAccessFile = new RandomAccessFile(file,"rw");
    if(randomAccessFile.length()==0)
    {
     randomAccessFile.close();
     throw new DAOException("Invalid Student Aadhar Card Number : "+aadharCardNumber); 
    }
    randomAccessFile.readLine();
    randomAccessFile.readLine();
    StudentDTOInterface studentDTO;
    String fStudentId;
    String fStudentName;
    int fStudentDepartmentCode;
    Date fStudentDateOfBirth;
    char fStudentGender;
    String fStudentAddress;
    String fStudentReligion;
    boolean fIsFromMp;
    BigDecimal fStudentFee;
    String fPanNumber;
    String fAadharCardNumber;
    SimpleDateFormat simpleDateFormat;
    simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
    int x;
    fStudentDateOfBirth = null;  
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
     fStudentId = randomAccessFile.readLine();
     fStudentName = randomAccessFile.readLine();
     fStudentDepartmentCode = Integer.parseInt(randomAccessFile.readLine());
     try
     {
       fStudentDateOfBirth = simpleDateFormat.parse(randomAccessFile.readLine());
     }catch(ParseException PEexception)  
      {
        //do nothing
      }
      fStudentGender = randomAccessFile.readLine().charAt(0);
      fStudentAddress = randomAccessFile.readLine();
      fStudentReligion = randomAccessFile.readLine();
      fIsFromMp = Boolean.parseBoolean(randomAccessFile.readLine());
      fStudentFee = new BigDecimal(randomAccessFile.readLine());
      fPanNumber = randomAccessFile.readLine();
      fAadharCardNumber = randomAccessFile.readLine();    
     if(fAadharCardNumber.equalsIgnoreCase(aadharCardNumber))
     {
       studentDTO = new StudentDTO();
       studentDTO.setStudentId(fStudentId);
       studentDTO.setStudentName(fStudentName);
       studentDTO.setDepartmentCode(fStudentDepartmentCode);
       studentDTO.setStudentDateOfBirth(fStudentDateOfBirth);
       studentDTO.setStudentGender((fStudentGender=='M')?GENDER.MALE:GENDER.FEMALE);
       studentDTO.setStudentAddress(fStudentAddress);
       studentDTO.setStudentReligion(fStudentReligion);
       studentDTO.setStudentIsFromMp(fIsFromMp);
       studentDTO.setStudentFee(fStudentFee);
       studentDTO.setPanNumber(fPanNumber);
       studentDTO.setAadharCardNumber(fAadharCardNumber);   
         
       randomAccessFile.close();
       return studentDTO;
     }
   }
     randomAccessFile.close(); 
     throw new DAOException("Invalid Student Aadhar Card Number : "+aadharCardNumber);
   }catch(IOException ioexception)
    {
     throw new DAOException(ioexception.getMessage());
    }
}
public boolean studentIdExists(String studentId) throws DAOException
{
   if(studentId==null) return false;   
   studentId=studentId.trim();
   if(studentId.length()==0) return false; 
   try
   {
    File file = new File(FILE_NAME);
    if(file.exists()==false) return false;
    RandomAccessFile randomAccessFile;
    randomAccessFile = new RandomAccessFile(file,"rw");
    if(randomAccessFile.length()==0)
    {
     randomAccessFile.close();
     return false;
    }
    randomAccessFile.readLine();
    randomAccessFile.readLine();
    String fStudentId;
    int x;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
     fStudentId = randomAccessFile.readLine();
     if(fStudentId.equalsIgnoreCase(studentId))
     {
      randomAccessFile.close();
      return true; 
     }
      for(x=1;x<=10;x++) randomAccessFile.readLine();
    }
     randomAccessFile.close(); 
     return false;
   }catch(IOException ioexception)
    {
     throw new DAOException(ioexception.getMessage());
    }
}
public boolean panNumberExists(String panNumber) throws DAOException 
{ 
   if(panNumber==null) return false;
   panNumber=panNumber.trim();
   if(panNumber.length()==0) return false; 
   try
   {
    File file = new File(FILE_NAME);
    if(file.exists()==false) return false;
    RandomAccessFile randomAccessFile;
    randomAccessFile = new RandomAccessFile(file,"rw");
    if(randomAccessFile.length()==0)
    {
     randomAccessFile.close();
     return false;
    }
    randomAccessFile.readLine(); //last generated code
    randomAccessFile.readLine(); //record Count 
    StudentDTOInterface studentDTO;
    String fPanNumber;
    int x;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    { 
     for(x=1;x<=9;x++) randomAccessFile.readLine();
     fPanNumber = randomAccessFile.readLine();
     randomAccessFile.readLine();
     if(fPanNumber.equalsIgnoreCase(panNumber))
     {
      randomAccessFile.close();
      return true; 
     }
    }
     randomAccessFile.close(); 
     return false;
   }catch(IOException ioexception)
    {
     throw new DAOException(ioexception.getMessage());
    }
}
public boolean aadharCardNumberExists(String aadharCardNumber) throws DAOException
{
  if(aadharCardNumber==null) return false;
   aadharCardNumber=aadharCardNumber.trim();
   if(aadharCardNumber.length()==0) return false; 
   try
   {
    File file = new File(FILE_NAME);
    if(file.exists()==false) return false;
    RandomAccessFile randomAccessFile;
    randomAccessFile = new RandomAccessFile(file,"rw");
    if(randomAccessFile.length()==0)
    {
     randomAccessFile.close();
     return false;
    }
    randomAccessFile.readLine();
    randomAccessFile.readLine();
    String fAadharCardNumber;
    int x;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    { 
     for(x=1;x<=10;x++) randomAccessFile.readLine();
     fAadharCardNumber = randomAccessFile.readLine();
     if(fAadharCardNumber.equalsIgnoreCase(aadharCardNumber))
     {
      randomAccessFile.close();
      return true; 
     }
    }
     randomAccessFile.close(); 
     return false;
   }catch(IOException ioexception)
    {
     throw new DAOException(ioexception.getMessage());
    }
}
public int getStudentCount() throws DAOException
{
   try 
   {
     File file = new File(FILE_NAME); 
     if(file.exists()==false) return 0;
     RandomAccessFile randomAccessFile;
     randomAccessFile = new RandomAccessFile(file,"rw");
      
     if(randomAccessFile.length()==0)
     {
       randomAccessFile.close();
       return 0;
     }
    randomAccessFile.readLine();
    int recordCount = Integer.parseInt(randomAccessFile.readLine().trim()); 
    
    randomAccessFile.close();
    return recordCount;
   }catch(IOException ioexception)
    {
      throw new DAOException(ioexception.getMessage());
    }
}
public int getCountByDepartment(int departmentCode) throws DAOException
{
  try 
   {
     if(new DepartmentDAO().departmentCodeExists(departmentCode)==false)
     { 
      throw new DAOException("Invalid department code : "+departmentCode);
     }
     File file = new File(FILE_NAME); 
     if(file.exists()==false) return 0;
     RandomAccessFile randomAccessFile;
     randomAccessFile = new RandomAccessFile(file,"rw");
      
     if(randomAccessFile.length()==0)
     {
       randomAccessFile.close();
       return 0;
     }
     randomAccessFile.readLine();
     randomAccessFile.readLine();
    int fDepartmentCode;
    int recordCount = 0;
    int x;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
      randomAccessFile.readLine();
      randomAccessFile.readLine();
      fDepartmentCode = Integer.parseInt(randomAccessFile.readLine()); 
      if(fDepartmentCode==departmentCode) recordCount++;
      for(x=1;x<=8;x++)randomAccessFile.readLine();
    }   
    randomAccessFile.close();
    return recordCount;
   }catch(IOException ioexception)
    {
      throw new DAOException(ioexception.getMessage());
    }
  }
}