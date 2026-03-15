import java.util.Scanner;
import bank.BankAccount;
import customer.Customer;

public class Driver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();
        sc.nextLine();

        Customer[] customers = new Customer[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for Customer " + (i + 1));

            System.out.print("Customer Name: ");
            String cname = sc.nextLine();

            System.out.print("Initial Balance: ");
            double balance = sc.nextDouble();

            BankAccount account = new BankAccount(cname, balance);
            customers[i] = new Customer(cname, account);

            System.out.print("Deposit Amount: ");
            double deposit = sc.nextDouble();

            System.out.print("Withdraw Amount: ");
            double withdraw = sc.nextDouble();
            sc.nextLine();

            customers[i].performTransactions(deposit, withdraw);
        }

        System.out.println("\nAll Customer Details:");
        for (int i = 0; i < n; i++) {
            customers[i].displayDetails();
        }

        sc.close();
    }
}