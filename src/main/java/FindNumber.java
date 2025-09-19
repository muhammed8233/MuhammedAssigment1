import java.util.Scanner;
public class FindNumber {
    public static String largestNumbers(int a, int b, int c) {
        if (a > b && a > c) {
            return a + " is the largest number";
        } else if (b > a && b > c) {
            return b + " is the largest number";
        } else {
            return c + " is the largest number";
        }
    }
    public static String smallestNumber(int a, int b, int c) {
        if (a < b && a < c) {
            return a + " is the smallest number";
        } else if (b < a && b < c) {
            return b + " is the smallest number";
        } else {
            return c + " is the smallest number";

        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        System.out.print("Enter third number: ");
        int c = sc.nextInt();
        System.out.println("result are: " + largestNumbers(a,b,c)  + "\n" + smallestNumber(a,b,c));
    }
}
