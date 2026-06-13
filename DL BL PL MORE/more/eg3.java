import java.util.*;
import java.text.*;
class psp
{
 public static void main(String gg[])
 { 
   Date d = new Date();
   SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
   String dateString = sdf.format(d);
   System.out.println(dateString); 
   dateString = "05/12/1990";
   try
   {
      d = sdf.parse(dateString);
   }catch(ParseException pe)
    {
      System.out.println(pe.getMessage());
    } 
 }
}