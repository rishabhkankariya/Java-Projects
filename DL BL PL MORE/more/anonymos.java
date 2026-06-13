abstract class aaa
{
 abstract public void sam();
}
class anonymospsp
{
 public static void main(String gg[])
 {
  aaa a;
  a = new aaa(){
   public void sam()
   {
    System.out.println("Great");
   }
  };
  a.sam(); 
 }
}