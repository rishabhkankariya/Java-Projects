/*String to BigDecimal or BigDecimal to String*/
import java.math.*;
class psp
{
 public static void main(String gg[])
 {
  BigDecimal b = new BigDecimal("100.20");
  String value = b.toPlainString();
  //don't use toString();  
  System.out.println(value);
  BigDecimal c = new BigDecimal(value);
  System.out.println(c);
 }
}