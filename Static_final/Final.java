package Static_final;

//kisi bhi variable ko final or fiexd value bananae ke lea final kl ause karte hai
public class Final {

    static class Random{

        static final double pi;

        static{
            pi = 3.14;
        }
    }
     public static void main(String[] args) {
        Random rd = new Random();
        
        System.out.println(rd.pi); 
     }

   
} 