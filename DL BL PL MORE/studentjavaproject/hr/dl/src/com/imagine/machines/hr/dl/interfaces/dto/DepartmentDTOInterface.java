package com.imagine.machines.hr.dl.interfaces.dto;
public interface DepartmentDTOInterface extends Comparable<DepartmentDTOInterface>,java.io.Serializable
{
 public void setDepartmentCode(int code);
 public int getDepartmentCode();
 public void setDepartmentName(String DepartmentName); 
 public String getDepartmentName();
}