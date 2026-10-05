package Revision;

public class callbyref {
    static class Account{
        int balance;
    }
    static void withdraw(Account account){
        account.balance = account.balance -1000;
    }

    public static void main(String[] args) {
        Account acunt = new Account();

        acunt.balance = 5000;

        System.out.println("Total balance     : "+acunt.balance);

        withdraw(acunt);

         System.out.println("Available balance : "+acunt.balance);

    }
}

// Total balance     :5000
// Available balance :4000