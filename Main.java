import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccountManager manager = new BankAccountManager();

        while (true) {
            System.out.println("\n==== Bank Account System ====");
            System.out.println("1. Manager Mode");
            System.out.println("2. Customer Mode");
            System.out.println("3. Exit");
            System.out.print("Select mode: ");

            int mode = scanner.nextInt();
            scanner.nextLine();

            switch (mode) {
                case 1:
                    if (authenticateManager(scanner)) {
                        managerMode(scanner, manager);
                    } else {
                        System.out.println("Incorrect Password. Access Denied!");
                    }
                    break;

                case 2:
                    CustomerPage.customerMenu(scanner, manager);
                    break;

                case 3:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    private static boolean authenticateManager(Scanner scanner) {
        System.out.print("Enter Manager Password: ");
        String pass = scanner.nextLine();
        return pass.equals("admin123");
    }

    private static void managerMode(Scanner sc, BankAccountManager manager) {
        while (true) {
            System.out.println("\n--- Manager Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Back");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();

                    manager.createAccount(accNo, name, bal);
                    break;

                case 2:
                    manager.showAllAccounts();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
