package com.imagine.machines.hr.bl.pojo;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.enums.*;
import java.math.*;
import java.util.*;

public class Student implements StudentInterface
{
 private String StudentId;
 private String StudentName;
 private DepartmentInterface Department;
 private Date  StudentDateOfBirth;
 private char StudentGender;
 private String StudentAddress;
 private String StudentReligion;
 private boolean StudentIsFromMp;
 private BigDecimal StudentFee;
 private String AadharCardNumber;
 private String PanNumber;
  
 public Student()
 {
  this.StudentId=null;
  this.StudentName=null;
  this.Department=null;
  this.StudentDateOfBirth=null;
  this.StudentGender=' ';
  this.StudentAddress=null;
  this.StudentReligion=null;
  this.StudentIsFromMp=false;
  this.StudentFee=null;
  this.AadharCardNumber=null;
  this.PanNumber=null;
 }
 public void setStudentId(java.lang.String StudentId)
 {
  this.StudentId=StudentId;
 }
 public java.lang.String getStudentId()
 {
  return this.StudentId;
 }
 public void setStudentName(java.lang.String StudentName)
 {
  this.StudentName=StudentName;
 }
 public java.lang.String getStudentName()
 {
  return this.StudentName;
 }
 public void setDepartment(DepartmentInterface department)
 {
  this.Department=department;
 }
 public DepartmentInterface getDepartment()
 {
  return this.Department;
 }
 public void setStudentDateOfBirth(java.util.Date StudentDateOfBirth)
 {
  this.StudentDateOfBirth=StudentDateOfBirth;
 }
 public java.util.Date getStudentDateOfBirth()
 {
  return this.StudentDateOfBirth;
 }
 public void setStudentGender(GENDER gender)
 {
   if(gender==GENDER.MALE) this.StudentGender='M';
   else this.StudentGender='F';
 }
 public char getStudentGender()
 {
  return this.StudentGender;
 }
 public void setStudentAddress(java.lang.String StudentAddress)
 {
  this.StudentAddress=StudentAddress;
 }
 public java.lang.String getStudentAddress()
 {
  return this.StudentAddress;
 }
 public void setStudentReligion(java.lang.String StudentReligion)
 {
  this.StudentReligion=StudentReligion;
 }
 public java.lang.String getStudentReligion()
 {
  return this.StudentReligion;
 }
 public void setStudentIsFromMp(boolean StudentIsFromMp)
 {
  this.StudentIsFromMp=StudentIsFromMp;
 }
 public boolean getStudentIsFromMp()
 {
  return this.StudentIsFromMp;
 } 
 public void setStudentFee(java.math.BigDecimal StudentFee)
 {
  this.StudentFee=StudentFee;
 }
 public java.math.BigDecimal getStudentFee()
 {
  return this.StudentFee;
 }
 public void setAadharCardNumber(java.lang.String AadharCardNumber)
 {
  this.AadharCardNumber=AadharCardNumber;
 }
 public java.lang.String getAadharCardNumber()
 {
  return this.AadharCardNumber;
 } 
 public void setPanNumber(java.lang.String PanNumber)
 {
  this.PanNumber=PanNumber;
 }
 public java.lang.String getPanNumber()
 {
  return this.PanNumber;
 } 
 public boolean equals(Object other)
 {
  if(!(other instanceof StudentInterface)) return false;  
  StudentInterface student = (StudentInterface) other;
  return this.StudentId.equalsIgnoreCase(student.getStudentId()); 
 }
 public int compareTo(StudentInterface other)
 {
   return this.StudentId.compareToIgnoreCase(other.getStudentId());
 }
 public int hashCode()
 {
   return this.StudentId.toUpperCase().hashCode();
 }
}