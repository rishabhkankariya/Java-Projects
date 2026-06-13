package com.imagine.machines.hr.bl.managers;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.dl.dto.*;
import com.imagine.machines.hr.dl.dao.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.enums.*;
import java.util.*;
import java.math.*;
import java.text.*;
public class StudentManager implements StudentManagerInterface
{
 private Map<String,StudentInterface> studentIdWiseStudentsMap;
 private Map<String,StudentInterface> panNumberWiseStudentsMap; 
 private Map<String,StudentInterface> aadharCardNumberWiseStudentsMap; 
 private Map<Integer,Set<StudentInterface>> departmentCodeWiseStudentsMap;
 private Set<StudentInterface> studentsSet;   
 private StudentManager() throws BLException
 {
  populateDataStructures();
 }
 private void populateDataStructures() throws BLException
 {  
   this.studentIdWiseStudentsMap = new HashMap<>();
   this.panNumberWiseStudentsMap = new HashMap<>();
   this.aadharCardNumberWiseStudentsMap = new HashMap<>(); 
   this.departmentCodeWiseStudentsMap = new HashMap<>();
   this.studentsSet = new TreeSet<>();
   try
   {
    Set<StudentDTOInterface> dlStudents;
    dlStudents = new StudentDAO().getAll();
    StudentInterface student;
    DepartmentManagerInterface departmentManager;
    departmentManager = DepartmentManager.getDepartmentManager();
    DepartmentInterface department;
    Set<StudentInterface> ets;
    for(StudentDTOInterface dlStudent:dlStudents)
    {
     student = new Student();
     student.setStudentId(dlStudent.getStudentId());
     student.setStudentName(dlStudent.getStudentName());
     department = departmentManager.getByDepartmentCode(dlStudent.getDepartmentCode());
     student.setDepartment(department);
     student.setStudentDateOfBirth(dlStudent.getStudentDateOfBirth());
     if(dlStudent.getStudentGender()=='M')
     {
      student.setStudentGender(GENDER.MALE);
     }
     else
     {
      student.setStudentGender(GENDER.FEMALE);
     }
     student.setStudentAddress(dlStudent.getStudentAddress());
     student.setStudentReligion(dlStudent.getStudentReligion());
     student.setStudentIsFromMp(dlStudent.getStudentIsFromMp());
     student.setStudentFee(dlStudent.getStudentFee());
     student.setPanNumber(dlStudent.getPanNumber());
     student.setAadharCardNumber(dlStudent.getAadharCardNumber());
    
     this.studentIdWiseStudentsMap.put(student.getStudentId().toUpperCase(),student);  
     this.panNumberWiseStudentsMap.put(student.getPanNumber().toUpperCase(),student);
     this.aadharCardNumberWiseStudentsMap.put(student.getAadharCardNumber().toUpperCase(),student);
     this.studentsSet.add(student);
     ets = this.departmentCodeWiseStudentsMap.get(department.getCode());
     if(ets==null)
     {
      ets = new TreeSet<>();
      ets.add(student);
      departmentCodeWiseStudentsMap.put(department.getCode(),ets);  
     }
     else
     {
      ets.add(student);     
     }
    }
   }catch(DAOException daoException)
    { 
     BLException blException = new BLException();
     blException.setGenericException(daoException.getMessage()); 
     throw blException; 
    }
}
private static StudentManager studentManager = null;
public static StudentManager getStudentManager() throws BLException
{
   if(studentManager==null) studentManager = new StudentManager();
   return studentManager; 
}
public void addStudent(StudentInterface student) throws BLException
{
  BLException blException = new BLException();
  String studentId = student.getStudentId();
  String name = student.getStudentName();
  DepartmentInterface department = student.getDepartment();
  int departmentCode = 0;
  Date  DateOfBirth = student.getStudentDateOfBirth();
  char gender = student.getStudentGender();
  String address = student.getStudentAddress();
  String religion = student.getStudentReligion();
  boolean isFromMp =  student.getStudentIsFromMp();
  BigDecimal Fee = student.getStudentFee(); 
  String panNumber = student.getPanNumber();
  String aadharCardNumber = student.getAadharCardNumber();
  if(student==null)
  {
   studentId = studentId.trim();
   if(studentId.length()>0)
   {
    blException.addException("studentId","Student Id. Should Be Nil/Empty");
   }
  } 
  if(name==null)
  {
    blException.addException("name","Student Name Required");
  }
  else
  {
    name = name.trim();
    if(name.length()==0) blException.addException("name","Student Name Required");
  }
  DepartmentManagerInterface departmentManager;
  departmentManager = DepartmentManager.getDepartmentManager();
  if(department==null)
  {
   blException.addException("department","Student Department Required");
  }
  else
  {
    departmentCode = department.getCode();
    if(departmentManager.departmentCodeExists(department.getCode())==false)
    {
     blException.addException("department","Invalid department");
    }
  }
  if(DateOfBirth==null)
  {
   blException.addException("dateOfBirth","Student Date of Birth Required");
  }
  if(gender==' ')
  {
   blException.addException("gender","Student Gender Required");
  }
   if(address==null)
  {
    blException.addException("address","Student Address Required");
  }
  else
  {
    address = address.trim();
    if(address.length()==0) blException.addException("address","Student Address Required");
  }
   if(religion==null)
  {
    blException.addException("religion","Student Religion Required");
  }
  else
  {
    religion = religion.trim();
    if(religion.length()==0) blException.addException("religion","Student Religion Required");
  }
  if(Fee==null)
  {
   blException.addException("Fee","Student Fee Required");
  }
  else
  {
   if(Fee.signum()==-1)
   {
     blException.addException("Fee","Student Fee Cannot Be Negative!");
   }
  }
  if(panNumber==null)
  {
     blException.addException("panNumber","Student PAN Number Required");
  }
  else
  { 
   panNumber = panNumber.trim();
   if(panNumber.length()==0)
   {
      blException.addException("panNumber","Studnet PAN Number Required");
   }
  }
  if(aadharCardNumber==null)
  {
     blException.addException("aadharCardNumber","Student Aadhar Card Number Required");
  }
  else
  { 
   aadharCardNumber = aadharCardNumber.trim();
   if(aadharCardNumber.length()==0)
   {
      blException.addException("aadharCardNumber","Student Aadhar Card Number Required");
   }
  }
  if(panNumber!=null && panNumber.length()>0)
  {
    if(panNumberWiseStudentsMap.containsKey(panNumber.toUpperCase()))
    {
       blException.addException("panNumber","Student PAN Number "+panNumber+" exists");
    }
  }
  if(aadharCardNumber!=null && aadharCardNumber.length()>0)
  {
    if(aadharCardNumberWiseStudentsMap.containsKey(aadharCardNumber.toUpperCase()))
    {
       blException.addException("aadharCardNumber","Student Aadhar Card Number "+aadharCardNumber+" exists");
    }
  }
  if(blException.hasException())
  {
    throw blException;
  }
  try
  {
   StudentDAOInterface studentDAO;
   studentDAO = new StudentDAO();
   StudentDTOInterface dlStudent;
   dlStudent = new StudentDTO();
   dlStudent.setStudentName(name);
   dlStudent.setDepartmentCode(department.getCode());
   dlStudent.setStudentDateOfBirth(DateOfBirth);
   dlStudent.setStudentGender((gender=='M')?GENDER.MALE:GENDER.FEMALE); 
   dlStudent.setStudentAddress(address);
   dlStudent.setStudentReligion(religion);
   dlStudent.setStudentIsFromMp(isFromMp);
   dlStudent.setStudentFee(Fee);
   dlStudent.setPanNumber(panNumber);
   dlStudent.setAadharCardNumber(aadharCardNumber);
   studentDAO.add(dlStudent);
   student.setStudentId(dlStudent.getStudentId());
   StudentInterface dsStudent = new Student();
   dsStudent.setStudentId(student.getStudentId());
   dsStudent.setStudentName(student.getStudentName());
   dsStudent.setDepartment(((DepartmentManager)departmentManager).getDSDepartmentByCode(department.getCode()));
   dsStudent.setStudentDateOfBirth((Date)DateOfBirth.clone());
   dsStudent.setStudentGender((gender=='M')?GENDER.MALE:GENDER.FEMALE);
   dsStudent.setStudentAddress(student.getStudentAddress());
   dsStudent.setStudentReligion(student.getStudentReligion());
   dsStudent.setStudentIsFromMp(isFromMp); 
   dsStudent.setStudentFee(Fee); 
   dsStudent.setPanNumber(panNumber);
   dsStudent.setAadharCardNumber(aadharCardNumber);
   studentsSet.add(dsStudent);
   studentIdWiseStudentsMap.put(dsStudent.getStudentId().toUpperCase(),dsStudent);
   panNumberWiseStudentsMap.put(panNumber.toUpperCase(),dsStudent);
   aadharCardNumberWiseStudentsMap.put(aadharCardNumber.toUpperCase(),dsStudent);
   Set<StudentInterface> ets;
   ets = departmentCodeWiseStudentsMap.get(dsStudent.getDepartment().getCode());
   if(ets==null)
   {
     ets = new TreeSet<>();
     ets.add(dsStudent);
     departmentCodeWiseStudentsMap.put(dsStudent.getDepartment().getCode(),ets);  
   }
   else
   {
     ets.add(dsStudent);     
   }
  }catch(DAOException daoException)
   {
    blException.setGenericException(daoException.getMessage());
    throw blException;
   }
}
public void updateStudent(StudentInterface student) throws BLException
{ 
  BLException blException = new BLException();
  String studentId = student.getStudentId();
  String name = student.getStudentName();
  DepartmentInterface department = student.getDepartment();
  int departmentCode = 0;
  Date  DateOfBirth = student.getStudentDateOfBirth();
  char gender = student.getStudentGender();
  String address = student.getStudentAddress();
  String religion = student.getStudentReligion();
  boolean isFromMp =  student.getStudentIsFromMp();
  BigDecimal Fee = student.getStudentFee(); 
  String panNumber = student.getPanNumber();
  String aadharCardNumber = student.getAadharCardNumber();
  if(student==null)
  {
   studentId = studentId.trim();
   if(studentId.length()>0)
   {
    blException.addException("studentId","Student Id. Should Be Nil/Empty");
   }
  } 
  if(studentId==null)
  {
   blException.addException("studentId","Student Id Required");
  }
  else
  {
   studentId = studentId.trim();
   if(studentId.length()==0)
   {
    blException.addException("studentId","Student Id Required"); 
   }
   else
   {
    if(studentIdWiseStudentsMap.containsKey(studentId.toUpperCase())==false)
    {
     blException.addException("studentId","Invalid Student Id "+studentId);
    }
   }
  }
  if(name==null)
  {
    blException.addException("name","Student Name Required");
  }
  else
  {
    name = name.trim();
    if(name.length()==0) blException.addException("name","Student Name Required");
  }
  DepartmentManagerInterface departmentManager;
  departmentManager = DepartmentManager.getDepartmentManager();
  if(department==null)
  {
   blException.addException("department","Student Department Required");
  }
  else
  {
    departmentCode = department.getCode();
    if(departmentManager.departmentCodeExists(department.getCode())==false)
    {
     blException.addException("department","Invalid department");
    }
  }
  if(DateOfBirth==null)
  {
   blException.addException("dateOfBirth","Student Date of Birth Required");
  }
  if(gender==' ')
  {
   blException.addException("gender","Student Gender Required");
  }
   if(address==null)
  {
    blException.addException("address","Student Address Required");
  }
  else
  {
    address = address.trim();
    if(address.length()==0) blException.addException("address","Student Address Required");
  }
   if(religion==null)
  {
    blException.addException("religion","Student Religion Required");
  }
  else
  {
    religion = religion.trim();
    if(religion.length()==0) blException.addException("religion","Student Religion Required");
  }
  if(Fee==null)
  {
   blException.addException("Fee","Student Fee Required");
  }
  else
  {
   if(Fee.signum()==-1)
   {
     blException.addException("Fee","Student Fee Cannot Be Negative!");
   }
  }
  if(panNumber==null)
  {
     blException.addException("panNumber","Student PAN Number Required");
  }
  else
  { 
   panNumber = panNumber.trim();
   if(panNumber.length()==0)
   {
      blException.addException("panNumber","Studnet PAN Number Required");
   }
  }
  if(aadharCardNumber==null)
  {
     blException.addException("aadharCardNumber","Student Aadhar Card Number Required");
  }
  else
  { 
   aadharCardNumber = aadharCardNumber.trim();
   if(aadharCardNumber.length()==0)
   {
      blException.addException("aadharCardNumber","Student Aadhar Card Number Required");
   }
  }
  if(panNumber!=null && panNumber.length()>0)
  {
    StudentInterface ee = panNumberWiseStudentsMap.get(panNumber.toUpperCase());
    if(ee!=null && ee.getStudentId().equalsIgnoreCase(studentId)==false)
    {
     blException.addException("panNumber","Student PAN Number "+panNumber+" exists");
    }
  }
  if(aadharCardNumber!=null && aadharCardNumber.length()>0)
  {
    StudentInterface ee = aadharCardNumberWiseStudentsMap.get(aadharCardNumber.toUpperCase());
    if(ee!=null && ee.getStudentId().equalsIgnoreCase(studentId)==false)
    {
     blException.addException("aadharCardNumber","Student Aadhar Card Number "+aadharCardNumber+" exists");
    } 
  }
  if(blException.hasException())
  {
    throw blException;
  }
  try
  {
   StudentInterface dsStudent;
   dsStudent = studentIdWiseStudentsMap.get(studentId.toUpperCase());
   String oldPANNumber = dsStudent.getPanNumber();
   String oldAadharCardNumber = dsStudent.getAadharCardNumber();
   int oldDepartmentCode = dsStudent.getDepartment().getCode(); 
   StudentDAOInterface  studentDAO;
   studentDAO = new StudentDAO();
   StudentDTOInterface dlStudent;
   dlStudent = new StudentDTO();
  
   dlStudent.setStudentId(dsStudent.getStudentId());
   dlStudent.setStudentName(name);
   dlStudent.setDepartmentCode(department.getCode());
   dlStudent.setStudentDateOfBirth(DateOfBirth);
   dlStudent.setStudentGender((gender=='M')?GENDER.MALE:GENDER.FEMALE); 
   dlStudent.setStudentAddress(address);
   dlStudent.setStudentReligion(religion);
   dlStudent.setStudentIsFromMp(isFromMp);
   dlStudent.setStudentFee(Fee);
   dlStudent.setPanNumber(panNumber);
   dlStudent.setAadharCardNumber(aadharCardNumber);
  
   studentDAO.update(dlStudent);
   dsStudent.setStudentName(student.getStudentName());
   dsStudent.setDepartment(((DepartmentManager)departmentManager).getDSDepartmentByCode(department.getCode()));
   dsStudent.setStudentDateOfBirth((Date)DateOfBirth.clone());
   dsStudent.setStudentGender((gender=='M')?GENDER.MALE:GENDER.FEMALE);
   dsStudent.setStudentAddress(student.getStudentAddress());
   dsStudent.setStudentReligion(student.getStudentReligion());
   dsStudent.setStudentIsFromMp(isFromMp); 
   dsStudent.setStudentFee(Fee); 
   dsStudent.setPanNumber(panNumber);
   dsStudent.setAadharCardNumber(aadharCardNumber);
   studentsSet.remove(dsStudent);
   studentIdWiseStudentsMap.remove(studentId.toUpperCase());
   panNumberWiseStudentsMap.remove(oldPANNumber.toUpperCase());
   aadharCardNumberWiseStudentsMap.remove(oldAadharCardNumber.toUpperCase());
 
   studentsSet.add(dsStudent);
   studentIdWiseStudentsMap.put(dsStudent.getStudentId().toUpperCase(),dsStudent);
   panNumberWiseStudentsMap.put(panNumber.toUpperCase(),dsStudent);
   aadharCardNumberWiseStudentsMap.put(aadharCardNumber.toUpperCase(),dsStudent);
   if(oldDepartmentCode != dsStudent.getDepartment().getCode())
   {  
    Set<StudentInterface> ets;
    ets= this.departmentCodeWiseStudentsMap.get(oldDepartmentCode);
    ets.remove(dsStudent);
    ets = this.departmentCodeWiseStudentsMap.get(dsStudent.getDepartment().getCode());
    if(ets==null)
    {
     ets = new TreeSet<>();
     ets.add(dsStudent);
     departmentCodeWiseStudentsMap.put(dsStudent.getDepartment().getCode(),ets);  
    }
    else
    {
     ets.add(dsStudent);     
    }
   }
  }catch(DAOException daoException)
   {
    blException.setGenericException(daoException.getMessage());
    throw blException;
   }
}
public void removeStudent(String studentId) throws BLException
{
  if(studentId==null)
  {
    BLException blException = new BLException();  
    blException.addException("studentId","Student Id Required");
    throw blException;
  }
  else
  {
   studentId = studentId.trim();
   if(studentId.length()==0)
   {
    BLException blException = new BLException();
    blException.addException("studentId","Student Id Required");
    throw blException; 
   }
   else
   {
    if(studentIdWiseStudentsMap.containsKey(studentId.toUpperCase())==false)
    {
     BLException blException = new BLException();
     blException.addException("studentId","Invalid Student Id "+studentId);
     throw blException;
    }
   }
  }
  try
  {
   StudentInterface dsStudent;
   dsStudent = studentIdWiseStudentsMap.get(studentId.toUpperCase());
     
   StudentDAOInterface  studentDAO;
   studentDAO = new StudentDAO();
   studentDAO.delete(dsStudent.getStudentId().toUpperCase());
   studentsSet.remove(dsStudent);

   studentIdWiseStudentsMap.remove(studentId.toUpperCase());
   panNumberWiseStudentsMap.remove(dsStudent.getPanNumber().toUpperCase());
   aadharCardNumberWiseStudentsMap.remove(dsStudent.getAadharCardNumber().toUpperCase());
   
   Set<StudentInterface> ets;
   ets= this.departmentCodeWiseStudentsMap.get(dsStudent.getDepartment().getCode());
   ets.remove(dsStudent);
  }catch(DAOException daoException)
   {
    BLException blException = new BLException();
    blException.setGenericException(daoException.getMessage());
    throw blException;
   }
}
public StudentInterface getStudentByStudentId(String studentId) throws BLException
{
  StudentInterface dsStudent = studentIdWiseStudentsMap.get(studentId.toUpperCase());
  if(dsStudent==null)
  {
    BLException blException = new BLException();
    blException.addException("studentId","Invalid Student Id. "+studentId);
    throw blException;
  }
  StudentInterface student = new Student();
  student.setStudentId(dsStudent.getStudentId());
  student.setStudentName(dsStudent.getStudentName());
  DepartmentInterface dsDepartment = dsStudent.getDepartment();
  DepartmentInterface department = new Department(); 
  department.setCode(dsDepartment.getCode());
  department.setTitle(dsDepartment.getTitle());
  student.setDepartment(department);
  student.setStudentDateOfBirth((Date)dsStudent.getStudentDateOfBirth().clone());
  student.setStudentGender((dsStudent.getStudentGender()=='M')?GENDER.MALE:GENDER.FEMALE);
  student.setStudentAddress(dsStudent.getStudentAddress());
  student.setStudentReligion(dsStudent.getStudentReligion());
  student.setStudentIsFromMp(dsStudent.getStudentIsFromMp());
  student.setStudentFee(dsStudent.getStudentFee());
  student.setPanNumber(dsStudent.getPanNumber());
  student.setAadharCardNumber(dsStudent.getAadharCardNumber());
  return student;
}
public StudentInterface getStudentByPANNumber(String panNumber) throws BLException
{
  StudentInterface dsStudent = panNumberWiseStudentsMap.get(panNumber.toUpperCase());
  if(dsStudent==null)
  {
    BLException blException = new BLException();
    blException.addException("panNumber","Invalid PAN Number. "+panNumber);
    throw blException;
  }
  StudentInterface student = new Student();
  student.setStudentId(dsStudent.getStudentId());
  student.setStudentName(dsStudent.getStudentName());
  DepartmentInterface dsDepartment = dsStudent.getDepartment();
  DepartmentInterface department = new Department(); 
  department.setCode(dsDepartment.getCode());
  department.setTitle(dsDepartment.getTitle());
  student.setDepartment(department);
  student.setStudentDateOfBirth((Date)dsStudent.getStudentDateOfBirth().clone());
  student.setStudentGender((dsStudent.getStudentGender()=='M')?GENDER.MALE:GENDER.FEMALE);
  student.setStudentAddress(dsStudent.getStudentAddress());
  student.setStudentReligion(dsStudent.getStudentReligion());
  student.setStudentIsFromMp(dsStudent.getStudentIsFromMp());
  student.setStudentFee(dsStudent.getStudentFee());
  student.setPanNumber(dsStudent.getPanNumber());
  student.setAadharCardNumber(dsStudent.getAadharCardNumber());
  return student;
} 
public StudentInterface getStudentByAadharCardNumber(String aadharCardNumber) throws BLException
{
  StudentInterface dsStudent = aadharCardNumberWiseStudentsMap.get(aadharCardNumber.toUpperCase());
  if(dsStudent==null)
  {
    BLException blException = new BLException();
    blException.addException("aadharCardNumber","Invalid Aadhar Card Number. "+aadharCardNumber);
    throw blException;
  } 
  StudentInterface student = new Student();
  student.setStudentId(dsStudent.getStudentId());
  student.setStudentName(dsStudent.getStudentName());
  DepartmentInterface dsDepartment = dsStudent.getDepartment();
  DepartmentInterface department = new Department(); 
  department.setCode(dsDepartment.getCode());
  department.setTitle(dsDepartment.getTitle());
  student.setDepartment(department);
  student.setStudentDateOfBirth((Date)dsStudent.getStudentDateOfBirth().clone());
  student.setStudentGender((dsStudent.getStudentGender()=='M')?GENDER.MALE:GENDER.FEMALE);
  student.setStudentAddress(dsStudent.getStudentAddress());
  student.setStudentReligion(dsStudent.getStudentReligion());
  student.setStudentIsFromMp(dsStudent.getStudentIsFromMp());
  student.setStudentFee(dsStudent.getStudentFee());
  student.setPanNumber(dsStudent.getPanNumber());
  student.setAadharCardNumber(dsStudent.getAadharCardNumber());
  return student; 
}
public int getStudentCount()
{
 return studentsSet.size();
}
public boolean studentIdExists(String studentId)
{
 return studentIdWiseStudentsMap.containsKey(studentId.toUpperCase());
}
public boolean studentPANNumberExists(String panNumber)
{
 return panNumberWiseStudentsMap.containsKey(panNumber.toUpperCase());
}
public boolean studentAadharCardNumberExists(String aadharCardNumber)
{
 return aadharCardNumberWiseStudentsMap.containsKey(aadharCardNumber.toUpperCase());
}
public Set<StudentInterface> getStudents()
{
 Set<StudentInterface> students = new TreeSet<>();
 StudentInterface student;
 DepartmentInterface dsDepartment;
 DepartmentInterface department;
 for(StudentInterface dsStudent:studentsSet)
 {
  student = new Student();
  student.setStudentId(dsStudent.getStudentId());
  student.setStudentName(dsStudent.getStudentName());
  dsDepartment = dsStudent.getDepartment();
  department = new Department(); 
  department.setCode(dsDepartment.getCode());
  department.setTitle(dsDepartment.getTitle());
  student.setDepartment(department);
  student.setStudentDateOfBirth((Date)dsStudent.getStudentDateOfBirth().clone());
  student.setStudentGender((dsStudent.getStudentGender()=='M')?GENDER.MALE:GENDER.FEMALE);
  student.setStudentAddress(dsStudent.getStudentAddress());
  student.setStudentReligion(dsStudent.getStudentReligion());
  student.setStudentIsFromMp(dsStudent.getStudentIsFromMp());
  student.setStudentFee(dsStudent.getStudentFee());
  student.setPanNumber(dsStudent.getPanNumber());
  student.setAadharCardNumber(dsStudent.getAadharCardNumber());
  students.add(student);
 }
  return students;
}
public Set<StudentInterface> getStudentByDepartmentCode(int departmentCode) throws BLException
{
 DepartmentManagerInterface departmentManager;
 departmentManager = DepartmentManager.getDepartmentManager(); 
 if(departmentManager.departmentCodeExists(departmentCode)==false)
 {
  BLException blException = new BLException();
  blException.setGenericException("Invalid Department Code "+departmentCode);
  throw blException;
 }
 Set<StudentInterface> students = new TreeSet<>();  
 Set<StudentInterface> ets;
 ets= departmentCodeWiseStudentsMap.get(departmentCode);
 if(ets==null)
 {
  return students;
 }
 StudentInterface student;
 DepartmentInterface dsDepartment;
 DepartmentInterface department;
 for(StudentInterface dsStudent:ets)
 {
  student = new Student();
  student.setStudentId(dsStudent.getStudentId());
  student.setStudentName(dsStudent.getStudentName());
  dsDepartment = dsStudent.getDepartment();
  department = new Department(); 
  department.setCode(dsDepartment.getCode());
  department.setTitle(dsDepartment.getTitle());
  student.setDepartment(department);
  student.setStudentDateOfBirth((Date)dsStudent.getStudentDateOfBirth().clone());
  student.setStudentGender((dsStudent.getStudentGender()=='M')?GENDER.MALE:GENDER.FEMALE);
  student.setStudentAddress(dsStudent.getStudentAddress());
  student.setStudentReligion(dsStudent.getStudentReligion());
  student.setStudentIsFromMp(dsStudent.getStudentIsFromMp());
  student.setStudentFee(dsStudent.getStudentFee());
  student.setPanNumber(dsStudent.getPanNumber());
  student.setAadharCardNumber(dsStudent.getAadharCardNumber());
  students.add(student);
 }
  return students;
}
public int getStudentCountByDepartmentCode(int departmentCode) throws BLException
{
  Set<StudentInterface> ets;
  ets = this.departmentCodeWiseStudentsMap.get(departmentCode); 
  if(ets==null) return 0;
  return ets.size();
}
public boolean departmentAlloted(int departmentCode) throws BLException
{
  return this.departmentCodeWiseStudentsMap.containsKey(departmentCode); 
}
}