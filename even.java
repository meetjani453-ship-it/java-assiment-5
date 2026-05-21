import java.util.Scanner;
public class even{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int even = 0;
        int odd = 0;
        for(int i = 1; i <= 10; i++) {
            System.out.print("enter number: ");
            int num = sc.nextInt();
            if(num % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        System.out.println("Even Count = " + even);
        System.out.println("Odd Count = " + odd);
    }
}