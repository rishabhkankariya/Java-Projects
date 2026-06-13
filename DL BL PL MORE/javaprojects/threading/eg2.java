class aaa implements Runnable
{
 aaa()
 {
  Thread t =new Thread(this);
  t.start();
 }
 public void run()
 {
  for(int j=5001;j<=5300;j++)
  {
   System.out.print(j+" ");
  }
 }
}
class eg2psp
{
 public static void main (String gg[])
 {
  aaa a = new aaa();
  for(int i=201;i<=500;i++)
  {
   System.out.print(i+" ");
  }
 }
}