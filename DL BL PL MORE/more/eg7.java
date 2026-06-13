enum GENDER{MALE,FEMALE};
class Employee
{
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
   e.setGender(GENDER.FEMALE);
   System.out.println(e.getGender());
 }
}