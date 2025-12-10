import java.util.HashMap;

public class BankAccountManager {
    private HashMap<Integer, BankAccount> accounts = new HashMap<>();

    public void createAccount(int accNo, String name, double bal) {
        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists!");
            return;
        }
        BankAccount acc = new BankAccount(accNo, name, bal);
        accounts.put(accNo, acc);
        System.out.println("Account Created Successfully!");
    }

    public void deposit(int accNo, double amount) {
        if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found!");
            return;
        }
        accounts.get(accNo).deposit(amount);
    }

    public void withdraw(int accNo, double amount) {
        if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found!");
            return;
        }
        accounts.get(accNo).withdraw(amount);
    }

    public void showAccount(int accNo) {
        if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found!");
            return;
        }
        System.out.println(accounts.get(accNo));
    }

    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No Accounts Found!");
            return;
        }
        for (BankAccount acc : accounts.values()) {
            System.out.println(acc);
        }
    }

    public boolean accountExists(int accNo) {
        return accounts.containsKey(accNo);
    }
}
