package Constructor2;

public class Default_constructor {
    
    static class Employee {
        String name;
        int age;
        String department; 
        String companyName;

        Employee(){

        }

        void employeeDetail(){
            System.out.println("Detail About "+name);
        }

        public static void main(String[] args) {
            Employee e1 = new Employee();

            System.out.println(e1.name);
            System.out.println(e1.age);
            System.out.println(e1.department);
            System.out.println(e1.companyName);
        }
    }




}
