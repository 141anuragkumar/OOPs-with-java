package Java_Nested_classes_8;

import java.util.prefs.BackingStoreException;

public class innerORnonstatic {
    
    // Bank Account with Transaction History
    // Each bank account has its own balance and account holder name.
    // A TransactionHistory class needs to know which specific account's data it's
    // showing — so it must be a non-static inner class.

    static class banakAccount{
        private String Accountholdername;
        private double balance;

        banakAccount(String Accountholdername, double amount){
            this.Accountholdername = Accountholdername;
            this.balance = balance;
        }
        class TransactionHistory{
            void showTransaction(double amount){
                balance += amount;
                System.out.println("Account holder : "+ Accountholdername + " | Deposit : " + amount + " | New Balance : " + balance);
            }
        }
    }
    public static void main(String[] args) {
        banakAccount bnk = new banakAccount("Anurag", 500000);
        banakAccount.TransactionHistory trnc = bnk.new TransactionHistory();

        trnc.showTransaction(100000);
    }
}
