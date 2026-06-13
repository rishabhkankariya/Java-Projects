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
import java.util.*;
public class DepartmentManager implements DepartmentManagerInterface
{
 private Map<Integer,DepartmentInterface> codeWiseDepartmentsMap;
 private Map<String,DepartmentInterface> titleWiseDepartmentsMap; 
 private Set<DepartmentInterface> departmentSet;
 private DepartmentManager() throws BLException
 {
  populateDataStructures();
 }
 private void populateDataStructures() throws BLException
 {  
   this.codeWiseDepartmentsMap = new HashMap<>();
   this.titleWiseDepartmentsMap = new HashMap<>();
   this.departmentSet = new TreeSet<>();
   try
   {
    Set<DepartmentDTOInterface> dlDepartments;
    dlDepartments = new DepartmentDAO().getAll();
    DepartmentInterface department;
   for(DepartmentDTOInterface dlDepartment:dlDepartments)
   {
    department = new Department();
    department.setCode(dlDepartment.getDepartmentCode());
    department.setTitle(dlDepartment.getDepartmentName()); 
    this.codeWiseDepartmentsMap.put(department.getCode(),department);
    this.titleWiseDepartmentsMap.put(department.getTitle().toUpperCase(),department);
    this.departmentSet.add(department);
  }
 }catch(DAOException daoException)
  { 
    BLException blException = new BLException();
    blException.setGenericException(daoException.getMessage()); 
    throw blException; 
  }
}
private static DepartmentManager departmentManager = null;
public static DepartmentManager getDepartmentManager() throws BLException
{
   if(departmentManager==null) departmentManager=new DepartmentManager();
   return departmentManager; 
}
public void addDepartment(DepartmentInterface department) throws BLException
{
  BLException blException;
  blException = new BLException();
  
  if(department==null)
  {
   blException.setGenericException("Department required");
   throw blException;
  }
  int code = department.getCode();
  String title = department.getTitle();
  if(code!=0)
  {
    blException.addException("Code","Department Code Should be Zero");
  }
  if(title==null)
  {
   blException.addException("title","Department Name required");
   title="";
  }  
  else
  {
   title = title.trim();
   if(title.length()==0)
   {
    blException.addException("title","Department Title length is Zero");
   }
  }
  if(title.length()>0)
  {
   if(this.titleWiseDepartmentsMap.containsKey(title.toUpperCase()))
   {
    blException.addException("title","Department: "+title+" exists.");
   }
  }
  if(blException.hasException())
  {
    throw blException;
  }
  try
  {
    DepartmentDTOInterface departmentDTO;
    departmentDTO = new DepartmentDTO();
    departmentDTO.setDepartmentName(title);
    DepartmentDAOInterface departmentDAO;
    departmentDAO = new DepartmentDAO();
    departmentDAO.add(departmentDTO);
    code = departmentDTO.getDepartmentCode();
    department.setCode(code);
    Department dsDepartment;
    dsDepartment = new Department();
    dsDepartment.setCode(code);
    dsDepartment.setTitle(title);
    codeWiseDepartmentsMap.put(code,dsDepartment);
    titleWiseDepartmentsMap.put(title.toUpperCase(),dsDepartment);
    departmentSet.add(dsDepartment);
  }catch(DAOException daoException)
   {
    blException.setGenericException(daoException.getMessage());
   } 
}
public void updateDepartment(DepartmentInterface department) throws BLException
{
  BLException blException;
  blException = new BLException();
  
  if(department==null)
  {
   blException.setGenericException("Department required");
   throw blException;
  }
  int code = department.getCode();
  String title = department.getTitle();
  if(code<=0)
  {
    blException.addException("Code","Invalid Department Code"+code);
  }
  if(code>=0) 
  {
   if(this.codeWiseDepartmentsMap.containsKey(code)==false)
   {
    blException.addException("code","Invalid Department Code: "+code);
    throw blException;
   }
  }
  if(title==null)
  {
   blException.addException("title","Department Name required");
   title="";
  }  
  else
  {
   title = title.trim();
   if(title.length()==0)
   {
    blException.addException("title","Department Title length is Zero");
   }
  }
  if(title.length()>0)
  {
   DepartmentInterface d;
   d = titleWiseDepartmentsMap.get(title.toUpperCase());
   if(d!=null && d.getCode()!=code)
   {
    blException.addException("title","Department: "+title+" exists.");
   }
  }
  if(blException.hasException())
  {
    throw blException;
  }
  try
  {
   DepartmentInterface dsDepartment = codeWiseDepartmentsMap.get(code);  
   DepartmentDTOInterface dlDepartment = new DepartmentDTO();
   dlDepartment.setDepartmentCode(code); 
   dlDepartment.setDepartmentName(title);
   new DepartmentDAO().update(dlDepartment);    
   //remove the old one from all ds
   codeWiseDepartmentsMap.remove(code);
   titleWiseDepartmentsMap.remove(dsDepartment.getTitle().toUpperCase());
   departmentSet.remove(dsDepartment);
   //update the Ds Object
   dsDepartment.setTitle(title);
   //update the Ds 
   codeWiseDepartmentsMap.put(code,department);
   titleWiseDepartmentsMap.put(title.toUpperCase(),dsDepartment);
   departmentSet.add(dsDepartment);
  }catch(DAOException daoException)
   {
    blException.setGenericException(daoException.getMessage());
   } 
}
public void removeDepartment(int code) throws BLException
{
  BLException blException;
  blException = new BLException();
  if(code<=0)
  {
    blException.addException("Code","Invalid Department Code"+code);
    throw blException;
  }
  if(code>=0) 
  {
   if(this.codeWiseDepartmentsMap.containsKey(code)==false)
   {
    blException.addException("code","Invalid Department Code: "+code);
    throw blException;
   }
  }
  try
  {
    DepartmentInterface dsDepartment = codeWiseDepartmentsMap.get(code);
    new DepartmentDAO().delete(code);    
    //remove the old one from all ds
    codeWiseDepartmentsMap.remove(code);
    titleWiseDepartmentsMap.remove(dsDepartment.getTitle().toUpperCase());
    departmentSet.remove(dsDepartment);
  }catch(DAOException daoException)
   {
    blException.setGenericException(daoException.getMessage());
   }
}
public DepartmentInterface getByDepartmentCode(int code) throws BLException 
{
 DepartmentInterface department;
 department = codeWiseDepartmentsMap.get(code);
 if(department==null)
 {
  BLException blException;
  blException = new BLException();
  blException.addException("code","Invalid Department code : "+code);
  throw blException;
 }
 DepartmentInterface d = new Department();
 d.setCode(department.getCode());
 d.setTitle(department.getTitle());
 return d;
}
DepartmentInterface getDSDepartmentByCode(int code)
{
 DepartmentInterface department;
 department = codeWiseDepartmentsMap.get(code);
 return department;
}
public DepartmentInterface getByDepartmentTitle(String title) throws BLException 
{ 
 DepartmentInterface department;
 department = titleWiseDepartmentsMap.get(title.toUpperCase());
 if(department==null)
 {
  BLException blException;
  blException = new BLException();
  blException.addException("title","Invalid Department Name: "+title);
  throw blException;
 }
 DepartmentInterface d = new Department();
 d.setCode(department.getCode());
 d.setTitle(department.getTitle());
 return department;
}
public int getDepartmentCount()
{
 return departmentSet.size();
}
public boolean departmentCodeExists(int code)
{
 return codeWiseDepartmentsMap.containsKey(code);
}
public boolean departmentTitleExists(String title)
{
 return titleWiseDepartmentsMap.containsKey(title.toUpperCase());
}
public Set<DepartmentInterface> getDepartments()
{
 Set <DepartmentInterface> departments;
 departments = new TreeSet<>();
 departmentSet.forEach((department)->{
 DepartmentInterface d =new Department();
 d.setCode(department.getCode());
 d.setTitle(department.getTitle());
 departments.add(d);
 });
 return departments;
}
}