import java.util.Scanner;

public class CustomerPage {

    public static void customerMenu(Scanner sc, BankAccountManager manager) {

        while (true) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    int acc1 = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double amt1 = sc.nextDouble();
                    manager.deposit(acc1, amt1);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int acc2 = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double amt2 = sc.nextDouble();
                    manager.withdraw(acc2, amt2);
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int acc3 = sc.nextInt();
                    manager.showAccount(acc3);
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
}
