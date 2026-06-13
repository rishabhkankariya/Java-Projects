package com.imagine.machines.hr.dl.dao;
import com.imagine.machines.hr.dl.dto.*;
import com.imagine.machines.hr.dl.interfaces.dto.*;
import com.imagine.machines.hr.dl.interfaces.dao.*;
import com.imagine.machines.hr.dl.exceptions.*;
import java.util.*;
import java.sql.*;
public class DesignationDAO implements DesignationDAOInterface 
{
 public void add(DesignationDTOInterface designationDTO) throws DAOException
 {
  if(designationDTO==null)throw new DAOException("Designation is null");
  String title=designationDTO.getTitle();
  if(title==null)throw new DAOException("Title is null");
  title=title.trim();
  if(title.length()==0)throw new DAOException("Length of Designation is Zero"); 
  try
  {
   Connection connection = DAOConnection.getConnection();
   PreparedStatement preparedStatement;
   preparedStatement = connection.prepareStatement("select code from designation where title=?");   
   preparedStatement.setString(1,title);
   ResultSet resultSet;
   resultSet = preparedStatement.executeQuery();
   if(resultSet.next())
   {
     resultSet.close();
     preparedStatement.close();
     connection.close();
     throw new DAOException("Designation:"+title+" exists.");
   }
   resultSet.close();
   preparedStatement.close();   
   preparedStatement = connection.prepareStatement("insert into designation (title) values (?)",Statement.RETURN_GENERATED_KEYS);
   preparedStatement.setString(1,title);
   preparedStatement.executeUpdate();
   resultSet=preparedStatement.getGeneratedKeys();
   resultSet.next();
   int code = resultSet.getInt(1);
   resultSet.close(); 
   preparedStatement.close();
   connection.close();   
   designationDTO.setCode(code);
  }catch(SQLException sqlexception)
   {
    throw new DAOException(sqlexception.getMessage());
   }
}
public void update(DesignationDTOInterface designationDTO) throws DAOException
{
 if(designationDTO==null) throw new DAOException("Designation is null");
 int code = designationDTO.getCode();
 if(code<=0) throw new DAOException("Invalid Code : "+code);
 String title = designationDTO.getTitle();
 if(title==null) throw new DAOException("Designation is null");  
 title = title.trim();
 if(title.length()==0) throw new DAOException("Length of Designation is zero");
 try
 {
  Connection connection = DAOConnection.getConnection();
  PreparedStatement preparedStatement;
  preparedStatement = connection.prepareStatement("select code from designation where code = ?");
  preparedStatement.setInt(1,code);
  ResultSet resultSet = preparedStatement.executeQuery();
  if(resultSet.next()==false)
  {
   resultSet.close();
   preparedStatement.close();
   connection.close();
   throw new DAOException("Code : "+code+" does not exists.");
  }
   preparedStatement = connection.prepareStatement("select code from designation where title=? and code<>?");
   preparedStatement.setString(1,title);
   preparedStatement.setInt(2,code); 
   
   resultSet = preparedStatement.executeQuery();
   if(resultSet.next())
   {
    resultSet.close();
    preparedStatement.close();
    connection.close();
    throw new DAOException("Designation :"+title+" exists.");   
   }
   resultSet.close();
   preparedStatement.close();
   preparedStatement = connection.prepareStatement("update designation set title=? where code=?");
   preparedStatement.setString(1,title);
   preparedStatement.setInt(2,code); 
   preparedStatement.executeUpdate();
   preparedStatement.close();
   connection.close();
 }catch(SQLException sqlexception)
  {
   throw new DAOException(sqlexception.getMessage());  
  }
}	
public void delete(int code) throws DAOException
{
 if(code<=0) throw new DAOException("Invalid Code : "+code);
 try
 { 
  Connection connection = DAOConnection.getConnection();
  PreparedStatement preparedStatement; 
  preparedStatement = connection.prepareStatement("Select * from designation where code = ?");
  preparedStatement.setInt(1,code);
  ResultSet resultSet = preparedStatement.executeQuery();
  if(resultSet.next()==false)
  {
   resultSet.close();
   preparedStatement.close();
   connection.close();
   throw new DAOException("Code :"+code+" does not exists.");
  }
  String title = resultSet.getString("title").trim();
  resultSet.close();
  preparedStatement.close();
  preparedStatement = connection.prepareStatement("select gender from employee where designation_code=?");
  preparedStatement.setInt(1,code);
  resultSet = preparedStatement.executeQuery();
  if(resultSet.next())
  {
   resultSet.close();
   preparedStatement.close();
   connection.close();
   throw new DAOException("Cannot delete designation: "+title+" as it has been alloted to employee(s)"); 
  }
  resultSet.close();
  preparedStatement.close();

  preparedStatement = connection.prepareStatement("delete from designation where code=?");
  preparedStatement.setInt(1,code);
  preparedStatement.executeUpdate();
  preparedStatement.close();

 }catch(SQLException sqlexception)
  {
   throw new DAOException(sqlexception.getMessage());
  }
}
public Set<DesignationDTOInterface> getAll() throws DAOException
{
 Set<DesignationDTOInterface> designations;
 designations = new TreeSet<>();
 try
 {
   Connection connection = DAOConnection.getConnection();
   Statement statement = connection.createStatement();
   ResultSet resultSet = statement.executeQuery("select * from designation");
   DesignationDTOInterface designationDTO;
   while(resultSet.next())
   {
     designationDTO = new DesignationDTO();
     designationDTO.setCode(resultSet.getInt("code"));
     designationDTO.setTitle(resultSet.getString("title").trim());
     designations.add(designationDTO);  
   }
   resultSet.close();
   statement.close();
   connection.close();
   return designations;
 }catch(SQLException sqlexception) 
  {
    throw new DAOException(sqlexception.getMessage());
  }
}
public DesignationDTOInterface getByCode(int code) throws DAOException
{
  if(code<=0) throw new DAOException("Invalid Code : "+code);
  try
  {
   Connection connection = DAOConnection.getConnection();
   PreparedStatement preparedStatement; 
   preparedStatement  = connection.prepareStatement ("select * from designation where code =?");  
   
   preparedStatement.setInt(1,code);
   ResultSet resultSet = preparedStatement.executeQuery();
   
   if(resultSet.next()==false)
   {
    resultSet.close();
    preparedStatement.close();
    connection.close();
    throw new DAOException("code "+ code+" does not exists.");
   }
    DesignationDTOInterface designationDTO = new DesignationDTO();
    designationDTO.setCode(code);
    designationDTO.setTitle(resultSet.getString("title").trim());
    resultSet.close();
    preparedStatement.close();
    connection.close();
    return designationDTO;
  }catch(SQLException sqlexception)
   {
     throw new DAOException(sqlexception.getMessage());
   }
}
public DesignationDTOInterface getByTitle(String title) throws DAOException
{
  if(title==null||title.trim().length()==0) throw new DAOException("Invalid Title : "+title);
  title = title.trim();
  try
  {
   Connection connection = DAOConnection.getConnection(); 
   PreparedStatement preparedStatement;
   preparedStatement = connection.prepareStatement("select * from designation where title=?"); 
   preparedStatement.setString(1,title);
   ResultSet resultSet = preparedStatement.executeQuery();
   if(resultSet.next()==false)
   {
    resultSet.close();
    preparedStatement.close();
    connection.close();
    throw new DAOException("Designation :"+title+" does not Exists.");
   }
    DesignationDTOInterface designationDTO = new DesignationDTO();
    designationDTO = new DesignationDTO();
    designationDTO.setCode(resultSet.getInt("code"));
    designationDTO.setTitle(resultSet.getString("title").trim());
    resultSet.close();
    preparedStatement.close();
    connection.close();
    return designationDTO;
  }catch(SQLException sqlexception)
   {
     throw new DAOException(sqlexception.getMessage());      
   }
}
public boolean codeExists(int code) throws DAOException
{
  if(code<=0) return false;
  try
  {
   boolean exists;
   Connection connection = DAOConnection.getConnection();
   PreparedStatement preparedStatement;
   preparedStatement = connection.prepareStatement("select code from designation where code = ?");
   preparedStatement.setInt(1,code);
   ResultSet resultSet = preparedStatement.executeQuery();
   exists= resultSet.next();
   resultSet.close();
   preparedStatement.close();
   connection.close(); 
   return exists;   
  }catch(SQLException sqlexception)
   {
     throw new DAOException(sqlexception.getMessage());
   }
}
public boolean titleExists(String title) throws DAOException
{
  if(title==null||title.trim().length()==0) return false; 
  title = title.trim();
  try
  {
   boolean exists;
   Connection connection = DAOConnection.getConnection();
   PreparedStatement preparedStatement;
   preparedStatement = connection.prepareStatement("select title from designation where title = ?");
   preparedStatement.setString(1,title);
   ResultSet resultSet = preparedStatement.executeQuery();
   exists= resultSet.next();
   resultSet.close();
   preparedStatement.close();
   connection.close(); 
   return exists;  
  }catch(SQLException sqlexception)
   {
     throw new DAOException(sqlexception.getMessage());
   }
}
public int getCount() throws DAOException
{
  try 
  {
   Connection connection = DAOConnection.getConnection();
   Statement statement;
   statement = connection.createStatement();
   ResultSet resultSet;
   resultSet = statement.executeQuery("select count(*) as cnt from designation");
   resultSet.next();
   int count = resultSet.getInt("cnt");
   resultSet.close();
   statement.close();
   connection.close();
   return count;
  }catch(SQLException sqlexception)
   {
    throw new DAOException(sqlexception.getMessage());
   }
 }
}