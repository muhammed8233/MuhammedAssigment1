import java.util.Scanner;
public class LeapYear{
    public static String years(int year){
        if (year % 4 == 0 && year % 100 != 0){
            return year + " is a leap year";
        } else {
            return year + " is not a leap year";
        }
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter year");
        int year = input.nextInt();
        System.out.println(years(year));


    }
}