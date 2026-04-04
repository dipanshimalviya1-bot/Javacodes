package ObjectOrientedProgramming;

public class MultilevelInheritance {

    public static void main(String[] args) {

        GrandParent g1 = new GrandParent();
        g1.name = "Aman";
        g1.age = 45;
        g1.gender = "Male";

        System.out.println(g1.name);
        System.out.println(g1.age);
        System.out.println(g1.gender);

        Parent p1 = new Parent();
        p1.eyeColour = "Black";

        System.out.println(p1.eyeColour);

        Child c1 = new Child();
        c1.hairColour = "Brown";

        System.out.println(c1.hairColour);
    }
}

class GrandParent {
    String name;
    int age;
    String gender;
}

class Parent extends GrandParent {
    String eyeColour;
}

class Child extends Parent {
    String hairColour;
}
