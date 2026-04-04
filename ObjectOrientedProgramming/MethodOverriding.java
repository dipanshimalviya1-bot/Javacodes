package ObjectOrientedProgramming;

public class MethodOverriding {
    public static void main(String[] args) {
        int a = 15;
        int b = 10;

        System.out.println(add(a, b));
        System.out.println(add(a, b));
    }
    public static int add(int a, int b){
        return a + b;
    }
    public static int add(int a, int b, int c){
        return a + b + c;
    }
}


