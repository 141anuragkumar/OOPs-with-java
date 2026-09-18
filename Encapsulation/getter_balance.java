package Encapsulation;

public class getter_balance {
    static class BankAccount{
        private double balance;

    
    public void deposit(int amount){
        balance += amount; 
    }
    public void withdraw(int amount){
        balance -= amount;
    }
    public double getBalance(){
        return balance;
    }

    public static void main(String[] args) {
    BankAccount ba = new BankAccount();

    ba.deposit(10000);
    ba.withdraw(50000);

    System.out.println(ba.getBalance());
}

}

}