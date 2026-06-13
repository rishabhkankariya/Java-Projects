//Error 
class aaa extends Thread
{
 aaa()
 {
  start();
 }
 public void run()
 {
  for(int j=5001;j<=5300;j++)
  {
   System.out.print(j+" ");
   Thread.sleep(250);
  }
 }
}
class eg4psp
{
 public static void main (String gg[])
 {
  aaa a = new aaa();
  for(int i=201;i<=500;i++)
  {
   System.out.print(i+" ");
   Thread.sleep(250);
  }
 }
}