package ObjectOrientedProgramming;

public class EncapsulationAndInheritance {
   public static void main(String[] args) {
       
    GrandParent g1 = new GrandParent();
    g1.setName("Aman");
    g1.setAge(20);
    g1.setGender("Male");
    System.out.println(g1.getName());
    System.out.println(g1.getAge());
    System.out.println(g1.getGender());

    Parent p1 = new Parent();
    p1.setEyeColour("Black");
    System.out.println(p1.getEyeColour());

    Child1 c1 = new Child1();
    c1.setHairColour("Brown");
    System.out.println(c1.getHairColour());

    Child2 c2 = new Child2();
    c2.setHeight( 5);
    System.out.println(c2.getHeight());

    Child3 c3 = new Child3();
    c3.setWeight(56);
    System.out.println(c3.getWeight());

   }
}
class GrandParent{
   private String name;
   private int age;
   private String gender;

   public void setName(String name) {
       this.name = name;
   }
   public String getName(){
      return name;
   }
   public void setAge(int age) {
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
class Parent extends GrandParent{
   private String eyeColour;

   public void setEyeColour(String eyeColour){
      this.eyeColour = eyeColour;
   }
   public String getEyeColour(){
      return eyeColour;
   }
}
class Child1 extends Parent{
   private String hairColour;

   public void setHairColour(String hairColour){
      this.hairColour = hairColour;
   }
   public String getHairColour(){
      return hairColour;
   }
}
class Child2 extends Parent{
   private int height;

   public void setHeight(int height) {
      this.height = height;
   }
   public int getHeight() {
      return height;
   }
}
class Child3 extends Parent{
   private int weight;

   public void setWeight(int weight) {
      this.weight = weight; 
   }
   public int getWeight() {
      return weight;
   }
}

