package com.imagine.machines.hr.bl.pojo;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
public class Department implements DepartmentInterface
{
 private int code;
 private String title; 
 public Department()
 {
  this.code=0;
  this.title=null;
 }
 public int getCode()
 {
  return this.code;
 }
 public void setCode(int Code)
 {
  this.code = Code;
 }
 public String getTitle()
 {
  return this.title;
 }
 public void setTitle(String Title)
 {
  this.title = Title;
 }
 public int compareTo(DepartmentInterface department) 
 {
  return this.code - department.getCode(); 
 }
 public boolean equals(Object object)
 {
  if(!(object instanceof DepartmentInterface)) return false;
  DepartmentInterface department = (DepartmentInterface) object;
  return this.code == department.getCode();
 }
 public int hashCode()
 {
  return code;
 }
}