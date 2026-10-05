package Revision;

public class statics {
    
    static class Student{
        String name;
        int student_id;
        int roll_num;
        static String branch;
        static String College;

        Student(String name,int student_id,int roll_num){
            this.name = name;
            this.student_id = student_id;
            this.roll_num = roll_num;
        }

        static{
            branch = "Computer science with Artificial intelligence";
            College = "Greater noida college";
        }

    }
    public static void main(String[] args) {
        Student s1 = new Student("Anurag",23665185,21050011);

        System.out.println(s1.name+","+s1.student_id+","+s1.roll_num+","+Student.branch+","+Student.College);
    }
}
 