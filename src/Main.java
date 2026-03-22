import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    //Task_1
    //printDigits(5481);
    //Task_2
    //int[] arr = {3, 2, 4, 1};
    //System.out.println(getAverage(arr, arr.length));
    //Task_3
    //System.out.println(isPrime(7, 2) ? "Prime" : "Composite");
    //Task_4
    //System.out.println(getFactorial(5));
    //Task_5
    //System.out.println(getFibonacchi(17));
    //Task_6
    //System.out.println(getPowerFunction(2, 10));
    //Task_7
    //int n = sc.nextInt();
    //gerReverse(n, sc);
    //Task_8
    //System.out.println(checkDigits("123b456"));
    //Task_9
    //System.out.println(countCharacters("hello"));
    //Task_10
    //System.out.println(getGCD(32, 48));
  }

  //Task_1
  public static void printDigits(int n) {
    if (n < 10) {
      System.out.println(n);
      return;
    }
    printDigits(n / 10);
    System.out.println(n % 10);
  }

  //Task_2
  public static double sumElements(int[] arr, int n) {
    if (n <= 0) return 0;
    return arr[n - 1] + sumElements(arr, n - 1);
  }
  public static double getAverage(int[] arr, int n) {
    return sumElements(arr, n) / n;
  }

  //Task_3
  public static boolean isPrime(int n, int divisor) {
    if (divisor == n) return true;
    if (n % divisor == 0) return false;
    return isPrime(n, divisor + 1);
  }

  //Task_4
  public static int getFactorial(int n) {
    if (n <= 1) return 1;
    return n * getFactorial(n - 1);
  }

  //Task_5
  public static int getFibonacchi(int n) {
    if (n == 0) return 0;
    if (n == 1) return 1;
    return getFibonacchi(n - 1) + getFibonacchi(n - 2);
  }

  //Task_6
  public static int getPowerFunction(int n, int power) {
    if (power <= 0) return 1;
    return getPowerFunction(n, power - 1) * n;
  }

  //Task_7
  public static void gerReverse(int n, Scanner sc) {
    if (n == 0) return;
    int num = sc.nextInt();
    gerReverse(n - 1, sc);
    System.out.println(num + " ");
  }

  //Task_8
  public static String checkDigits(String s) {
    if (s.isEmpty()) return "Yes";
    if (!Character.isDigit(s.charAt(0))) return "No";
    return checkDigits(s.substring(1));
  }

  //Task_9
  public static int countCharacters(String s) {
    if (s.isEmpty()) return 0;
    return 1 + countCharacters(s.substring(1));
  }

  //Task_10
  public static int getGCD(int a, int b) {
    if (b == 0) return a;
    return getGCD(b, a % b);
  }
}
