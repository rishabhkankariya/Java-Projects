package com.imagine.machines.hr.dl.interfaces.dao;
import java.util.*;
import com.imagine.machines.hr.dl.exceptions.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;

public interface DepartmentDAOInterface
{
 public void add(DepartmentDTOInterface departmentDTO) throws DAOException;
 
 public void update(DepartmentDTOInterface departmentDTO) throws DAOException;
 
 public void delete(int DepartmentCode) throws DAOException;
 
 public Set<DepartmentDTOInterface> getAll() throws DAOException;
 
 public DepartmentDTOInterface getByDepartmentCode(int departmentCode) throws  DAOException;
 
 public DepartmentDTOInterface getByDepartmentName(String departmentName) throws  DAOException;
  
 public boolean departmentCodeExists(int departmentCode) throws DAOException;
 
 public boolean departmentNameExists(String departmentName) throws DAOException;
 
 public int getCount() throws DAOException;
}