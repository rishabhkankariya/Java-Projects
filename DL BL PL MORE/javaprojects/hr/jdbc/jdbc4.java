import java.sql.*;
class jdbc4psp
{
 public static void main(String gg[])
 {
   try
   {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection c;
    c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hrdb","hr","hr");
    Statement s;
    s = c.createStatement();
    ResultSet r;
    r = s.executeQuery("select * from designation");
    int code;
    String title;
    while(r.next())
    {
     code = r.getInt("code");
     title = r.getString("title").trim();
     System.out.printf("Code %d , Title %s\n",code,title);
    }
    r.close();
    s.close();
    c.close();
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