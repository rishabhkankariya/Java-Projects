package com.imagine.machines.hr.dl.interfaces.dao;
import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import java.util.*;
public interface EmployeeDAOInterface 
{
 public void add(EmployeeDTOInterface employeeDTO) throws DAOException; //done done
 
 public void update(EmployeeDTOInterface employeeDTO) throws DAOException; //done done
  
 public void delete(String employeeId) throws DAOException; //done done
 
 public Set<EmployeeDTOInterface> getAll() throws DAOException; //done done

 public Set<EmployeeDTOInterface> getByDesignationCode(int designationCode) throws DAOException; //done done

 public boolean isDesignationAlloted(int designationCode) throws DAOException; //done done
  
 public EmployeeDTOInterface getByEmployeeId(String employeeId) throws DAOException; 
 
 public EmployeeDTOInterface getByPanNumber(String panNumber) throws DAOException; //done done

 public EmployeeDTOInterface getByAadharCardNumber(String aadharCardNumber) throws DAOException; //done done
 
 public boolean EmployeeIdExists(String employeeId) throws DAOException; //done done

 public boolean panNumberExists(String panNumber) throws DAOException; //done done
  
 public boolean aadharCardNumberExists(String aadharCardNumber) throws DAOException; //done done
 
 public int getCount() throws DAOException; //done done
 
 public int getCountByDesignation(int designationCode) throws DAOException; //done done
}