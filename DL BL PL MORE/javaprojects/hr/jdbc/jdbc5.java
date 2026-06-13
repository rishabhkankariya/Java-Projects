import java.sql.*;
class jdbc5psp
{
 public static void main(String gg[])
 {
   String title = gg[0];
   try
   {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection c;
    c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hrdb","hr","hr");
    String sql;
    sql = "insert into designation (title) values('"+title+"')";
    Statement s = c.createStatement();
    s.executeUpdate(sql);
    s.close();
    c.close();
    System.out.println("Designation inserted");
   }catch(SQLException sql)
    {
     System.out.println(sql);
    }
    catch(ClassNotFoundException cnfe)
    {
     System.out.println(cnfe);
    }
 }
}