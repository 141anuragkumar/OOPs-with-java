package Abstraction;

import Revision.*;

// based on student 
public class abstraction {
    
    static abstract class student{
        void name(){
            System.out.println("Anurag");
        }
        abstract void phone();
        abstract void address();
    }
    static class graduation extends student{ 
        @Override //annotation
        void phone(){
            System.out.println("phone numbe is 7355605534");
        }
        @Override 
        void address(){
            System.out.println("Greater noida, uttar pradesh");
        }
    }
    static class graduation1 extends student{
        @Override 
        void phone(){
            System.out.println("phone numbe is 9845671543");
        }
        @Override 
        void address(){
            System.out.println("knowledge park 2, greater noida, uttar pradesh");
        }
    }

    public static void main(String[] args) {
        student sc = new graduation();

        sc.name();
        sc.phone();
        sc.address();

    }

}
