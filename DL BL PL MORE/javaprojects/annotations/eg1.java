import java.lang.annotation.*;
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface ThinkingMachines
{
}
@ThinkingMachines
class abcd
{


}
class pqrst
{

}
class psp
{
 public static void main(String gg[])
 {
   Class a=abcd.class; // Class a=Class.forName("abcd");
   Class b=pqrst.class;// Class a=Class.forName("pqrst");
   Annotation aa=a.getAnnotation(ThinkingMachines.class);
   System.out.println(aa);
   Annotation pp=b.getAnnotation(ThinkingMachines.class);
   System.out.println(pp);
 }
}