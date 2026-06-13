package com.imagine.machines.hr.dl.dao;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.dto.*;
import java.util.*;
import java.io.*;
public class DepartmentDAO implements DepartmentDAOInterface
{
 private final static String FILE_NAME="department.data";
 public void add(DepartmentDTOInterface departmentDTO) throws DAOException
 {
  if(departmentDTO == null) throw new DAOException("Department details is null");  
  String departmentName = departmentDTO.getDepartmentName();
  if(departmentName == null) throw new DAOException("department Name is null");
  departmentName = departmentName.trim();
  if(departmentName.length()==0) throw new DAOException("department Name length is zero");
  try
  {
   File file = new File(FILE_NAME);   
   RandomAccessFile randomAccessFile;
   randomAccessFile = new RandomAccessFile(file,"rw");
   int lastGeneratedCode = 0; 
   int recordCount = 0;
   String LastGeneratedCodeString = "";
   String recordCountString = ""; 
   
   if(randomAccessFile.length()==0)
   {
     LastGeneratedCodeString="0";
     while(LastGeneratedCodeString.length()<10) LastGeneratedCodeString +=" ";
     recordCountString = "0";
     while(recordCountString.length()<10) recordCountString +=" ";
    
     randomAccessFile.writeBytes(LastGeneratedCodeString+"\n");
     randomAccessFile.writeBytes(recordCountString+"\n");
   }
   else
   {
     LastGeneratedCodeString = randomAccessFile.readLine().trim();
     lastGeneratedCode = Integer.parseInt(LastGeneratedCodeString);
     recordCountString = randomAccessFile.readLine().trim();
     recordCount = Integer.parseInt(recordCountString);
   }
   int fCode; 
   String fDepartmentName;
  
   while(randomAccessFile.getFilePointer()<randomAccessFile.length())
   {
    fCode = Integer.parseInt(randomAccessFile.readLine());
    fDepartmentName = randomAccessFile.readLine();
    
    if(fDepartmentName.equalsIgnoreCase(departmentName))
    {
     randomAccessFile.close();
     throw new DAOException("Department Name : "+departmentName+" exists.");
    }
   }
   int Code = lastGeneratedCode + 1;
   randomAccessFile.writeBytes(String.valueOf(Code)+"\n");
   randomAccessFile.writeBytes(departmentName+"\n");
   departmentDTO.setDepartmentCode(Code);
   lastGeneratedCode ++;
   recordCount ++;
   LastGeneratedCodeString = String.valueOf(lastGeneratedCode);
   while(LastGeneratedCodeString.length()<10) LastGeneratedCodeString +=" ";
   recordCountString = String.valueOf(recordCount);
   while(recordCountString.length()<10) recordCountString +=" ";
   
   randomAccessFile.seek(0);
   randomAccessFile.writeBytes(LastGeneratedCodeString+"\n"); 
   randomAccessFile.writeBytes(recordCountString+"\n");
   randomAccessFile.close();
  }catch(IOException ioexception)
   {
    throw new DAOException(ioexception.getMessage());
   } 
 }
public void update(DepartmentDTOInterface departmentDTO) throws DAOException
{
  if(departmentDTO==null) throw new DAOException("Department is null");
  int DepartmentCode = departmentDTO.getDepartmentCode();
  if(DepartmentCode<=0) throw new DAOException("Invalid Department Code : "+DepartmentCode);
  String DepartmentName = departmentDTO.getDepartmentName();
  if(DepartmentName==null) throw new DAOException("Department is null");  
  DepartmentName = DepartmentName.trim();
  if(DepartmentName.length()==0) throw new DAOException("Length of Department is zero");
  try
  {
   File file = new File(FILE_NAME);
   if(!file.exists()) throw new DAOException("Invalid Department Code : "+DepartmentCode);
   RandomAccessFile randomAccessFile;
   randomAccessFile = new RandomAccessFile(file,"rw");  
   if(randomAccessFile.length()==0)
   {
    randomAccessFile.close();
    throw new DAOException("Invalid Department Code : "+DepartmentCode);  
   }  
   int fDepartmentCode;
   String fDepartmentName;
  
   randomAccessFile.readLine();
   randomAccessFile.readLine();
   boolean found = false;
   
   while(randomAccessFile.getFilePointer()<randomAccessFile.length())
   {
    fDepartmentCode = Integer.parseInt(randomAccessFile.readLine());
    if(fDepartmentCode==DepartmentCode)
    {
     found = true; 
     break;
    }
    randomAccessFile.readLine();
   } 
   if(found==false)
   {
     randomAccessFile.close();
     throw new DAOException("Invalid Department Code : "+DepartmentCode);
   }
   randomAccessFile.seek(0);
   randomAccessFile.readLine();
   randomAccessFile.readLine();
   while(randomAccessFile.getFilePointer()<randomAccessFile.length())
   {
     fDepartmentCode = Integer.parseInt(randomAccessFile.readLine());
     fDepartmentName = randomAccessFile.readLine();
     if(fDepartmentCode != DepartmentCode && DepartmentName.equalsIgnoreCase(fDepartmentName)==true)
     {
       randomAccessFile.close();
       throw new DAOException("DepartmentName : "+DepartmentCode+" exists");
     }
   }
   File tmpFile = new File("tmp.data");
   if(tmpFile.exists()) tmpFile.delete();
   RandomAccessFile tmpRandomAccessFile;
   tmpRandomAccessFile = new RandomAccessFile(tmpFile,"rw");
   randomAccessFile.seek(0);
   tmpRandomAccessFile.writeBytes(randomAccessFile.readLine()+"\n");
   tmpRandomAccessFile.writeBytes(randomAccessFile.readLine()+"\n");  

   while(randomAccessFile.getFilePointer()<randomAccessFile.length())
   {
    fDepartmentCode = Integer.parseInt(randomAccessFile.readLine());
    fDepartmentName = randomAccessFile.readLine();
    if(DepartmentCode != fDepartmentCode)
    {
     tmpRandomAccessFile.writeBytes(String.valueOf(fDepartmentCode)+"\n");
     tmpRandomAccessFile.writeBytes(fDepartmentName+"\n");
    }
    else
    {
     tmpRandomAccessFile.writeBytes(String.valueOf(DepartmentCode)+"\n");
     tmpRandomAccessFile.writeBytes(DepartmentName+"\n");
    }
   }
   randomAccessFile.seek(0);
   tmpRandomAccessFile.seek(0);
   while(tmpRandomAccessFile.getFilePointer()<tmpRandomAccessFile.length())
   {
     randomAccessFile.writeBytes(tmpRandomAccessFile.readLine()+"\n"); 
   }
   randomAccessFile.setLength(tmpRandomAccessFile.length());
   tmpRandomAccessFile.setLength(0);
   randomAccessFile.close();
 }catch(IOException ioexception)
  {
    throw new DAOException(ioexception.getMessage());
  } 
}
public void delete(int DepartmentCode) throws DAOException
{
 String fDepartmentName="";
 if(DepartmentCode<=0) throw new DAOException("Invalid Department Code : "+DepartmentCode);
 try
 { 
  File file = new File(FILE_NAME);
  if(!file.exists()) throw new DAOException("Invalid Department Code : "+DepartmentCode);
  RandomAccessFile randomAccessFile;
  randomAccessFile = new RandomAccessFile(file,"rw");  
  if(randomAccessFile.length()==0)
  {
   randomAccessFile.close();
   throw new DAOException("Invalid Department Code : "+DepartmentCode);  
  }  
  int fDepartmentCode;
  randomAccessFile.readLine();
  int recordCount =Integer.parseInt(randomAccessFile.readLine().trim());
  boolean found = false;
  while(randomAccessFile.getFilePointer()<randomAccessFile.length())
  {
    fDepartmentCode = Integer.parseInt(randomAccessFile.readLine());
    fDepartmentName  = randomAccessFile.readLine();
    if(fDepartmentCode==DepartmentCode)
    {
     found = true; 
     break;
    }
  } 
  if(found==false)
  {
    randomAccessFile.close();
    throw new DAOException("Invalid Department Code : "+DepartmentCode);
  }
  if(new StudentDAO().isDepartmentAlloted(DepartmentCode))
  {
    randomAccessFile.close(); 
    throw new DAOException("Student Exists with department: "+fDepartmentName);
  }
  File tmpFile = new File("tmp.data");
  if(tmpFile.exists()) tmpFile.delete();
  RandomAccessFile tmpRandomAccessFile;
  tmpRandomAccessFile = new RandomAccessFile(tmpFile,"rw");
  randomAccessFile.seek(0);
  tmpRandomAccessFile.writeBytes(randomAccessFile.readLine()+"\n");
  tmpRandomAccessFile.writeBytes(randomAccessFile.readLine()+"\n");  
  while(randomAccessFile.getFilePointer()<randomAccessFile.length())
  {
   fDepartmentCode = Integer.parseInt(randomAccessFile.readLine());
   fDepartmentName = randomAccessFile.readLine();
   if(DepartmentCode != fDepartmentCode)
   {
    tmpRandomAccessFile.writeBytes(String.valueOf(fDepartmentCode)+"\n");
    tmpRandomAccessFile.writeBytes(fDepartmentName+"\n");
   }
  }
  randomAccessFile.seek(0);
  tmpRandomAccessFile.seek(0);
  randomAccessFile.writeBytes(tmpRandomAccessFile.readLine());
  randomAccessFile.writeBytes("\n");
  tmpRandomAccessFile.readLine();
  
  String recordCountString = String.valueOf(recordCount-1);
  
  while(recordCountString.length() < 10) recordCountString +=" ";
  randomAccessFile.writeBytes(recordCountString);
  randomAccessFile.writeBytes("\n");
  while(tmpRandomAccessFile.getFilePointer()<tmpRandomAccessFile.length())
  {
   randomAccessFile.writeBytes(tmpRandomAccessFile.readLine()+"\n");
  }
  randomAccessFile.setLength(tmpRandomAccessFile.length());
  tmpRandomAccessFile.setLength(0);
  randomAccessFile.close();
  tmpRandomAccessFile.close();
 }catch(IOException ioexception)
  {
    throw new DAOException(ioexception.getMessage());
  }
}
public Set<DepartmentDTOInterface> getAll() throws DAOException
{
   Set <DepartmentDTOInterface> departments;  
   departments = new TreeSet<>();
   try
   {
     File file = new File(FILE_NAME);
     if(file.exists()==false) return departments;
     RandomAccessFile randomAccessFile;
     randomAccessFile = new RandomAccessFile(file,"rw");
    
     if(randomAccessFile.length()==0)
     {
       randomAccessFile.close();
       return departments;
     } 
     randomAccessFile.readLine();
     randomAccessFile.readLine();
     
     while(randomAccessFile.getFilePointer()<randomAccessFile.length())
     {
       DepartmentDTO departmentDTO;
       departmentDTO = new DepartmentDTO();
       departmentDTO.setDepartmentCode(Integer.parseInt(randomAccessFile.readLine()));
       departmentDTO.setDepartmentName(randomAccessFile.readLine());
       departments.add(departmentDTO);
     }
     randomAccessFile.close();
     return departments;
   }catch(IOException ioexception)
    {
     throw new DAOException(ioexception.getMessage());
    }
 }
 public DepartmentDTOInterface getByDepartmentCode(int departmentCode) throws  DAOException
 {
  if(departmentCode<=0) throw new DAOException("Invalid Code : "+departmentCode);
  try
  {
  File file = new File(FILE_NAME);
  if(file.exists()==false) throw new DAOException("Invalid Code : "+departmentCode);
  RandomAccessFile randomAccessFile;
  randomAccessFile = new RandomAccessFile(file,"rw");
  if(randomAccessFile.length()==0)
  {
    randomAccessFile.close();
    throw new DAOException("Invalid Code : "+departmentCode);
  }
  randomAccessFile.readLine();
  int recordCount = Integer.parseInt(randomAccessFile.readLine().trim());
  if(recordCount == 0)
  {
    randomAccessFile.close();
    throw new DAOException("Invalid Code : "+departmentCode);
  } 
  int fDepartmentCode;
  String fDepartmentName;
   
  while(randomAccessFile.getFilePointer()<randomAccessFile.length()) 
  {
    fDepartmentCode =  Integer.parseInt(randomAccessFile.readLine());
    fDepartmentName = randomAccessFile.readLine();
    if(fDepartmentCode==departmentCode)
    { 
      randomAccessFile.close();
      DepartmentDTOInterface departmentDTO;
      departmentDTO = new DepartmentDTO();
      departmentDTO.setDepartmentCode(fDepartmentCode);
      departmentDTO.setDepartmentName(fDepartmentName);
      return departmentDTO;
    }
  }
    randomAccessFile.close();
    throw new DAOException("Invalid Code : "+departmentCode);
 }catch(IOException ioexception)
  {
    throw new DAOException(ioexception.getMessage());
  }
}
public DepartmentDTOInterface getByDepartmentName(String departmentName) throws  DAOException
{
 if(departmentName==null||departmentName.trim().length()==0) throw new DAOException("Invalid DepartmentName : "+departmentName);
 departmentName = departmentName.trim();
 try
 {
  File file = new File(FILE_NAME);
  if(file.exists()==false) throw new DAOException("Invalid DepartmentName : "+departmentName);
  RandomAccessFile randomAccessFile;
  randomAccessFile = new RandomAccessFile(file,"rw");
  if(randomAccessFile.length()==0)
  {
    randomAccessFile.close();
    throw new DAOException("Invalid DepartmentName : "+departmentName);
  }
  randomAccessFile.readLine();
  int recordCount = Integer.parseInt(randomAccessFile.readLine().trim());
  if(recordCount == 0)
  {
    randomAccessFile.close();
    throw new DAOException("Invalid DepartmentName : "+departmentName);
  } 
  int fDepartmentCode;
  String fDepartmentName;
   
  while(randomAccessFile.getFilePointer()<randomAccessFile.length()) 
  {
    fDepartmentCode =  Integer.parseInt(randomAccessFile.readLine());
    fDepartmentName = randomAccessFile.readLine();
    if(departmentName.equalsIgnoreCase(fDepartmentName))
    {
      randomAccessFile.close();
      DepartmentDTOInterface departmentDTO;
      departmentDTO = new DepartmentDTO();
      departmentDTO.setDepartmentCode(fDepartmentCode);
      departmentDTO.setDepartmentName(fDepartmentName);
      return departmentDTO;
    }
  }
    randomAccessFile.close();
    throw new DAOException("Invalid DepartmentName : "+departmentName);
 }catch(IOException ioexception)
  {
    throw new DAOException(ioexception.getMessage());
  }
} 
 public boolean departmentCodeExists(int departmentCode) throws DAOException
{
   if(departmentCode==0) return false;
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
    int recordCount = Integer.parseInt(randomAccessFile.readLine().trim());
    if(recordCount==0)
    { 
      randomAccessFile.close();
      return false;
    }
   int fDepartmentCode;
   while(randomAccessFile.getFilePointer()<randomAccessFile.length())
   {
    fDepartmentCode = Integer.parseInt(randomAccessFile.readLine());
    if(fDepartmentCode==departmentCode)
    {
       randomAccessFile.close();
       return true;
    }
     randomAccessFile.readLine();
    }
    randomAccessFile.close();
    return false; 
   }catch(IOException ioexception) 
    {
     throw new DAOException(ioexception.getMessage());
    }
 }
