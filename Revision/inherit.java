package Revision;

public class inherit {
    
    static class car{

        String carbrand;
        String model;
        double price;
        public void carfeature(){
            System.out.println("Car brand : BMW");
            System.out.println("car model : i7");
            System.out.println("Onroad $  : 1.5 Cr");
        
        }
    }
    static class carType extends car{
        public void fueltype(){
            System.out.println("Fel type  : Disel");
        } 

    }
    public static void main(String[] args) {
        carType ct = new carType();

        ct.carfeature();
        ct.fueltype();
        
    }
}
