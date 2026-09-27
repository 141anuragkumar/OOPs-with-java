package Inheritance;

import Inheritance.inherit_prop.Student;

// here two or more level of family like parent > child > child > child
// but every previous is a parent of our next child
// 
public class multilevel2_inherit {
    
    static class employee{ //PARENT CLASS 
        String name;
        String role;
        String attendence;
        public void empName(){
            System.out.println("Anurag kumar"); 
        }
    }
    static class role extends employee{ //CHILD CLASS, BUT PARENT OF attendence 
        void emprole(){
            System.out.println("As a software engineer");
        }
    }
    static class attendence extends role{ //CHILD CLASS
        void empattendence(){
            System.out.println("Attendence marked 👍");
        }
    }

    public static void main(String[] args) {
        attendence em = new attendence();

        em.empName();
        em.emprole();
        em.empattendence();
        
        

    }

}
