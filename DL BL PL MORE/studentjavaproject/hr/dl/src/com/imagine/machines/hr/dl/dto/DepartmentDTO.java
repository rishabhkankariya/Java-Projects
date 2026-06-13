package com.imagine.machines.hr.dl.dto;
import com.imagine.machines.hr.dl.interfaces.dto.*;
public class DepartmentDTO implements DepartmentDTOInterface
{
 private int DepartmentCode;
 private String DepartmentName;
 
 public DepartmentDTO()
 {
  this.DepartmentCode=0;
  this.DepartmentName=null;
 }
 public void setDepartmentCode(int DepartmentCode)
 {
  this.DepartmentCode=DepartmentCode;
 }
 public int getDepartmentCode()
 {
  return this.DepartmentCode;
 }
 public void setDepartmentName(String DepartmentName)
 {
  this.DepartmentName=DepartmentName;
 }
 public String getDepartmentName()
 {
  return this.DepartmentName;
 }
 public boolean equals(Object other)
 {
   if(!(other instanceof DepartmentDTOInterface)) return false;
   DepartmentDTOInterface departmentDTO;
   departmentDTO = (DepartmentDTO) other;
   return this.DepartmentCode == departmentDTO.getDepartmentCode();
 } 
 public int compareTo(DepartmentDTOInterface departmentDTO)
 {
  return this.DepartmentCode - departmentDTO.getDepartmentCode();
 }
 public int hashCode()
 {
  return DepartmentCode;
 }
}