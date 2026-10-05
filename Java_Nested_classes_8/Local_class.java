package Java_Nested_classes_8;

public class Local_class {
    
    static class Outer{
        void greet(){

            class local{
                void sayhello(){
                    System.out.println("hello world!");
                }
            }
            local local = new local();
            local.sayhello();
        }
    }
    public static void main(String[] args) {
        Outer o1 = new Outer();
        o1.greet();
    }
}
