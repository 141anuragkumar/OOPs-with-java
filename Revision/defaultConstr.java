package Revision;

public class defaultConstr {

    static class Student{
        String name;
        String semester;
        int rollNo;
        String streame;
        int passingYear;

        Student(){ //default constructor

            // this.name = "Anurag";
            // this.semester = "7th semester";
            // this.rollNo = 2366;
            // this.streame = "Computer science";
            // this.passingYear = 2027;
        }
 
        void aboutStu(){
            System.out.println("----All About "+name+"----");
        }
        void print(){
            
        }
    }
    public static void main(String[] args) {
        Student st = new Student();

        st.aboutStu();
        System.out.println("Student name : "+st.name);
        System.out.println("Semester     : "+st.semester);
        System.out.println("Roll number  : "+st.rollNo);
        System.out.println("Streame      : "+st.streame);
        System.out.println("Passing year : "+st.passingYear);

        
        st.print();

    }

    
}
