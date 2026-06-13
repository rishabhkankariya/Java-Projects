import java.sql.*;
class jdbc6psp
{
 public static void main(String gg[])
 {
   int code = Integer.parseInt(gg[0]);
   String title = gg[1];
   try
   {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection c;
    c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hrdb","hr","hr");
    String sql;
    sql = "update designation set title='"+title+"' where code="+code;
    Statement s = c.createStatement();
    s.executeUpdate(sql);
    s.close();
    c.close();
    System.out.println("Designation updated");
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