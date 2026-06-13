class Bulb
{
 public int wattage;
}
class xyz implements Cloneable
{
 public int x;
 public int y;
 public String g;
 public Bulb b;

 public Object clone()
 {
  try
  {
   xyz xx = (xyz)super.clone();
   //for Deep Cloning 
   xx.b=new Bulb(); 
   xx.b.wattage = this.b.wattage;
   return xx;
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
  x1.b = new Bulb(); 
  x1.b.wattage = 100;
  xyz x2;
  x2 = (xyz)x1.clone();
  System.out.printf("x1 %d %d %s %d\n",x1.x,x1.y,x1.g,x1.b.wattage);
  System.out.printf("x1 %d %d %s %d\n",x2.x,x2.y,x2.g,x2.b.wattage);
  x1.x = 1000;
  x1.y = 2000;
  x1.g = "INDORE";
  x1.b.wattage = 60;
  System.out.printf("x1 %d %d %s %d\n",x1.x,x1.y,x1.g,x1.b.wattage);
  System.out.printf("x1 %d %d %s %d\n",x2.x,x2.y,x2.g,x2.b.wattage);
  System.out.println(x1==x2);
 }
}