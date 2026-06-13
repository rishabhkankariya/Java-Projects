package com.imagine.machines.hr.dl.dao;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.dto.*;
import com.imagine.machines.enums.*;
import java.util.*;
import java.math.*;
import java.io.*;
import java.sql.*;
import java.text.*;

public class EmployeeDAO implements EmployeeDAOInterface
{
 private static final String FILE_NAME="employee.data"; 
 public void add(EmployeeDTOInterface employeeDTO) throws DAOException
 {
   if(employeeDTO == null) throw new DAOException("Employee is Null");
   String name = employeeDTO.getName();   
   if(name==null) throw new DAOException("Name is Null");
   name = name.trim();
   if(name.length()==0) throw new DAOException("Length of Name is Zero");   
   int designationCode = employeeDTO.getDesignationCode();
   if(designationCode <=0) throw new DAOException("Invalid designation Code : "+designationCode);
   
   Connection connection = null;
   PreparedStatement preparedStatement;
   ResultSet resultSet;
   try
   {
   connection = DAOConnection.getConnection();
   preparedStatement = connection.prepareStatement("select code from designation where code=?");
   preparedStatement.setInt(1,designationCode);
   resultSet = preparedStatement.executeQuery();
   if(resultSet.next()==false)
   {
    resultSet.close();
    preparedStatement.close();
    connection.close();
    throw new DAOException("Invalid designation code: "+designationCode);
  }
  resultSet.close();
  preparedStatement.close();
 }catch(SQLException sqlException)
  {
   throw new DAOException(sqlException.getMessage());
  }   
   java.util.Date dateOfBirth = employeeDTO.getDateOfBirth();
   if(dateOfBirth == null) 
   {
    try
    {
     connection.close();
    }catch(SQLException sqlException)
     {
       throw new DAOException(sqlException.getMessage());
     }
     throw new DAOException("Date of birth is null");
   }
   char gender = employeeDTO.getGender();
   if(gender==' ') 
   {
    try
    {
     connection.close();
    }catch(SQLException sqlException)
     {
      throw new DAOException(sqlException.getMessage());
     }
    throw new DAOException("Gender Not Set to MALE/FEMALE");
   }   
   boolean isIndian = employeeDTO.getIsIndian();
   BigDecimal basicSalary = employeeDTO.getBasicSalary();
   if(basicSalary == null ) 
   {
    try
     {
      connection.close();
     }catch(SQLException sqlException)
      {
       throw new DAOException(sqlException.getMessage());
      }
    throw new DAOException("Basic Salary is Null");
   }
   if(basicSalary.signum()==-1)
   {
    try
    {
     connection.close();
    }catch(SQLException sqlException)
     {
      throw new DAOException(sqlException.getMessage());
     }
    throw new DAOException("Basic Salary Negative");
   }
   String panNumber = employeeDTO.getPANNumber(); 
   if(panNumber == null) 
   {
    try
    {
     connection.close();
    }catch(SQLException sqlException)
     {
      throw new DAOException(sqlException.getMessage());
     }
    throw new DAOException("Pan Number is Null");
   } 
   panNumber = panNumber.trim();
   if(panNumber.length()==0) 
   {
    try
    {
     connection.close();
    }catch(SQLException sqlException)
     {
      throw new DAOException(sqlException.getMessage());
     }
    throw new DAOException("Length of Pan Number is Zero");
   }
   String aadharCardNumber = employeeDTO.getAadharCardNumber();
   if(aadharCardNumber == null) 
   {
    try
    {
     connection.close();
    }catch(SQLException sqlException)
     {
      throw new DAOException(sqlException.getMessage());
     }
    throw new DAOException("Aadhar card number is Null");     
   }
   if(aadharCardNumber.length()==0) 
   {
    try
    {
     connection.close();
    }catch(SQLException sqlException)
     {
      throw new DAOException(sqlException.getMessage());
     }
    throw new DAOException("Length of Aadhar Number is Zero");
   }
  try
  {
   boolean panNumberExists;
   preparedStatement= connection.prepareStatement("select gender from employee where pan_number=?"); 
   preparedStatement.setString(1,panNumber);
   resultSet = preparedStatement.executeQuery();
   panNumberExists = resultSet.next();
   resultSet.close();
   preparedStatement = connection.prepareStatement("select gender from employee where aadhar_card_number=?");
   preparedStatement.setString(1,aadharCardNumber);
   boolean aadharCardNumberExists; 
   resultSet = preparedStatement.executeQuery();
   aadharCardNumberExists = resultSet.next();
   resultSet.close();
   preparedStatement.close();
   
   if(panNumberExists && aadharCardNumberExists)
   {
    try
    {
     connection.close();
    }catch(SQLException sqlException)
     {
      throw new DAOException(sqlException.getMessage());
     }
     throw new DAOException("Pan Number ("+panNumber+") and Aadhar Card Number ("+aadharCardNumber+") exists."); 
   }
   if(panNumberExists)
   {
    try
    {
     connection.close();
    }catch(SQLException sqlException)
     {
      throw new DAOException(sqlException.getMessage());
     }
    throw new DAOException("Pan Number ("+panNumber+") exists.");
   }
   if(aadharCardNumberExists)
   { 
    try
    {
     connection.close();
    }catch(SQLException sqlException)
     {
      throw new DAOException(sqlException.getMessage());
     }
    throw new DAOException("Aadhar Card Number ("+aadharCardNumber+") exists.");
   }
   preparedStatement = connection.prepareStatement("insert into employee(name,designation_code,date_of_birth,basic_salary,gender,is_indian,pan_number,aadhar_card_number) values (?,?,?,?,?,?,?,?)",Statement.RETURN_GENERATED_KEYS);
   preparedStatement.setString(1,name);
   preparedStatement.setInt(2,designationCode);
   java.sql.Date sqlDateOfBirth = new java.sql.Date(dateOfBirth.getTime());
   preparedStatement.setDate(3,sqlDateOfBirth);
   preparedStatement.setBigDecimal(4,basicSalary);
   preparedStatement.setString(5,String.valueOf(gender));
   preparedStatement.setBoolean(6,isIndian);
   preparedStatement.setString(7,panNumber);
   preparedStatement.setString(8,aadharCardNumber);
   preparedStatement.executeUpdate();
   resultSet = preparedStatement.getGeneratedKeys();
   resultSet.next();
   int generatedEmployeeId = resultSet.getInt(1);
   resultSet.close();
   connection.close();
   preparedStatement.close();
   employeeDTO.setEmployeeId("A"+(1000000)+generatedEmployeeId);   
  }catch(SQLException sqlexception) 
    {
      throw new DAOException(sqlexception.getMessage());
    }
 }
 public void update(EmployeeDTOInterface employeeDTO) throws DAOException
 {
   if(employeeDTO == null) throw new DAOException("Employee is Null");
   String employeeId = employeeDTO.getEmployeeId();
   if(employeeId==null)throw new DAOException("Employee Id is Null");
   if(employeeId.length()==0)throw new DAOException("Length of Employee Id is Zero");
   String name = employeeDTO.getName();
   if(name==null) throw new DAOException("Name is Null");
   name = name.trim();
   if(name.length()==0) throw new DAOException("Length of Name is Zero");
   
   int designationCode = employeeDTO.getDesignationCode();
   if(designationCode <=0) throw new DAOException("Invalid designation Code : "+designationCode);
   
   DesignationDAOInterface designationDAO;
   designationDAO = new DesignationDAO();
   
   boolean isDesignationCodeValid = designationDAO.codeExists(designationCode);
   if(isDesignationCodeValid == false) throw new DAOException("Invalid designation Code : "+designationCode);
   
   java.util.Date dateOfBirth = employeeDTO.getDateOfBirth();
   if(dateOfBirth == null) throw new DAOException("Date of birth is null");
   
   char gender = employeeDTO.getGender();
   if(gender==' ') throw new DAOException("Gender Not Set to MALE/FEMALE");
       
   boolean isIndian = employeeDTO.getIsIndian();
   
   BigDecimal basicSalary = employeeDTO.getBasicSalary();
   if(basicSalary == null ) throw new DAOException("Basic Salary is Null");
   if(basicSalary.signum()==-1)throw new DAOException("Basic Salary Negative");
   
   String panNumber = employeeDTO.getPANNumber(); 
   if(panNumber == null) throw new DAOException("Pan Number is Null");
   panNumber = panNumber.trim();
   if(panNumber.length()==0) throw new DAOException("Length of Pan Number is Zero");
   
   String aadharCardNumber = employeeDTO.getAadharCardNumber();
   if(aadharCardNumber == null) throw new DAOException("Aadhar card number is Null");     
   if(aadharCardNumber.length()==0) throw new DAOException("Length of Aadhar Number is Zero");   
 try 
 {
  File file = new File(FILE_NAME); 
  if(file.exists()==false) throw new DAOException("Invalid Employee Id. "+employeeId);
  RandomAccessFile randomAccessFile;
  randomAccessFile = new RandomAccessFile(file,"rw");
 
  if(randomAccessFile.length()==0)
  {
    randomAccessFile.close();
    throw new DAOException("Invalid Employee Id "+employeeId);
  }
  randomAccessFile.readLine();
  randomAccessFile.readLine();
  SimpleDateFormat simpleDateFormat; 
  simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy"); 
  
   String fEmployeeId;  
   String fPANNumber;
   String fAadharCardNumber;  
   int x;
  boolean employeeIdFound=false; 
  boolean panNumberFound=false;
  boolean aadharCardNumberFound=false;
  String  panNumberFoundAgainstEmployeeId="";
  String  aadharCardNumberFoundAgainstEmployeeId="";
  long foundAt=0;
  while(randomAccessFile.getFilePointer()<randomAccessFile.length())
  {
    if(employeeIdFound==false) foundAt = randomAccessFile.getFilePointer();
    fEmployeeId = randomAccessFile.readLine();
    for(x=1;x<=6;x++) randomAccessFile.readLine();
    fPANNumber = randomAccessFile.readLine();
    fAadharCardNumber = randomAccessFile.readLine();
    if(employeeIdFound==false && fEmployeeId.equalsIgnoreCase(employeeId))
    {
      employeeIdFound = true;
    }
    if(panNumberFound==false && fPANNumber.equalsIgnoreCase(panNumber)) 
    {
     panNumberFound = true;
     panNumberFoundAgainstEmployeeId=fEmployeeId; 
    }
    if(aadharCardNumberFound == false && fAadharCardNumber.equalsIgnoreCase(aadharCardNumber))
    {
      aadharCardNumberFound= true;
      aadharCardNumberFoundAgainstEmployeeId=fEmployeeId; 
    }    
    if(employeeIdFound && panNumberFound && aadharCardNumberFound) break;
  }
  if(employeeIdFound==false)
  {
    randomAccessFile.close();
    throw new DAOException("Invalid Employee Id. : "+employeeId);
  }
  boolean panNumberExists = false;
  if(panNumberFound && panNumberFoundAgainstEmployeeId.equalsIgnoreCase(employeeId)==false)
  {
   panNumberExists = true;
  } 
  boolean aadharCardNumberExists = false;
  if(aadharCardNumberFound && aadharCardNumberFoundAgainstEmployeeId.equalsIgnoreCase(employeeId)==false) 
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
  for(x=1;x<=9;x++) randomAccessFile.readLine();
  File tmpFile = new File("tmp.tmp");
  if(tmpFile.exists()) tmpFile.delete();
  RandomAccessFile tmpRandomAccessFile;
  tmpRandomAccessFile = new RandomAccessFile(tmpFile,"rw"); 
  while(randomAccessFile.getFilePointer()<randomAccessFile.length())
  {
   tmpRandomAccessFile.writeBytes(randomAccessFile.readLine()+"\n");
  } 
  randomAccessFile.seek(foundAt);
  randomAccessFile.writeBytes(employeeId+"\n");
  randomAccessFile.writeBytes(name+"\n"); 
  randomAccessFile.writeBytes(designationCode+"\n"); 
  randomAccessFile.writeBytes(simpleDateFormat.format(dateOfBirth)+"\n");
  randomAccessFile.writeBytes(gender+"\n");
  randomAccessFile.writeBytes(isIndian+"\n");
  randomAccessFile.writeBytes(basicSalary.toPlainString()+"\n");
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
public void delete(String employeeId) throws DAOException
{
 if(employeeId==null)throw new DAOException("Employee Id is Null");
 if(employeeId.length()==0)throw new DAOException("Length of Employee Id is Zero");
      
 try 
 {
  File file = new File(FILE_NAME);
  if(file.exists()==false) throw new DAOException("Invalid Employee Id. "+employeeId);
  RandomAccessFile randomAccessFile;
  randomAccessFile = new RandomAccessFile(file,"rw");
  if(randomAccessFile.length()==0)
  {
    randomAccessFile.close();
    throw new DAOException("Invalid Employee Id "+employeeId);
  }
  randomAccessFile.readLine();
  int recordCount = Integer.parseInt(randomAccessFile.readLine().trim());
  
  String fEmployeeId;  
  int x;
  boolean employeeIdFound=false; 
  long foundAt=0;
  while(randomAccessFile.getFilePointer()<randomAccessFile.length())
  {
    foundAt = randomAccessFile.getFilePointer();
    fEmployeeId = randomAccessFile.readLine();
    for(x=1;x<=8;x++) randomAccessFile.readLine();
    if(fEmployeeId.equalsIgnoreCase(employeeId))
    {
      employeeIdFound = true;
      break;
    }
  }    
    if(employeeIdFound==false)
    {
     randomAccessFile.close();
     throw new DAOException("Invalid Employee Id. : "+employeeId);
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
public Set<EmployeeDTOInterface> getAll() throws DAOException
{
   Set <EmployeeDTOInterface> employees = new TreeSet<>();
   try 
   {
     File file = new File(FILE_NAME);
     if(file.exists()== false) return employees;
     RandomAccessFile randomAccessFile;
     randomAccessFile = new RandomAccessFile(file,"rw"); 
     if(randomAccessFile.length()==0)
     {
      randomAccessFile.close();
      return employees;
     }
     randomAccessFile.readLine();
     randomAccessFile.readLine();

     EmployeeDTOInterface employeeDTO;
     SimpleDateFormat simpleDateFormat;
     simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
     char fGender;
     while(randomAccessFile.getFilePointer()<randomAccessFile.length())
     {
       employeeDTO = new EmployeeDTO();
       employeeDTO.setEmployeeId(randomAccessFile.readLine());
       employeeDTO.setName(randomAccessFile.readLine());
       employeeDTO.setDesignationCode(Integer.parseInt(randomAccessFile.readLine()));
       try  
       { 
       employeeDTO.setDateOfBirth(simpleDateFormat.parse(randomAccessFile.readLine())); 
       }catch(ParseException pe) 
        {
         //do nothing 
        }
       fGender = randomAccessFile.readLine().charAt(0);
       if(fGender=='M')
       {
       employeeDTO.setGender(GENDER.MALE);
       }
       if(fGender=='F')
       {
       employeeDTO.setGender(GENDER.FEMALE);
       }
       employeeDTO.setIsIndian(Boolean.parseBoolean(randomAccessFile.readLine()));
       employeeDTO.setBasicSalary(new BigDecimal(randomAccessFile.readLine()));
       employeeDTO.setPANNumber(randomAccessFile.readLine());
       employeeDTO.setAadharCardNumber(randomAccessFile.readLine());    
       employees.add(employeeDTO);
     }
      randomAccessFile.close();
      return employees;
   }catch(IOException ioexception)
    {
      throw new DAOException(ioexception.getMessage());
    }
 }
public Set<EmployeeDTOInterface> getByDesignationCode(int designationCode) throws DAOException
{
   Set <EmployeeDTOInterface> employees = new TreeSet<>();
   try 
   {
     File file = new File(FILE_NAME);
     if(file.exists()== false) return employees;
     RandomAccessFile randomAccessFile;
     randomAccessFile = new RandomAccessFile(file,"rw"); 
     if(randomAccessFile.length()==0)
     {
      randomAccessFile.close();
      return employees;
     }
     randomAccessFile.readLine();
     randomAccessFile.readLine();

     EmployeeDTOInterface employeeDTO;
     SimpleDateFormat simpleDateFormat;
     simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
     String fEmployeeId;
     String fName; 
     int fDesignationCode;
     int x;
     char fGender;
     while(randomAccessFile.getFilePointer()<randomAccessFile.length())
     {
       fEmployeeId = randomAccessFile.readLine();      
       fName = randomAccessFile.readLine();
       fDesignationCode = Integer.parseInt(randomAccessFile.readLine());
       if(fDesignationCode!=designationCode)
       {
         for(x=1;x<=6;x++) randomAccessFile.readLine();
         continue;
       }
       employeeDTO = new EmployeeDTO();
       employeeDTO.setEmployeeId(fEmployeeId);
       employeeDTO.setName(fName);
       employeeDTO.setDesignationCode(fDesignationCode);
       try  
       { 
       employeeDTO.setDateOfBirth(simpleDateFormat.parse(randomAccessFile.readLine())); 
       }catch(ParseException pe) 
        {
         //do nothing 
        }
       fGender = randomAccessFile.readLine().charAt(0);
       if(fGender=='M')
       {
       employeeDTO.setGender(GENDER.MALE);
       }
       if(fGender=='F')
       {
       employeeDTO.setGender(GENDER.FEMALE);
       }
       employeeDTO.setIsIndian(Boolean.parseBoolean(randomAccessFile.readLine()));
       employeeDTO.setBasicSalary(new BigDecimal(randomAccessFile.readLine()));
       employeeDTO.setPANNumber(randomAccessFile.readLine());
       employeeDTO.setAadharCardNumber(randomAccessFile.readLine());    
       employees.add(employeeDTO);
     }
      randomAccessFile.close();
      return employees;
   }catch(IOException ioexception)
    {
      throw new DAOException(ioexception.getMessage());
    }
}
public boolean isDesignationAlloted(int designationCode) throws DAOException 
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
     int fDesignationCode;
     int x;
     while(randomAccessFile.getFilePointer()<randomAccessFile.length())
     {
       randomAccessFile.readLine();
       randomAccessFile.readLine();
       fDesignationCode = Integer.parseInt(randomAccessFile.readLine());
       if(fDesignationCode == designationCode)
       {
        randomAccessFile.close();
        return true; 
       }
       for(x=1;x<=6;x++) randomAccessFile.readLine();
       continue; 
     } 
      randomAccessFile.close();
      return false;
    }catch(IOException ioexception)
    {
      throw new DAOException(ioexception.getMessage());
    }    
} 
 public EmployeeDTOInterface getByEmployeeId(String employeeId) throws DAOException
 {
   if(employeeId==null) throw new DAOException("Invalid EmployeeId.: "+employeeId);
   employeeId=employeeId.trim();
   if(employeeId.length()==0) throw new DAOException("Invalid Employee ID : Length of Employee Id is Zero."); 
   
   try
   {
    File file = new File(FILE_NAME);
    if(file.exists()==false) throw new DAOException("Invalid Employee ID. : "+employeeId);
    RandomAccessFile randomAccessFile;
    randomAccessFile = new RandomAccessFile(file,"rw");
    if(randomAccessFile.length()==0)
    {
     randomAccessFile.close();
     throw new DAOException("Invalid Employee Id. : "+employeeId); 
    }
    randomAccessFile.readLine();
    randomAccessFile.readLine();
    EmployeeDTOInterface employeeDTO;
    String fEmployeeId;
    SimpleDateFormat simpleDateFormat;
    simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
    int x;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
     fEmployeeId = randomAccessFile.readLine();
     if(fEmployeeId.equalsIgnoreCase(employeeId))
     {
       employeeDTO = new EmployeeDTO();
       employeeDTO.setEmployeeId(fEmployeeId);
       employeeDTO.setName(randomAccessFile.readLine());
       employeeDTO.setDesignationCode(Integer.parseInt(randomAccessFile.readLine()));
       try 
       {
       employeeDTO.setDateOfBirth(simpleDateFormat.parse(randomAccessFile.readLine()));
       }catch(ParseException pe)
        {
          //do nothing
        }
       employeeDTO.setGender((randomAccessFile.readLine().charAt(0)=='M')?GENDER.MALE:GENDER.FEMALE);
       employeeDTO.setIsIndian(Boolean.parseBoolean(randomAccessFile.readLine()));
       employeeDTO.setBasicSalary(new BigDecimal(randomAccessFile.readLine()));
       employeeDTO.setPANNumber(randomAccessFile.readLine());
       employeeDTO.setAadharCardNumber(randomAccessFile.readLine());
        
       randomAccessFile.close();
       return employeeDTO;
     }
      for(x=1;x<=8;x++) randomAccessFile.readLine();
    }
     randomAccessFile.close(); 
     throw new DAOException("Invalid Employee. ID : "+employeeId);
   }catch(IOException ioexception)
    {
     throw new DAOException(ioexception.getMessage());
    }
 }
 public EmployeeDTOInterface getByPanNumber(String panNumber) throws DAOException
 {
   if(panNumber==null) throw new DAOException("Invalid Pan Number : "+panNumber);
   panNumber=panNumber.trim();
   if(panNumber.length()==0) throw new DAOException("Invalid Pan Number : Length of Pan Number is Zero.");
   try
   {
    File file = new File(FILE_NAME);
    if(file.exists()==false) throw new DAOException("Invalid Pan Number : "+panNumber);
    RandomAccessFile randomAccessFile;
    randomAccessFile = new RandomAccessFile(file,"rw");
    if(randomAccessFile.length()==0)
    {
     randomAccessFile.close();
     throw new DAOException("Invalid Pan Number : "+panNumber); 
    }
    randomAccessFile.readLine();
    randomAccessFile.readLine();
    EmployeeDTOInterface employeeDTO;
    String fEmployeeId;
    String fName;
    int fDesignationCode;
    java.util.Date fDateOfBirth;
    char fGender;
    boolean fIsIndian;
    BigDecimal fBasicSalary;
    String fPANNumber;
    String fAadharCardNumber;
    SimpleDateFormat simpleDateFormat;
    simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
    fDateOfBirth = null;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
     fEmployeeId = randomAccessFile.readLine();
     fName = randomAccessFile.readLine();
     fDesignationCode = Integer.parseInt(randomAccessFile.readLine());
     try
     {
       fDateOfBirth = simpleDateFormat.parse(randomAccessFile.readLine());
     }catch(ParseException PEexception)  
      {
        //do nothing
      }
      fGender = randomAccessFile.readLine().charAt(0);
      fIsIndian = Boolean.parseBoolean(randomAccessFile.readLine());
      fBasicSalary = new BigDecimal(randomAccessFile.readLine());
      fPANNumber = randomAccessFile.readLine();
      fAadharCardNumber = randomAccessFile.readLine();
      
     if(fPANNumber.equalsIgnoreCase(panNumber))
     {
       employeeDTO = new EmployeeDTO();
       employeeDTO.setEmployeeId(fEmployeeId);
       employeeDTO.setName(fName);
       employeeDTO.setDesignationCode(fDesignationCode);
       employeeDTO.setDateOfBirth(fDateOfBirth);
       employeeDTO.setGender((fGender=='M')?GENDER.MALE:GENDER.FEMALE);
       employeeDTO.setIsIndian(fIsIndian);
       employeeDTO.setBasicSalary(fBasicSalary);
       employeeDTO.setPANNumber(fPANNumber);
       employeeDTO.setAadharCardNumber(fAadharCardNumber);
        
       randomAccessFile.close();
       return employeeDTO;
     }
    }
     randomAccessFile.close(); 
     throw new DAOException("Invalid Pan Number : "+panNumber);
   }catch(IOException ioexception)
    {
     throw new DAOException(ioexception.getMessage());
    }
 }
 public EmployeeDTOInterface getByAadharCardNumber(String aadharCardNumber) throws DAOException
 {
   if(aadharCardNumber==null) throw new DAOException("Invalid Aadhar Card Number : "+aadharCardNumber);
   aadharCardNumber=aadharCardNumber.trim();
   if(aadharCardNumber.length()==0) throw new DAOException("Invalid Aadhar Card Number : Length of Aadhar Card Number is Zero.");
   try
   {
    File file = new File(FILE_NAME);
    if(file.exists()==false) throw new DAOException("Invalid Aadhar Card Number : "+aadharCardNumber);
    RandomAccessFile randomAccessFile;
    randomAccessFile = new RandomAccessFile(file,"rw");
    if(randomAccessFile.length()==0)
    {
     randomAccessFile.close();
     throw new DAOException("Invalid Aadhar Card Number : "+aadharCardNumber); 
    }
    randomAccessFile.readLine();
    randomAccessFile.readLine();
    EmployeeDTOInterface employeeDTO;
    String fEmployeeId;
    String fName;
    int fDesignationCode;
    java.util.Date fDateOfBirth;
    char fGender;
    boolean fIsIndian;
    BigDecimal fBasicSalary;
    String fPANNumber;
    String fAadharCardNumber;
    SimpleDateFormat simpleDateFormat;
    simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
    fDateOfBirth = null;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
     fEmployeeId = randomAccessFile.readLine();
     fName = randomAccessFile.readLine();
     fDesignationCode = Integer.parseInt(randomAccessFile.readLine());
     try
     {
       fDateOfBirth = simpleDateFormat.parse(randomAccessFile.readLine());
     }catch(ParseException PEexception)  
      {
        //do nothing
      }
      fGender = randomAccessFile.readLine().charAt(0);
      fIsIndian = Boolean.parseBoolean(randomAccessFile.readLine());
      fBasicSalary = new BigDecimal(randomAccessFile.readLine());
      fPANNumber = randomAccessFile.readLine();
      fAadharCardNumber = randomAccessFile.readLine(); 
     if(fAadharCardNumber.equalsIgnoreCase(aadharCardNumber))
     {
       employeeDTO = new EmployeeDTO();
       employeeDTO.setEmployeeId(fEmployeeId);
       employeeDTO.setName(fName);
       employeeDTO.setDesignationCode(fDesignationCode);
       employeeDTO.setDateOfBirth(fDateOfBirth);
       employeeDTO.setGender((fGender=='M')?GENDER.MALE:GENDER.FEMALE);
       employeeDTO.setIsIndian(fIsIndian);
       employeeDTO.setBasicSalary(fBasicSalary);
       employeeDTO.setPANNumber(fPANNumber);
       employeeDTO.setAadharCardNumber(fAadharCardNumber);
        
       randomAccessFile.close();
       return employeeDTO;
     }
    }
     randomAccessFile.close(); 
     throw new DAOException("Invalid Aadhar Card Number : "+aadharCardNumber);
   }catch(IOException ioexception)
    {
     throw new DAOException(ioexception.getMessage());
    }
 }
 public boolean EmployeeIdExists(String employeeId) throws DAOException
 {
   if(employeeId==null) return false;
   employeeId=employeeId.trim();
   if(employeeId.length()==0) return false; 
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
    String fEmployeeId;
    int x;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
     fEmployeeId = randomAccessFile.readLine();
     if(fEmployeeId.equalsIgnoreCase(employeeId))
     {
      randomAccessFile.close();
      return true; 
     }
      for(x=1;x<=8;x++) randomAccessFile.readLine();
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
    String fPanNumber;
    int x;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    { 
     for(x=1;x<=7;x++) randomAccessFile.readLine();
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
     for(x=1;x<=8;x++) randomAccessFile.readLine();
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
public int getCount() throws DAOException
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
 public int getCountByDesignation(int designationCode) throws DAOException
 {
   try 
   {
     if(new DesignationDAO().codeExists(designationCode) == false) throw new DAOException("invalid Designation Code : "+designationCode);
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
    int fDesignationCode;
    int recordCount = 0;
    int x;
    while(randomAccessFile.getFilePointer()<randomAccessFile.length())
    {
      randomAccessFile.readLine();
      randomAccessFile.readLine();
      fDesignationCode = Integer.parseInt(randomAccessFile.readLine()); 
      if(fDesignationCode==designationCode) recordCount++;
      for(x=1;x<=6;x++)randomAccessFile.readLine();
    }   
    randomAccessFile.close();
    return recordCount;
   }catch(IOException ioexception)
    {
      throw new DAOException(ioexception.getMessage());
    }
 }
}