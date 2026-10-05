package Objects;

public class Callbyvalue {
    
    static void changenum(int x){
        x= 10;
        System.out.println("Inside method : "+x );
    }
    public static void main(String[] args) {
        int a = 50;
        System.out.println("Before method : "+a);

        changenum(a);
        System.out.println("After method  : "+a);
    }
}
// Before method   : 50
// Inside method   : 10 
// After method    : 50