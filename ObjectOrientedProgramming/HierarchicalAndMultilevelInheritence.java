package ObjectOrientedProgramming;

public class HierarchicalAndMultilevelInheritence {
    public static void main(String[] args) {
        
      Parent p1 = new Parent();
      p1.name = "Aman";
      p1.age = 40;
      p1.gender = "Male";
      p1.setEyeColour("Black");

      Child c1 = new Child();
      c1.name = "Abhi";
      c1.age = 25;
      c1.gender = "Male";
      c1.setEyeColour("Brown");
      c1.setHeight(5);

      System.out.println(p1.getEyeColour());
      System.out.println(p1.name);
      System.out.println(p1.age);
      System.out.println(p1.gender);

      System.out.println(c1.getHeight());
      System.out.println(c1.getEyeColour());
      System.out.println(c1.name);
      System.out.println(c1.age);
      System.out.println(c1.gender);
    }
}
class GrandParent{
  String name;
  int age;
  String gender;
}
class Parent extends GrandParent{
  private String eyeColour;

  public void setEyeColour(String eyeColour){
      this.eyeColour = eyeColour;
  }
  public String getEyeColour(){
      return eyeColour;
  }
}
class Child extends Parent{
  private int height;

  public void setHeight(int height){
      this.height = height;
  }
  public int getHeight(){
      return height;
  }
}