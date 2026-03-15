package customer;

import bank.BankAccount;

public class Customer {
    private String customerName;
    private BankAccount customerAccount;

    public Customer(String customerName, BankAccount customerAccount) {
        this.customerName = customerName;
        this.customerAccount = customerAccount;
    }

    public void performTransactions(double depositAmount, double withdrawAmount) {
        customerAccount.deposit(depositAmount);
        customerAccount.withdraw(withdrawAmount);
    }

    public void displayDetails() {
        System.out.println("Customer Name: " + customerName);
        customerAccount.showAccountInfo();
        System.out.println("----------------------");
    }
}