package com.imagine.machines.hr.dl.interfaces.dto;
import  com.imagine.machines.enums.*;
import java.math.*;
import java.util.*;

public interface StudentDTOInterface extends Comparable<StudentDTOInterface>,java.io.Serializable
{
  public void setStudentId(String studentId);
  public String getStudentId();
  public void setStudentName(String name);
  public String getStudentName();
  public void setDepartmentCode(int departmentCode);
  public int getDepartmentCode();
  public void setStudentDateOfBirth(Date dateOfBirth);
  public Date getStudentDateOfBirth(); 
  public void setStudentGender(GENDER gender);
  public char getStudentGender();
  public void setStudentAddress(String address);
  public String getStudentAddress();
  public void setStudentReligion(String Religion);
  public String getStudentReligion(); 
  public void setStudentIsFromMp(boolean isIndian);
  public boolean getStudentIsFromMp();
  public void setStudentFee(BigDecimal studentFee);
  public BigDecimal getStudentFee();
  public void setAadharCardNumber(String aadharCardNumber);
  public String getAadharCardNumber();
  public void setPanNumber(String panNumber); 
  public String getPanNumber();
}