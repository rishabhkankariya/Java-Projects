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
public class DesignationManager implements DesignationManagerInterface
{
 private Map<Integer,DesignationInterface> codeWiseDesignationsMap;
 private Map<String,DesignationInterface> titleWiseDesignationsMap;
 private Set<DesignationInterface> designationSet;
 private DesignationManager() throws BLException
 {
  populateDataStructures();
 }
 private void populateDataStructures() throws BLException
 {
  this.codeWiseDesignationsMap = new HashMap<>();
  this.titleWiseDesignationsMap = new HashMap<>();
  this.designationSet = new TreeSet<>();
  try
  {
   Set<DesignationDTOInterface> dlDesignations;
   dlDesignations = new DesignationDAO().getAll();
   DesignationInterface designation;
   for(DesignationDTOInterface dlDesignation : dlDesignations)  
   {
    designation = new Designation();
    designation.setCode(dlDesignation.getCode());
    designation.setTitle(dlDesignation.getTitle());
    this.codeWiseDesignationsMap.put(designation.getCode(),designation);
    this.titleWiseDesignationsMap.put(designation.getTitle().toUpperCase(),designation);
    this.designationSet.add(designation);
   }
  }catch(DAOException daoException)
   {
    BLException blException = new BLException();  
    blException.setGenericException(daoException.getMessage());
    throw blException;
   }
}
private static DesignationManager designationManager = null; 
public static DesignationManager getDesignationManager() throws BLException
{
  if(designationManager==null) designationManager = new DesignationManager();
  return designationManager;  
}
public void addDesignation(DesignationInterface designation) throws BLException
{
  BLException blException;
  blException = new BLException();
  
  if(designation==null)
  {
   blException.setGenericException("Designation required");
   throw blException;
  }
  int code = designation.getCode();
  String title = designation.getTitle();
  if(code!=0)
  {
    blException.addException("Code","Code Should be Zero");
  }
  if(title==null)
  {
   blException.addException("title","Title required");
   title="";
  }  
  else
  {
   title = title.trim();
   if(title.length()==0)
   {
    blException.addException("title","Title length is Zero");
   }
  }
  if(title.length()>0)
  {
   if(this.titleWiseDesignationsMap.containsKey(title.toUpperCase()))
   {
    blException.addException("title","Designation: "+title+" exists.");
   }
  }
  if(blException.hasException())
  {
    throw blException;
  }
  try
  {
    DesignationDTOInterface designationDTO;
    designationDTO = new DesignationDTO();
    designationDTO.setTitle(title);
    DesignationDAOInterface designationDAO;
    designationDAO = new DesignationDAO();
    designationDAO.add(designationDTO);
    code = designationDTO.getCode();
    designation.setCode(code);
    Designation dsDesignation;
    dsDesignation = new Designation();
    dsDesignation.setCode(code);
    dsDesignation.setTitle(title);
    codeWiseDesignationsMap.put(code,dsDesignation);
    titleWiseDesignationsMap.put(title.toUpperCase(),dsDesignation);
    designationSet.add(dsDesignation);
  }catch(DAOException daoException)
   {
    blException.setGenericException(daoException.getMessage());
   }
}
public void updateDesignation(DesignationInterface designation) throws BLException
{
  BLException blException;
  blException = new BLException();
  
  if(designation==null)
  {
   blException.setGenericException("Designation required");
   throw blException;
  }
  int code = designation.getCode();
  String title = designation.getTitle();
  if(code<=0)
  {
    blException.addException("Code","Invalid Code: "+code);
  }
  if(code>0)
  {
   if(this.codeWiseDesignationsMap.containsKey(code)==false)
   {
    blException.addException("code","Invalid Code: "+code);
    throw blException;
   } 
  }
  if(title==null)
  {
   blException.addException("title","Title required");
   title="";
  }  
  else
  {
   title = title.trim();
   if(title.length()==0)
   {
    blException.addException("title","Title length is Zero");
   }
  }
  if(title.length()>0)
  {
   DesignationInterface d; 
   d = titleWiseDesignationsMap.get(title.toUpperCase());
   if(d!=null && d.getCode()!=code)
   {
    blException.addException("title","Designation: "+title+" exists.");
   }
  }
  if(blException.hasException())
  {
    throw blException;
  }
  try
  {
    DesignationInterface dsDesignation = codeWiseDesignationsMap.get(code);
    DesignationDTOInterface dlDesignation = new DesignationDTO();
    dlDesignation.setCode(code); 
    dlDesignation.setTitle(title);
    new DesignationDAO().update(dlDesignation);    
    //remove the old one from all ds
    codeWiseDesignationsMap.remove(code);
    titleWiseDesignationsMap.remove(dsDesignation.getTitle().toUpperCase());
    designationSet.remove(dsDesignation);
    //update the Ds Object
    dsDesignation.setTitle(title);
    //update the Ds 
    codeWiseDesignationsMap.put(code,designation);
    titleWiseDesignationsMap.put(title.toUpperCase(),dsDesignation);
    designationSet.add(dsDesignation); 
  }catch(DAOException daoException)
   {
    blException.setGenericException(daoException.getMessage());
    throw blException;
   }
}
public void removeDesignation(int code) throws BLException
{
  BLException blException;
  blException = new BLException(); 
  if(code<=0)
  {
    blException.addException("Code","Invalid Code: "+code);
    throw blException;
  }
  if(code>=0)
  {
   if(this.codeWiseDesignationsMap.containsKey(Integer.valueOf(code))==false)
   {
    blException.addException("code","Invalid Code: "+code);
    throw blException;
   } 
  }
  try
  {
    DesignationInterface dsDesignation = codeWiseDesignationsMap.get(code);
    new DesignationDAO().delete(code);    
    //remove the old one from all ds
    codeWiseDesignationsMap.remove(code);
    titleWiseDesignationsMap.remove(dsDesignation.getTitle().toUpperCase());
    designationSet.remove(dsDesignation);
  }catch(DAOException daoException)
   {
    blException.setGenericException(daoException.getMessage());
    throw blException;
   }
}
public DesignationInterface getDesignationByCode(int code) throws BLException
{
 DesignationInterface designation;
 designation = codeWiseDesignationsMap.get(code);
 if(designation==null)
 {
  BLException blException;
  blException = new BLException();
  blException.addException("code","Invalid code : "+code);
  throw blException;
 }
 DesignationInterface d =new Designation();
 d.setCode(designation.getCode());
 d.setTitle(designation.getTitle());
 return d;
}
DesignationInterface getDSDesignationByCode(int code)
{
 DesignationInterface designation;
 designation = codeWiseDesignationsMap.get(code);
 return designation;
}
public DesignationInterface getDesignationByTitle(String title) throws BLException
{
 DesignationInterface designation;
 designation = titleWiseDesignationsMap.get(title);
 if(designation==null)
 {
  BLException blException;
  blException = new BLException();
  blException.addException("title","Invalid title : "+title);
  throw blException;
 }
 DesignationInterface d =new Designation();
 d.setCode(designation.getCode());
 d.setTitle(designation.getTitle());
 return d;
}
public int getDesignationCount()
{
 return designationSet.size();
}
public boolean designationCodeExists(int code)
{
 return codeWiseDesignationsMap.containsKey(code);
}
public boolean designationTitleExists(String title)
{
 return titleWiseDesignationsMap.containsKey(title.toUpperCase());
}
public Set<DesignationInterface> getDesignations()
{ 
 Set <DesignationInterface> designations;
 designations = new TreeSet<>();
 designationSet.forEach((designation)->{
 DesignationInterface d =new Designation();
 d.setCode(designation.getCode());
 d.setTitle(designation.getTitle());
 designations.add(d);
 });
 return designations;
}
}   