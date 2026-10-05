package java_interfaces_10;

public class interface_vaariable {
    // in java multiple inheritance is not allowed 
    // but we can implement with via interface 

    //1: multiple_inheritance
    // interface a{
    //     void fun();
    // }
    // interface b{
    //     void fun2();
    // }
    // class c implements a,b{
    //     @Override 
    //     public void fun(){

    //     } 
    //     @Override 
    //     public void fun2(){

    //     }
    // }
    // public static void main(String[] args) {
        
    // }

// ============================================ 
// esme hum implement use  nhi use ker sakte aur extends eslea use karte hai ki hum apni alag 
// method bna sake na ki parent class ka use kare
// 2: interface inheritance 
    interface Animal{
        void bark();
    }
    interface Dog extends Animal{
        void eat();
    }
    class streetDog implements Dog{
        @Override 
        public void bark(){
            System.out.println("Barking");
        }
        @Override
        public void eat(){
            System.out.println("Eating");
        } 
    }



















}
