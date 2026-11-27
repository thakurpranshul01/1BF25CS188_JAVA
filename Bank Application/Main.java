import transaction.Account;
import reports.TransactionReport;

public class Main{
    public static void main(String[] args){
        Account a = new Account(1001,0);
        a.deposit(4000);
        a.withdraw(2000);
        TransactionReport t = new TransactionReport();
        t.generateReport(a);
    }
}
