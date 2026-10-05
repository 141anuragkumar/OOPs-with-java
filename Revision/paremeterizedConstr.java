package Revision;

public class paremeterizedConstr{

    static class Student{
        String name;
        String semester;
        int rollNo;
        String streame;
        int passingYear;

        Student(){

        }
        Student(String n,String s,int r,String st,int p){
            name = n;
            semester = s;
            rollNo = r;
            streame = st;
            passingYear = p;

        }
        void aboutStu(){
            System.out.println("===== All about "+name+" =====");
        }

        public static void main(String[] args) {

            Student se = new Student("Anurag","7th",2366,"Computer science and engineering",2027);
 
            se.aboutStu();
            System.out.println("Name         : "+se.name);
            System.out.println("Semester     : "+se.semester);
            System.out.println("Roll number  : "+se.rollNo);
            System.out.println("Streame      : "+se.streame);
            System.out.println("Passing year : "+se.passingYear);

        }



}
}
