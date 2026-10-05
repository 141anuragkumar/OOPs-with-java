package Revision;

public class ChaTH {
    
    static class Student1{ //channing using this keyword

        String name;
        String semester;
        int rollNo;
        String streame;
        int passingYear;


        Student1(){
            this("unknown");
        }
        Student1(String name){
            this(name,"unknown");
        }
        Student1(String name,String semester){
            this(name,semester,0);
        }
        Student1(String name,String semester,int rollNo){
            this(name,semester,rollNo,"unknown");
        }
        Student1(String name,String semester,int rollNo,String streame){
            this(name,semester,rollNo,streame,0);
        }
        Student1(String name,String semester,int rollNo,String streame,int passingYear){
            this.name = name;
            this.semester = semester;
            this.rollNo = rollNo;
            this.streame = streame;
            this.passingYear = passingYear;
        }

        void studentDetail(){
            System.out.println("=====All About "+name+"=====");
        }

        public static void main(String[] args) {
            Student1 s1 = new Student1();
            Student1 s2 = new Student1("ANURAG KUAMR");
            Student1 s3 = new Student1("Aman KUMAR","7th semester");
            Student1 s4 = new Student1("ANuj KUMAR","4th semester",2366);
            Student1 s5 = new Student1("Abhay KUMAR","5th semester",2567,"Computer science");
            Student1 s6 = new Student1("Aryan KUMAR","6th semester",8975,"Computer science",2027);



            s1.studentDetail();

            System.out.println(s1.name);
            System.out.println(s2.name);
            System.out.println(s3.semester);
            System.out.println(s4.rollNo);
            System.out.println(s5.streame);
            System.out.println(s6.streame);

 
        }


    }
    


}
