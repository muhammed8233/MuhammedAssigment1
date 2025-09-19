import java.util.Scanner;
public class Temperature{
    public static String temperature(int temp){
        if (temp < 0){
            return temp + " temperature is freezing";
        }else if (temp > 0 && temp <= 15){
            return temp + " temperature is cold";
        } else if (temp > 15 && temp <= 30) {
            return temp + " temperature is normal";
        }else {
            return temp + " temperature is hot";
        }
    }
    public static void main(String[] args){
        System.out.print("Enter temperature");
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        System.out.println(temperature(number));
    }


}
