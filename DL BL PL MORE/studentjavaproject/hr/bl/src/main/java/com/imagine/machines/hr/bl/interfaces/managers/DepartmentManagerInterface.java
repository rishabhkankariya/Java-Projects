package com.imagine.machines.hr.bl.interfaces.managers;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import java.util.*;
public interface DepartmentManagerInterface 
{
 public void addDepartment(DepartmentInterface department) throws BLException;
 public void updateDepartment(DepartmentInterface department) throws BLException;
 public void removeDepartment(int code) throws BLException;
 public DepartmentInterface getByDepartmentCode(int code) throws BLException;
 public DepartmentInterface getByDepartmentTitle(String title) throws BLException;
 public int getDepartmentCount();
 public boolean departmentCodeExists(int code);
 public boolean departmentTitleExists(String title);
 public Set<DepartmentInterface> getDepartments();
}


