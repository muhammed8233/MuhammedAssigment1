import java.util.Scanner;
public class Calculator {
    public static int calculator(int x,char operator,int y){
        if (operator == '+'){
            return x + y;
        }else if (operator == '-'){
            return x - y;
        }else if (operator == '/'){
            return x / y;
        }else if (operator == '*'){
            return x * y;
        }
        return x + y;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number");
        int x = input.nextInt();
        System.out.print("enter operator");
        char operator = input.next().charAt(0);
        System.out.print("Enter second number");
        int y = input.nextInt();

        System.out.println(calculator(x,operator,y));


    }
}
