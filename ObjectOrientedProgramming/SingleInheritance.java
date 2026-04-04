package ObjectOrientedProgramming;

public class SingleInheritance {

    public static void main(String[] args) {

        Parent p1 = new Parent();
        p1.name = "Aman";
        p1.age = 40;
        p1.gender = "Male";

        Child c1 = new Child();
        c1.name = "Ashu";
        c1.age = 25;
        c1.gender = "Male";
        c1.eyeColour = "Black";

        System.out.println(p1.age);
        System.out.println(c1.eyeColour);
    }
}

class Parent {
    String name;
    int age;
    String gender;
}

class Child extends Parent {
    String eyeColour;
}

