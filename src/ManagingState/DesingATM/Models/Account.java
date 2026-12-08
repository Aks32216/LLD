package ManagingState.DesingATM.Models;

import ManagingState.DesingATM.Exceptions.ATMException;

public class Account {
    private final String accountNumber;
    private double balance;

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public synchronized void debit(double amount) {
        if(balance-amount<0){
            throw new ATMException("Insufficient Balance");
        }
        balance-=amount;
    }

    public synchronized void credit(double amount) {
        if(amount<0){
            throw new ATMException(
                    "Insufficient funds. Account balance: $" + balance + ", requested: $" + amount
            );
        }
        balance += amount;
    }

    public synchronized double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}
