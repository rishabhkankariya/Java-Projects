package com.imagine.machines.hr.dl.dto;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.enums.*;
import java.math.*;
import java.util.*;

public class StudentDTO implements StudentDTOInterface
{
 private String StudentId;
 private String StudentName;
 private int DepartmentCode;
 private Date  StudentDateOfBirth;
 private char StudentGender;
 private String StudentAddress;
 private String StudentReligion;
 private boolean StudentIsFromMp;
 private BigDecimal StudentFee;
 private String AadharCardNumber;
 private String PanNumber;
  
 public StudentDTO()
 {
  this.StudentId=null;
  this.StudentName=null;
  this.DepartmentCode=0;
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
 public void setDepartmentCode(int departmentCode)
 {
  this.DepartmentCode=departmentCode;
 }
 public int getDepartmentCode()
 {
  return this.DepartmentCode;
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
  if(!(other instanceof StudentDTOInterface)) return false;  
  StudentDTOInterface studentDTO = (StudentDTOInterface) other;
  return this.StudentId.equalsIgnoreCase(studentDTO.getStudentId()); 
 }
 public int compareTo(StudentDTOInterface other)
 {
   return this.StudentId.compareToIgnoreCase(other.getStudentId());
 }
 public int hashCode()
 {
   return this.StudentId.toUpperCase().hashCode();
 }
}