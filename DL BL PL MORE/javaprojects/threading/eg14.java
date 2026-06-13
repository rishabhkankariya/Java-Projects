// Using Lambda Expression Method 1
class eg14psp
{
 public static void main(String gg[])
 {
   Runnable r;
   r = ()->{ 
    for(int i=501;i<=550;i++)
    {
     System.out.print(i+" ");
     try
     {
      Thread.sleep(50);
     }catch(InterruptedException ie)
      {
       System.out.println(ie);
      }
    }
   };
  Thread t =new Thread(r);
  t.start();
  for(int x=201;x<=250;x++)
  {
    System.out.print(x+" ");
    try
    {
      Thread.sleep(50);
    }catch(InterruptedException ie)
     {
       System.out.println(ie);
     }
   }
 }
}