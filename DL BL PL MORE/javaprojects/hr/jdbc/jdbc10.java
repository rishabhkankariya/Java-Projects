import java.sql.*;
class jdbc10psp
{
 public static void main(String gg[])
 {
  int code = Integer.parse(gg[0]); 
  String title=gg[1];
  try
  {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection c;
    c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hrdb","hr","hr"); 
    PreparedStatement p;
    p = c.prepareStatement("insert into designation (title) values (?)",Statement.RETURN_GENERATED_KEYS);
    p.setString(1,title);    
    p.executeUpdate();
    
    ResultSet r = p.getGeneratedKeys();
    r.next();
    int code = r.getInt(1);
    r.close();
    p.close();
    c.close();
    System.out.println(title+" inserted with code as: "+code);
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