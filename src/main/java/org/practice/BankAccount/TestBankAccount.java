package org.practice.BankAccount;

public class TestBankAccount {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Julia", 1500.25);

        System.out.println("Hello " + account.getOwner() + "! Current balance: $" + account.getBalance());

        account.withdraw(200d);

        System.out.println("Balance after withdrawing $200: " + account.getBalance());

        account.deposit(524.33);

        System.out.println("Balance after depositing $524.33: " + account.getBalance());
    }
}
