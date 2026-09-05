package Introduction1;

public class Student {

    String name;
    int rollNo;
    int age;
    String college;

    void examMarks(){
        System.out.println("Exam marks of "+name);
    }
    void print(){
        System.out.println("Name        : " +name);
        System.out.println("Roll Number : " +rollNo);
        System.out.println("Age         : " +age);
        System.out.println("College     : " +college);
    }
    
    public static void main(String[] args){
        
        Student st = new Student();

        st.name = "Anurag";
        st.rollNo = 23665185;
        st.age = 21;
        st.college = "Greater noida college";

        st.examMarks();
        st.print();

    }
}
