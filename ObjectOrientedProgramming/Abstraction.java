package ObjectOrientedProgramming;

abstract class Bank{
  abstract void getInterestRate();
  void welcomeNote(){
    System.out.println("Welcome");
  }
}
class PNB extends Bank{
  void getInterestRate(){
    System.out.println("PNB interest rate on 6.5 %");
  }
}
class SBI extends Bank{                                                                                                                                                                                                                                                                                 
  void getInterestRate(){
    System.out.println("SBI interest rate on 7.5 %");
  }
}

public class Abstraction {
    public static void main(String[] args) {
      Bank c1 = new PNB();
      c1.welcomeNote();
      c1.getInterestRate();
      
      Bank c2 = new SBI();
      c2.getInterestRate();
    }
}

    

