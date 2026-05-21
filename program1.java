import java.util.Scanner;
public class program1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        System.out.println("enter marks of 5 subjects");
        for(int i = 1; i <= 5; i++) {
            System.out.print("Subject " + i + ": ");
            int marks = sc.nextInt();
            total += marks;
        }
        double percentage = total / 5.0;
        System.out.println("total marks = "+total);
        System.out.println("percentage = "+percentage);
        if(percentage >= 90) {
            System.out.println("grade A");
        } else if(percentage >= 75) {
            System.out.println("grade B");
        } else if(percentage >= 50) {
            System.out.println("grade C");
        } else {
            System.out.println("fail");
        }
    }
}