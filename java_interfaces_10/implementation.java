package java_interfaces_10;

public class implementation {
     //interface not neet to make own objects
    // interface Car{
    //     void drive();
    // }
    // class thar implements Car{
    //     @Override
    //     public void drive(){
    //         System.out.println("Thar is driving");
    //     }
    // }
    // public static void main(String[] args) {
    //     Car c = new thar();
    //     c.drive();
    // }

    // ================================================== 


    // Exp 2 : payment 
    
    interface payment{
        void pay();
    }
    class debitCard implements payment{
        @Override 
        public void pay(){
            System.out.println("payment via debit card");
        }
    }
    class creditCard implements payment{
        @Override 
       public void pay(){
        System.out.println("payment via credit card");
       } 
    }
    public static void main(String[] args) {
        payment p = new creditCard();
        p.pay();

    }
}

