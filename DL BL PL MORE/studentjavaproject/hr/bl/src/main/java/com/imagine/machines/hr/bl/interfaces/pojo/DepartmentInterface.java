package com.imagine.machines.hr.bl.interfaces.pojo;
public interface DepartmentInterface extends java.io.Serializable,Comparable<DepartmentInterface>
{
 public int getCode(); 
 public void setCode(int code);
 public void setTitle(String title);
 public String getTitle();
}