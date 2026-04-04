package ObjectOrientedProgramming;

public class Encapsulation {
    public static void main(String[] args) {
      Student s1 = new Student();
      //s1.name = "Aman"; // Not Possible
      s1.setName("Aman");
      System.out.println(s1.getName());
    }
}
class Student{
  private String name;
  private int age;
  private String gender;
  
  public void setName(String name){
    this.name = name;
  }
  public String getName(){
    return name;
  }
  
  public void setAge(int age){
    this.age = age;
  }
  public int getAge(){
    return age;
  }
  
  public void setGender(String gender){
    this.gender = gender;
  }
  public String getGender(){
    return gender;
  }
}


