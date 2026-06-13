package com.imagine.machines.hr.dl.interfaces.dao;
import java.util.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.exceptions.*;

public interface StudentDAOInterface 
{
 public void add(StudentDTOInterface studentDTO) throws DAOException;
 public void update(StudentDTOInterface studentDTO) throws DAOException;
 public void delete(String studentId) throws DAOException;
 public Set<StudentDTOInterface> getAll() throws DAOException;
 public Set<StudentDTOInterface> getByDepartmentCode(int departmentCode) throws DAOException;
 public boolean isDepartmentAlloted(int departmentCode) throws DAOException;
 public StudentDTOInterface getByStudentId(String studentId) throws DAOException;
 public StudentDTOInterface getByPanNumber(String panNumber) throws DAOException;
 public StudentDTOInterface getByAadharCardNumber(String aadharCardNumber) throws DAOException;
 public boolean studentIdExists(String studentId) throws DAOException;
 public boolean panNumberExists(String panNumber) throws DAOException;
 public boolean aadharCardNumberExists(String aadharCardNumber) throws DAOException;
 public int getStudentCount() throws DAOException;
 public int getCountByDepartment(int departmentCode) throws DAOException; 
}