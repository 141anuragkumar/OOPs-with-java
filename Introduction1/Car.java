package Introduction1;

public class Car {
    String carBrand;
    String color;
    String carType;
    String carCondition;
    
    void overallHistory(){
        System.out.println("History of my "+carBrand);
    }

    void print(){
        System.out.println("Car brand name : "+carBrand);
    }

    public static void main(String[] args) {
        Car c1 = new Car();
        c1.carBrand ="BMW i5";
        c1.color = "Ocian blue";

        c1.overallHistory();
        c1.print();
    }
}

