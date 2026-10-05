package java_interfaces_10;

public class DiamondProblem {
    
    interface A{
        void fun();
    }
    interface B extends A{
        default void fun(){
            System.out.println("B");
        }
    } 
    interface C extends A{
        default void fun(){
            System.out.println("C");
        }
    }
    static class D implements B,C{
        
        public void fun(){
            B.super.fun();
            C.super.fun();

           
        }
    }
    public static void main(String[] args) {
        D a = new D();
        a.fun();
    }
    
}

    
