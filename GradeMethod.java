import java.util.Scanner;

public class GradeMethod {

    static String getGrade(int marks) {

        if(marks >= 90) {
            return "A";
        } else if(marks >= 75) {
            return "B";
        } else if(marks >= 50) {
            return "C";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        System.out.println("Grade = " + getGrade(marks));
    }
}