package Inheritance;

public class hierarchical4_inherit {
    
    static class dadaji{ 
        void mydada(){
            System.out.println("my dada ji");
        }
    }
    static class papaji extends dadaji{
        void mypapa(){
            System.out.println("my papa ji");
        }
    }
    static class me extends dadaji{
        void mee(){
            System.out.println("me");
        }
    }

    public static void main(String[] args) { 
        me m = new me();

        m.mydada();
        // m.mypapa();
        m.mee();
    }
}
















