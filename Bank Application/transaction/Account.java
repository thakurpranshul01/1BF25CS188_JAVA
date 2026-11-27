package transaction;
public class Account{
    private int accountNumber;
    private double balance;

    public Account(int a,double b){
        accountNumber = a;
        balance = b;
    }

    public void deposit(double amt){
        balance += amt;
        System.out.println(amt+"₹ deposited");
    }

    public void withdraw(double amt){
        if(amt > balance){
            System.out.println("Insufficient balance");
        }
        else{
            balance -= amt;
            System.out.println(amt+"₹ withdawed");
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
}