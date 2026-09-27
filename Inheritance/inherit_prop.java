package Inheritance;
// Student class
public class inherit_prop {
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