class Employee
{
 public enum GENDER{MALE,FEMALE};
 private char gender;
 public void setGender(GENDER gender)
 {
   if(gender==GENDER.MALE) this.gender ='M';
   else this.gender ='F';
 }
 public char getGender()
 {
  return this.gender;
 }
}
class psp
{
 public static void main(String gg[])
 {
   Employee e =new Employee();
   e.setGender(Employee.GENDER.FEMALE);
   System.out.println(e.getGender());
 }
}