package Function;

public class function {
    public static void main(String[] args) {

      // Pattern
      
      printSquarePattern(5);

      printRightTringle(5);

      PrintBinary(5);

      printDiamond(5);

      printHollow(5);

      printButterfly(5);

      printDrumPattern(5);

      printTringle(5);

      printSquareHollow(5);

      printVPattern(5);

      printAlphaPattern(5);

      printNumberTringlePattern(5);

      printHalfDiamond(5);
      
      printDownTringlePattern(5);

      printRow(5);
      printCol(5);

      // Loop

      printHello(5);
      print1ToN(10);
      printSumOfDigits(10);
      printFactorOfN(10);
      printPrimeOrNot(5);
      print1ToNEvenOdd(10);
      printFactorialOfN(10);
      printMultiplicationTableOfN(12);
      System.out.println(printReverseString("Coding"));
      printPalindromeOrNot("madam");
      printCountNumberOfDigits(1234);
      printReverseNumber(1234);
      printCheckPrime(12345);
      printGcdOfTwoNumbers(10, 15);
      printPowerOfANumber(5, 3);
      printPerfectSquare(16);
      printFibbonaci(5);
      printTribbonaci(5); 

      if(checkHarshadNumber(18) == true){
        System.out.println("Harshad");
      }
      else{
        System.out.println("Not Harshad");
      }
      
      if(powerOf2(1) == true){
        System.out.println("PowerOf2");
      }
      if(powerOf3(1) == true){
        System.out.println("PowerOf3");
      }
      if(powerOf4(1) == true){
        System.out.println("PowerOf4");
      }

      printKthFacterOfN(20, 10);
      printArmstrongNumber(153);
      printRemoveZerosInDecimal(1002003);
      printAlternateDigitsPrime(12345);
    }

    // Pattern

