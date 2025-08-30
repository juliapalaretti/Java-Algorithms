package org.practice.BankAccount;

public class BankAccount {
    /* Specifications:
    *  Add a withdraw method and a deposit method
    *  Encapsulate the class and build a constructor
    *  Create a Main class that makes a Bank Account instance, withdraw a certain amount and print */

    private String owner;
    private Double balance;

    public BankAccount(String owner, Double balance){
        this.owner = owner;
        this.balance = balance;
    }

    public void withdraw(Double money){
        if (money >= 0 && money <= this.getBalance()) {
            this.balance = this.balance - money;
        }
    }

    public void deposit(Double money) {
        if (money > 0) {
            this.balance = this.balance + money;
        }
    }

    public String getOwner(){
        return owner;
    }

    public Double getBalance() {
        return balance;
    }

}
