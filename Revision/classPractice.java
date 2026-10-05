package Revision;

public class classPractice {
    
    static class Car{
        String carName;
        String carColor;
        String fuelType;
        String carModel;

        void carVarient(){
            System.out.println("Car is premium and luxery name "+carName);
        }
        void print(){
            System.out.println("Car brand  : "+carName);
            System.out.println("Car colour : "+carColor);
            System.out.println("Fule type  : "+fuelType);
            System.out.println("Model name : "+carModel);
        }
 
        public static void main(String[] args) {
        Car c1 = new Car();

        c1.carName = "BMW 5i";
        c1.carColor = "Deep blue";
        c1.fuelType = "Disel";
        c1.carModel = "2026";
        c1.carVarient();
        c1.print();
    }
    

    }
        
}