public boolean departmentNameExists(String departmentName) throws DAOException
{
 if(departmentName==null||departmentName.trim().length()==0) return false;
 departmentName = departmentName.trim();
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
  int recordCount = Integer.parseInt(randomAccessFile.readLine().trim());
  if(recordCount == 0)
  {
    randomAccessFile.close();
    return false;
  } 
  String fDepartmentName;
  while(randomAccessFile.getFilePointer()<randomAccessFile.length()) 
  {
   randomAccessFile.readLine();
   fDepartmentName = randomAccessFile.readLine();
   if(fDepartmentName.equalsIgnoreCase(departmentName))
   { 
    randomAccessFile.close();
    return true;
   }
  }
    randomAccessFile.close();
    throw new DAOException("Invalid DepartmentName : "+departmentName);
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
     if(file.exists()==false)
     {
       return 0;
     }
     RandomAccessFile randomAccessFile;
     randomAccessFile = new RandomAccessFile(file,"rw");
     if(randomAccessFile.length()==0)
     {
       randomAccessFile.close();
       return 0;
     }
     randomAccessFile.readLine();
     int recordCount; 
     recordCount = Integer.parseInt(randomAccessFile.readLine().trim());
     randomAccessFile.close();
     return recordCount; 
   }catch(IOException ioexception) 
    {
      throw new DAOException(ioexception.getMessage());
    }
 }
}