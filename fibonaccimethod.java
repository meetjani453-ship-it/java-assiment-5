import java.util.Scanner;

public class FibonacciMethod {

    static void fibonacci(int n) {

        int a = 0;
        int b = 1;

        System.out.println("Fibonacci Series:");

        for(int i = 1; i <= n; i++) {

            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Limit: ");
        int n = sc.nextInt();

        fibonacci(n);
    }
}