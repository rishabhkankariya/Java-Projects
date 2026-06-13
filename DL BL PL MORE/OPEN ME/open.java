class Open
{
  public String Lecture_No; 
  public void open()
  {
    this.Lecture_No=null;
  } 
}
class psp 
{
  public static void main(String gg[])
  {
    Open open = new Open();
    open.Lecture_No="42,43,44,45,46,47,48,49,50,51,52,53,54,55,56,57,58,59,60,61,62,63,64,65,66,67,68,69,70,71,72,73,74,75,76,77,78,79,80,81,82,83,84,85";
    System.out.println("Lecture No(Codes Present In This Folder): "+open.Lecture_No);
  }
}