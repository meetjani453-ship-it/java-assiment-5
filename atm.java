import java.util.Scanner;
public class atm{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pin = 1234;
        for(int i = 1; i <= 3; i++) {
            System.out.print("Enter PIN: ");
            int userPin = sc.nextInt();
            if(userPin == pin) {
                System.out.println("Login Successful");
                return;
            } else {
                System.out.println("Wrong PIN");
            }
        }
        System.out.println("Card Blocked");
    }
}