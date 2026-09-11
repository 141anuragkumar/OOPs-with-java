package Objects;

public class callByReference {
    

    static class Account{
        int balance;
    }
        static void withdraw(Account account){

            account.balance = account.balance - 1000;
        }

        public static void main(String[] args) {
        Account myAccount = new Account();

        myAccount.balance = 5000;
        System.out.println("Total     : Rs. "+myAccount.balance);

        withdraw(myAccount);

        System.out.println("Available : Rs. "+myAccount.balance);

        }
    
}
