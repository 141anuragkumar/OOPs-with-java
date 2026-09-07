package Constructor2;

public class this_channing {
    
    public static class car{
        String name;
        String color;
        int model;
        String fuelType;

        car(){
            this("unknown");
        }
        car(String name){
            this(name,"unknown");
        }
        car(String name,String color){
            this(name,color,0);
        }
        car(String name,String color,int model){
            this(name,color,model,"unknown");
        }
        car(String name, String color, int model, String fuelType){
            this.name = name;
            this.color = color;
            this.model = model;
            this.fuelType = fuelType;
            // System.out.println("i am in last constructor"); 
            
        }
        void markAttendence(){
            System.out.println("My car "+name+ "details is");
        }

    }
    public static void main(String[] args) {
        car c1 = new car();
        car c2 = new car("BMW i5");
        car c3 = new car("BMW i5","Deep Ocean");
        car c4 = new car("BMW i5","Deep Ocean",2026);
        car c5 = new car("BMW i5","Deep Ocean",2026,"Electric");

        System.out.println(c1);
        System.out.println(c2.name);
        System.out.println(c3.color);
        System.out.println(c4.model);
        System.out.println(c5.fuelType);
    }
}
