package com.imagine.machines.hr.bl.interfaces.managers;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import java.util.*;
public interface StudentManagerInterface 
{
 public void addStudent(StudentInterface student) throws BLException;
 public void updateStudent(StudentInterface student) throws BLException;
 public void removeStudent(String studentId) throws BLException;
 public StudentInterface getStudentByStudentId(String studentId) throws BLException;
 public StudentInterface getStudentByPANNumber(String panNumber) throws BLException;
 public StudentInterface getStudentByAadharCardNumber(String aadharCardNumber) throws BLException;
 public int getStudentCount();
 public boolean studentIdExists(String studentId); 
 public boolean studentPANNumberExists(String panNumber);
 public boolean studentAadharCardNumberExists(String aadharCardNumber);
 public Set<StudentInterface> getStudents();
 public Set<StudentInterface> getStudentByDepartmentCode(int departmentCode) throws BLException;
 public int getStudentCountByDepartmentCode(int departmentCode) throws BLException;
 public boolean departmentAlloted(int departmentCode) throws BLException;
}