package Inheritance;
// Student class
// simple inheritance is a simlple type of inheritance 
// here present a parent and sinl;e child that's all

public class simple1_inherit {
    static class Student{ 
        String name;
        void attendence(){
            System.out.println("Attendence marked");

        }
    }

    static class collegeStudent extends Student{ //inherit class from studetn as a parent class
        void batch(){
            System.out.println("2027 batch"); 
        }
    }
    public static void main(String[] args) {
        collegeStudent cs = new collegeStudent();
        
        System.out.println("Anurag");
        
        cs.batch(); 
        cs.attendence();
    }
}