// wrong code
class aaa
{
 aaa()
 {
  Thread t =new Thread(this);
 }
}
class eg1psp
{
 public static void main (String gg[])
 {
  aaa a = new aaa();
  for(int i=201;i<=500;i++)
  {
   System.out.println(i+" ");
  }
 }
}