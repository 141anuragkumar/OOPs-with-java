package Constructor2;

public class Parameterized_const {
    
    public static class Employee{
        String Name;
        int age;
        String phone;
        int Salary;
        String email;

        Employee(){

        }

        Employee(String n, int a, String p, int s, String e){
            Name = n;
            age = a;
            phone = p;
            Salary = s;
            email = e;
        }

        void employeeDetail(){
            System.out.println("Detail about "+Name);
        }

        public static void main(String[] args) {
            Employee e1 = new Employee("Anurag",21,"7355605534",96000,"anuragkumar@gmail.com");

            e1.employeeDetail();
            System.out.println("Name   : "+e1.Name);
            System.out.println("Age    : "+e1.age);
            System.out.println("Phone  : "+e1.phone);
            System.out.println("Salary : "+e1.Salary);
            System.out.println("Email  : "+e1.email);


        }
    }
}
