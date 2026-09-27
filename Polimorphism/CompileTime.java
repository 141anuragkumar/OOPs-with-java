package Polimorphism;

public class CompileTime { //it means same method name but different parameter
    // Que 1: Shopping cart
        //    ShoppingCart class banao jisme addItem() method ke 3 overloaded versions hon:

        //    addItem(String name) — sirf naam add karo (price 0 maan lo)
        //    addItem(String name, double price) — naam + price ke sath
        //    addItem(String name, double price, int quantity) — naam + price + quantity ke sath (total = price × quantity print karo) 

    // static class ShoppingCart{

    //     void addItem(String name){
    //         // name = "Maggi";
    //         System.out.println("Product name : "+name);

    //     }
    //     void addItem(String name, double price){
    //         // name = "maggie";
    //         // price = 30;

    //         // System.out.println("Priduct name    : "+name);
    //         System.out.println("Product price : "+price);
    //     }
    //     void addItem(String name, double price, int quantity){
    //         // name = "maggie";
    //         // price = 30;
    //         System.out.println("Quantity : "+quantity);
            
    //         System.out.println("================================");
            
    //         double total = price*quantity;

    //         System.out.println("product: "+name+ " + " + " price: " +price+ " + " +" Quantity: "+quantity+ " = "+" Total price: "+total);
            

             

    //     }
    //     public static void main(String[] args) {
    //         ShoppingCart sk = new ShoppingCart();

    //         sk.addItem("maggi");
    //         sk.addItem("maggi",30);
    //         sk.addItem("maggi",30,4);

        
    //     }
    // } 

    // ------------------------------------------------------------------------------------

    // Que 2: Area calculator 
    // Area Calculator (Medium)

    // AreaCalculator class banao jisme calculateArea() method 4 baar overload ho:

    // Circle ke liye → calculateArea(double radius)
    // Rectangle ke liye → calculateArea(double length, double breadth)
    // Square ke liye → calculateArea(int side) (note: int vs double se overloading kaise resolve hoti hai, dhyan se dekhna)
    // Triangle ke liye → calculateArea(double base, double height)
    
} 
