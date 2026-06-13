import java.sql.*;
class jdbc1psp
{
 public static void main(String gg[])
 {
  try
  {
    //loading the JDBC Mysql Version Specific Driver
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection c; 
   //Establish connection using connection on string (first argument)
    c=DriverManager.getConnection("jdbc:mysql://localhost:3306/hrdb","hr","hr");
    Statement s;
    s = c.createStatement();
    s.executeUpdate("insert into designation (title) values ('Drawing Teacher')");
    s.close();
    c.close();
    System.out.println("Done");
  }catch(Exception exception)
   {
    System.out.println(exception);
   }
 }
}