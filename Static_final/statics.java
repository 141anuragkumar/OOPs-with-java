package Static_final;

public class statics {
    
    static class Student{
        String name;
        int age;
        String address;
        static String college;
 
        Student(String name,int age,String address){
            this.name = name;
            this.age = age;
            this.address = address;

        }
        static{ 
            college = "Grater noida college";
        }

        
    }

    public static void main(String[] args) {
        Student s1 = new Student("Anurag",20,"Greater noida");
        Student s2 = new Student("Abhishek",24,"Greater noida");

        System.out.println("Name : "+s1.name+","+"Age : "+s1.age+","+"Address : "+s1.address+","+"College : "+Student.college);
        System.out.println("Name : "+s2.name+","+"Age : "+s2.age+","+"Address : "+s2.address+","+"College : "+Student.college);
    }
    

}
