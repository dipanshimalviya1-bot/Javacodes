package ObjectOrientedProgramming;

public class HierarchicalInheritance {
    public static void main(String[] args) {
      Parent p1 = new Parent();
      p1.name = "Aman";
      p1.age = 40;
      p1.gender = "Male";
      
      Child1 c1 = new Child1();
      Child2 c2 = new Child2();
      Child3 c3 = new Child3();
      
      c1.name = "Abhi";
      c1.age = 25;
      c1.gender = "Male";
      c1.eyeColour = "Black";
      
      System.out.println(p1.age);
      System.out.println(c1.eyeColour);
      
      c2.name = "Abhishek";
      c2.age = 23;
      c2.gender = "Male";
      c2.hairColour = "Brown";
      
      System.out.println(p1.name);
      System.out.println(c2.hairColour);
      
      c3.name = "Abhinav";
      c3.age = 20;
      c3.gender = "Male";
      c3.height = 5;
      
      System.out.println(p1.gender);
      System.out.println(c3.height);
    }
}
class Parent{
  String name;
  int age;
  String gender;
}
class Child1 extends Parent{
  String eyeColour;
}
class Child2 extends Parent{
  String hairColour;
}
class Child3 extends Parent{
  int height;
}

