package Revision;

public class callbyvalue {
    
    void Duplicate(int x){
        x = 10;
        System.out.println("Inner method  : "+x);
    }
    public static void main(String[] args) {
        callbyvalue d1 = new callbyvalue();
        int a = 15;
        System.out.println("Before method : "+a);

        d1.Duplicate(a);

        System.out.println("After method  : "+a);
 

    }
}

// Before method : 15
// Inner method  : 10
// After method  : 15