package Encapsulation;
//student class
public class getter_setter_studentclass {

    static class Student{
        private String name;
        private int age;
        private int roll_no;
        private String college_name;

        Student(String name,int age,int roll_no,String college_name){
            this.name = name;
            this.age = age;
            this.roll_no = roll_no;
            this.college_name = college_name;
        }

        public void setname(String name){
            this.name = name;
        }
        public String getname(){
            return name;
        }

        public void setage(int age){
            this.age = age;
        }
        public int getage(){
            return age;
        }

        public void setroll_no(int roll_no){
            this.roll_no = roll_no;
        }
        public int getroll_no(){
            return roll_no;
        }

        public void setcollege_name(String college_name){
            this.college_name = college_name;
        }
        public String getcollege_name(){
            return college_name; 
        }


        public static void main(String[] args) {
            Student sc = new Student("Anurag",20,23665185,"Greater noida college");

            // sc.name = "Anurag";
            sc.setname("kumar");
            System.out.println(sc.getname());

            System.out.println(sc.getage());
            System.out.println(sc.getroll_no());
            System.out.println(sc.getcollege_name());
        }
    }
}
