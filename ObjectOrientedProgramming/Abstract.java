package ObjectOrientedProgramming;

abstract class RBI{
  abstract void interestRate();
  abstract void interestOnRd();
  abstract void interestOnFd();
}

class PNB extends RBI{
  void interestRate(){
    System.out.println("8 % on home loan");
  }
  
  void interestOnRd(){
    System.out.println("8.5 % on Rd");
  }
  
  void interestOnFd(){
    System.out.println("6.5 % on Fd");
  }
}

class SBI extends RBI{
  void interestRate(){
    System.out.println("6 % on car loan");
  } 
  void interestOnRd(){
    System.out.println("8.5 % on Rd");
  }
  
  void interestOnFd(){
    System.out.println("6.5 % on Fd");
  }  
}

public class Abstract {
    public static void main(String[] args) {
     PNB c1 = new PNB();
     c1.interestRate();
     c1.interestOnRd();
     c1.interestOnFd();

     SBI c2 = new SBI();
     c2.interestRate();
     c2.interestOnFd();
     c2.interestOnRd();
    }
}