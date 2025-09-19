import java.util.Scanner;
public class StudentGrade {
    public static String Average(int score) {
        if (score >= 70){
            return "A";
        } else if (score >= 60) {
            return "B";
        }else if(score >= 50) {
            return "C";
        } else if (score >= 40) {
            return "D";
        }else {
            return "F";
        }
    }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter student score: ");
        int score = in.nextInt();
        System.out.println(Average(score) );
    }
}
