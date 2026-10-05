package java_interfaces_10;

public class resolution_priority {
    // Resolution priority rule 
    // agar humne c class me koe method nhi declear kea to wo bydefault 
    // class walle ko implement karefa keoki class ki proirity jayada hai interface se 

    interface A{
        default void fun(){
            System.out.println("Inside A interface");
        }
    }
    static class B{
        public void fun(){
            System.out.println("Inside B interface");
        }
    } 
    static class C extends B implements A{
        
    }
    public static void main(String[] args) {
        C c = new C();
        c.fun();
    }
}
