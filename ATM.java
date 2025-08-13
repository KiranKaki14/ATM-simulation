import java.util.*;
import java.io.*;

public class ATM {
    private static List<Account> accounts = new ArrayList<>();
    private static final String FILE_NAME = "accounts.dat";

    public static void main(String[] args) {
        loadAccounts();

        Scanner sc = new Scanner(System.in);
        System.out.println("===== Welcome to Java ATM =====");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your PIN: ");
        int pin = sc.nextInt();

        Account currentAccount = login(name, pin);

        if (currentAccount == null) {
            System.out.println("Invalid credentials. Exiting...");
            return;
        }

        while (true) {
            System.out.println("\n===== ATM Menu =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your balance: ₹" + currentAccount.getBalance());
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmount = sc.nextDouble();
                    currentAccount.deposit(depositAmount);
                    saveAccounts();
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmount = sc.nextDouble();
                    currentAccount.withdraw(withdrawAmount);
                    saveAccounts();
                    break;
                case 4:
                    System.out.println("Thank you for using our ATM!");
                    saveAccounts();
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static Account login(String name, int pin) {
        for (Account acc : accounts) {
            if (acc.getName().equalsIgnoreCase(name) && acc.checkPin(pin)) {
                return acc;
            }
        }
        return null;
    }

    private static void loadAccounts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            accounts = (ArrayList<Account>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("No accounts found. Creating default account...");
            accounts.add(new Account("User1", 1234, 5000));
            saveAccounts();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private static void saveAccounts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
