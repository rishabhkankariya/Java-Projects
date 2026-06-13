class xyz implements Cloneable
{
 public int x;
 public int y;
 public String g;
 public Object clone()
 {
  try
  {
   return super.clone();
  }catch(CloneNotSupportedException csne)
   {
     return null;
   }
 }
}
class psp
{
 public static void main(String gg[])
 {
  xyz x1 =new xyz();
  x1.x = 100;
  x1.y = 200;
  x1.g = "UJJAIN";
  xyz x2;
  x2 = (xyz)x1.clone();
  System.out.printf("x1 %d %d %s\n",x1.x,x1.y,x1.g);
  System.out.printf("x1 %d %d %s\n",x2.x,x2.y,x2.g);
  x1.x = 1000;
  x1.y = 2000;
  x1.g = "INDORE";
  System.out.printf("x1 %d %d %s\n",x1.x,x1.y,x1.g);
  System.out.printf("x1 %d %d %s\n",x2.x,x2.y,x2.g);
  System.out.println(x1==x2);
 }
}