import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        int sum = 0;

        for(int i = 0; i < marks.length; i++) {
            System.out.print("Enter Marks: ");
            marks[i] = sc.nextInt();
            sum += marks[i];
        }

        double average = sum / 5.0;

        System.out.println("Average = " + average);
    }
}