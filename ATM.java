import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Account user = new Account(1234, 5000);

        System.out.println("===== ATM MACHINE =====");

        int attempts = 3;
        boolean login = false;

        while (attempts > 0) {
            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            if (user.validatePin(pin)) {
                login = true;
                break;
            } else {
                attempts--;
                System.out.println("Wrong PIN! Attempts left: " + attempts);
            }
        }

        if (login) {
            System.out.println("Login Successful!");
            ATMOperations atm = new ATMOperations(user);
            atm.showMenu();
        } else {
            System.out.println("Card Blocked!");
        }
    }
}