    public static void printSquarePattern(int n){
      for(int i=1; i<=n; i++){
        for(int j=1; j<=n; j++){
          System.out.print("*");
        }
        System.out.println();
      }
    }
    public static void printRightTringle(int n){
      for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
          System.out.print("*");
        }
        System.out.println();
      }
    }
    public static void PrintBinary(int n){
      for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
          if(i % 2 == 0){
            if(j % 2 == 0){
              System.out.print(1);
            }
            else{
              System.out.print(0);
            }
          }
          else{
            if(j % 2 == 0){
              System.out.print(0);
            }
            else{
              System.out.print(1);
            }
          }
        }
        System.out.println();
      }
    }
    public static void printDiamond(int n){
      for(int i=1; i<=n; i++){
        
        for(int j=1; j<=n-i; j++){
          System.out.print(" ");
        }
        for(int j=1; j<=2*i-1; j++){
          System.out.print("*");
        }
        System.out.println();
      }
      for(int i=n; i>=1; i--){
        for(int j=1; j<=n-i; j++){
          System.out.print(" ");
        }
        for(int j=1; j<=2*i-1; j++){
          System.out.print("*");
        }
        System.out.println();
      }
    }
    public static void printHollow(int n){
      for(int i=n; i>=1; i--){
        for(int j=1; j<=i; j++){
          System.out.print("*");
        }
        for(int j=1; j<=2*(n-i); j++){
          System.out.print(" ");
        }
        for(int j=1; j<=i; j++){
          System.out.print("*");
        }
        System.out.println();
      }
      for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
          System.out.print("*");
        }
        for(int j=1; j<=2*(n-i); j++){
          System.out.print(" ");
        }
        for(int j=1; j<=i; j++){
          System.out.print("*");
        }
        System.out.println();
      }
    }
    public static void printButterfly(int n){
      for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
          System.out.print("*");
        }
        for(int j=1; j<=2*(n-i); j++){
          System.out.print(" ");
        }
        for(int j=1; j<=i; j++){
          System.out.print("*");
        }
        System.out.println();
      }
      for(int i=n; i>=1; i--){
        for(int j=1; j<=i; j++){
          System.out.print("*");
        }
        for(int j=1; j<=2*(n-i); j++){
          System.out.print(" ");
        }
        for(int j=1; j<=i; j++){
          System.out.print("*");
        }
        System.out.println();
      }
    }
    public static void printDrumPattern(int n){
      for(int i=n; i>=1; i--){
        for(int j=1; j<=n-i; j++){
          System.out.print(" ");
        }
        for(int j=1; j<=2*i-1; j++){
          System.out.print("*");
        }
        System.out.println();
      }
      for(int i=1; i<=n; i++){
        for(int j=1; j<=n-i; j++){
          System.out.print(" ");
        }
        for(int j=1; j<=2*i-1; j++){
          System.out.print("*");
        }
        System.out.println();
      }
    }
    public static void printTringle(int n){
      for(int i=1; i<=n; i++){
        for(int j=1; j<=n-i; j++){
          System.out.print(" ");
        }
        for(int j=1; j<=2*i-1; j++){
          System.out.print("*");
        }
        System.out.println();
      }
    }
    public static void printSquareHollow(int n){
      for(int i=1; i<=n; i++){
        for(int j=1; j<=n; j++){
          if(i==1 || i==n){
            System.out.print("*");
          }
          else{
            if(j==1 || j==n){
              System.out.print("*");
            }
            else{
              System.out.print(" ");
            }
          }
        }
        System.out.println();
      }
    }
    public static void printVPattern(int n){
      for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
          System.out.print(j);
        }
        for(int j=1; j<=2*(n-i); j++){
          System.out.print(" ");
        }
        for(int j=i; j>=1; j--){
          System.out.print(j);
        }
        System.out.println();
      }
    }
    public static void printAlphaPattern(int n){
      char ch = 'A';
      for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
          System.out.print(ch);
        }
        ch++;
        System.out.println();
        }
    }
    public static void printNumberTringlePattern(int n){
       int k = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(k++ + " ");
            }
            System.out.println();
        } 
     }
    public static void printHalfDiamond(int n){
      for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
          System.out.print("*");
        }
        System.out.println();
      }
      for(int i=n-1; i>=1; i--){
        for(int j=1; j<=i; j++){
          System.out.print("*");
        }
        System.out.println();
      }
    }
    public static void printDownTringlePattern(int n){
      for(int i=n; i>=1; i--){
        for(int j=1; j<=n-i; j++){
          System.out.print(" ");
        }
        for(int j=1; j<=2*i-1; j++){
          System.out.print("*");
        }
        System.out.println();
      }
    }
    public static void printRow(int n){   
        for (int i = n; i >= 1; i--){
            for (int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }    
    public static void printCol(int n){
        for (int i = 2; i <= n; i++){
            for (int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Loop

    public static void printHello(int n){
      for(int i=1; i<=n; i++){
        System.out.println("Hello");
      }
      
    }
    public static void print1ToN(int n){
      for(int i=1; i<=n; i++){
        System.out.println(i);
      }
    }
    public static void printSumOfDigits(int n){
      int sum = 0;
      for(int i=1; i<=n; i++){
        sum = sum + i;
      }
      System.out.println(sum);
    }
    public static void printFactorOfN(int n){
      for(int i=1; i<=n; i++){
        if(n % i == 0){
          System.out.println(i);
        }
      }
    }
    public static void printPrimeOrNot(int n){
      int count = 0;
      for(int i=1; i<=n; i++){
        if(n % i == 0){
          count++;
        }
      }
      if(count == 2){
        System.out.println("No is Prime");
      }
      else{
        System.out.println("No is not Prime");
      }
    }
    public static void print1ToNEvenOdd(int n){
      for(int i=2; i<=n; i=i+2){
        System.out.println(i);
      }
      for(int i=1; i<=n; i=i+2){
        System.out.println(i);
      }
    }
    public static void printFactorialOfN(int n){
      int fect = 1;
      for(int i=1; i<=n; i++){
        fect = fect * i;
      }
      System.out.println(fect);
    }
    public static void printMultiplicationTableOfN(int n){
      for(int i=1; i<=10; i++){
        System.out.println(n + "x" + i + "=" + n*i);
      }
    }
    public static String printReverseString(String s){
      String rev = "";
      for(int i=s.length()-1; i>=0; i--){
        rev = rev + s.charAt(i);
      }
      return rev;
    }
    public static void printPalindromeOrNot(String s){
       String rev = "";
       for(int i = s.length() - 1; i >= 0; i--){
        rev = rev + s.charAt(i);
       }
       if(s.equals(rev)){
          System.out.println("Palindrome");
       } 
       else {
          System.out.println("Not Palindrome");
       }
    }
    public static void printCountNumberOfDigits(int n){
      int count = 0;
      while(n>0){
        count++;
        n = n / 10;
      }
      System.out.println(count);
    }
    public static void printReverseNumber(int n){
      int rev = 0;
      while(n>0){
        int rem = n % 10;
        rev = rev * 10 + rem;
        n = n / 10;
      }
      System.out.println(rev);
    }
    public static void printCheckPrime(int n){
      int rev = 0;
      while(n>0){
        int rem = n % 10;
        if(rem==2 || rem==3 || rem==5 || rem==7){
          rev = rev * 10 + rem;
        }
        n = n / 10;
      }
      System.out.println(rev);
    }
    public static void printGcdOfTwoNumbers(int a, int b) {
        int min = Math.min(a, b);
        int gcd = 1;
        for(int i=min; i>=1; i--){
          if(a % i == 0 && b % i == 0){
            gcd = i;
            break;
          }
        }
        System.out.println(gcd);
    }
    public static void printPowerOfANumber(int a, int b){
      int power = 1;
      for(int i=1; i<=a; i++){
        power = power * a;
      }
      System.out.println(power);
    }
    public static void printPerfectSquare(int x){
      double ans = Math.sqrt(x);
      if(ans == (int)ans){
        System.out.println("perfect square");
      }
      else{
        System.out.println("Not perfect square");
      }
    }
    public static void printFibbonaci(int n){
      if(n==0 || n==1){
        System.out.print(n);
      }
      int a = 0;
      int b = 1;
      int sum = 0;
      for(int i=2; i<=n; i++){
        sum = a + b;
        a = b;
        b = sum;
      }
      System.out.println(sum);
    }
    public static void printTribbonaci(int n){
      if(n==0 || n==1){
        System.out.print(n);
      }
      if(n==2){
        System.out.print(1);
      }
      int a = 0;
      int b = 1;
      int c = 1;
      int sum = 0;
      for(int i=3; i<=n; i++){
        sum = a + b + c;
        a = b;
        b = c;
        c = sum;
      }
      System.out.println(sum);
    }
    public static boolean checkHarshadNumber(int n){
      int sum = 0;
      int dummy = n;
      while(n != 0){
        sum = sum + n % 10;
        n = n / 10;
      }
      return dummy % sum == 0;
  
    }
    public static boolean powerOf2(int n){
      if(n==1){
        return true;
      }
      while(n != 0){
        if(n % 2 == 0){
          n = n / 2;
        }
        else{
          return false;
        }
      }
      return true;
    }
    public static boolean powerOf3(int n){
      if(n==1){
        return true;
      }
      while(n != 0){
        if(n % 3 == 0){
          n = n / 3;
        }
        else{
          return false;
        }
      }
      return true;
    }
    public static boolean powerOf4(int n){
      if(n==1){
        return true;
      }
      while(n != 0){
        if(n % 4 == 0){
          n = n / 4;
        }
        else{
          return false;
        }
      }
      return true;
    }
    public static void printKthFacterOfN(int n, int k){
      int count = 0;
      int ans = -1;
      for(int i=1; i<=n; i++){
        if(n % i == 0){
          count++;
        }
        if(count == k){
          ans = i;
          break;
        }
      }
      System.out.println(ans);
    }
    public static void printArmstrongNumber(int n){
      int dummy = n;
      int copy = n; 
      int sum = 0;
      int dc = 0;
      while(n != 0){
        dc = dc + 1;
        n = n / 10;
      }
      while(dummy != 0){
        int rem = dummy % 10;
        sum = sum + (int)Math.pow(rem, dc);
        dummy = dummy / 10;
      }
      if(copy == sum){
        System.out.println("armstrong");
      }
      else{
        System.out.println("Not armstrong");
      }
    }
    public static void printRemoveZerosInDecimal(long n){
      long rev = 0;
      while(n != 0){
        long rem = n % 10;
        if(rem != 0){
          rev = rev * 10 + rem;
        }
        n = n / 10;
      }
      long rev1 = 0;
      while(rev != 0){
        long rem = rev % 10;
        if(rem != 0){
          rev1 = rev1 * 10 + rem;
        } 
        rev = rev / 10;
      }
      System.out.println(rev1);
    }
    public static void printAlternateDigitsPrime(int n){
      int sum = 0;
      while(n != 0){
        int rem = n % 10;
        sum = sum + rem;
         n = n / 100;
      }
      System.out.println(sum);
    }
}

