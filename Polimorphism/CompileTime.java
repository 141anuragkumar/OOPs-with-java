package Polimorphism;

import java.lang.*;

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

    // static class AreaCalculator{
    //     // circle  pi*r*r
    //     double calculateArea(double radius){
    //         double area = Math.PI * radius * radius; 
    //         System.out.println("Area of circle : "+area);
    //         return radius;
    //     }
    //     // Rectanagle length * height
    //     double calculateArea(double length, double breadth){
    //         double area = length * breadth;
    //         System.out.println("Area of Reactangle :"+area);
    //         return area; 
            
    //     }
    //     // Square  side*side
    //     int calculateArea(int side){
    //         int area = side * side;
    //         System.out.println("Area of Square :"+area);
    //         return area;
    //     }
    //     // Traingle 1/2 * height*base
    //     double calculateArea(int base, int height){
    //         double area = (1 * base * height)/2;
    //         System.out.println("Area of Traingle :"+area);
    //         return area;
    //     }

    //     public static void main(String[] args) {
    //         AreaCalculator ac = new AreaCalculator();

    //         ac.calculateArea(2.0);
    //         ac.calculateArea(3.0,1.0);
    //         ac.calculateArea(3);
    //         ac.calculateArea(2,3);
    //     }

    // }

    // ---------------------------------------------------------------------------------------------------------- 


// Q3. Food Order System (Real-world, thoda hard)

// Restaurant class banao jisme placeOrder() overload ho:

// placeOrder(String dishName)
// placeOrder(String dishName, int quantity)
// placeOrder(String dishName, int quantity, boolean isDelivery) — agar isDelivery = true hai to ₹40 extra delivery charge add karo total me

    // static class Restaurant{
    //     void placeOrder(String dishName){
    //         System.out.println("pizza         : "+dishName);

    //     }
    //     void placeOrder(String dishName, int quantity){
    //         System.out.println("Dish quantity : "+quantity);

    //     }
    //     void placeOrder(String dishName, int quantity, boolean isDelivery){
    //         System.out.println("Status        : "+isDelivery);
    //     }
    //     void placeOrder(String dishName, int quantity, boolean isDelivery,int price, double totalPrice ){
    //         double total = quantity*totalPrice;
    //         System.out.println("Total price : "+total);
    //     }
    //     void placeOrder(String dishName, int quantity, boolean isDelivery, double totalPrice ){
    //         double total = quantity*totalPrice;
    //         System.out.println("Total price  : "+total);
    //     }
    //     public static void main(String[] args) {
    //         Restaurant res = new Restaurant();

    //         System.out.println("==============================");
    //         res.placeOrder("Tamato + capiscum pizza");
    //         res.placeOrder("Tamato + capiscum pizza",5);
    //         res.placeOrder("Tamato + capiscum pizza",5,true);
    //         res.placeOrder("Tamato + capiscum pizza",5,true,250);
            
    //     }

    // }



    
















} 
