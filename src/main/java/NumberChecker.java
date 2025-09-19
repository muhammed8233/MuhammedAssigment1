import java.util.Scanner;
public class NumberChecker {
    public static String CheckNumb(int number){
        if(number > 0) {
           return  number + " is a positive number";
        } else if (number < 0){
           return number + " is a negative number";
        }else {
            return number + " is equal to zero";
        }
    }
    public static void main(String[] args) {
        System.out.print("Enter number");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        System.out.println(CheckNumb(number) );
    }
}


