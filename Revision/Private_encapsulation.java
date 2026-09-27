package Revision;

public class Private_encapsulation {
    
    // static class bankAccount{

    //     private double balance;

    //     public void depositbalance(double amount){
    //         balance -= amount;
    //     }

    //     public double getbalance(){
    //         return balance;
    //     }
    // }
    // public static void main(String[] args) {
    //     bankAccount bc = new bankAccount();

    //     bc.balance = 5000;
    //     bc.depositbalance(4000);

    //     System.out.println("Balance : " +bc.getbalance());
    // }



    // Que 2: WAP to creat a bankaccount system to deposit and withdraw some amount 

    static class bankAccount{
        private double balance;

        public void deposit(double amount){
            balance -= amount;
        }

        public double getbalance(){
            return balance;
        }
    }

    public static void main(String[] args) {
        bankAccount bc = new bankAccount();

        bc.balance = 5000;

        bc.deposit(3000);
        System.out.println("Moneybc : "+bc.getbalance());


    }
    
}
