package Object_class_9;

import java.util.Objects;

import Introduction1.Student;
import Revision.statics;

public class Core_methods {
    // There are manly four core memthods 
    // - toString()
    // - equals() 
    // - hashCode() 
    // - getClass
// --------------------------------------------------------- 

// 1: toString(); 

// static public class Student{
//     String name;
//     int age;

//     @Override 
//     public String toString(){
//         return (name +" , "+age);
//     }

// }
// public static void main(String[] args) {
//     Student s1 = new Student();
//     s1.name = "Anurag";
//     s1.age = 20;

//     System.out.println(s1);
// }

// ===============================================

// 2: equals()    - for comparison use, return true/false
    // static class Student{
    //     String name;
    //     int age;
    //     @Override 
    //     public String toString(){
    //         return (name +","+age);
    //     }
    //     @Override 
    //     public boolean equals(Object obj){

    //         if(this == obj) return true;
    //         if(obj == null){
    //             return false;
    //         }
    //         if(obj.getClass() != this.getClass()){
    //             return false;
    //         }
    //         Student s = (Student) obj;
    //         return (this.name == s.name && this.age == s.age);
    //     }
    // }
    // public static void main(String[] args) {
    //     Student s1 = new Student();
    //     s1.name = "Anurag";
    //     s1.age = 20;

    //     Student s = new Student();
    //     s.name = "Anurag";
    //     s.age = 20;
    //     System.out.println(s1.equals(s));

    // }

    // ================================================================== 
    // 3: hashCode()

//     static class Student extends Object {
//         String name;
//         int age;
    
//     @Override 
//     public String toString(){
//         return (name+","+age);
//     }
//     @Override 
//     public boolean equals(Object obj){
//         if(this==obj){
//             return true;
//         }
//         if(obj == null){
//             return false;
//         }
//         if(obj.getClass() != this.getClass()){
//             return false;
//         }
//         Student s = (Student) obj;
//         return (this.name == s.name && this.age == s.age);
//     }
//     @Override 
//     public int hashCode(){
//         return Objects.hash(name,age);
//     }

// }
// public static void main(String[] args) {
//     Student s1 = new Student();
//     s1.name = "Anurag";
//     s1.age = 20;

//     Student s2 = new Student();
//     s2.name = "Anurag";
//     s2.age = 20;

//     // System.out.println(s1.equals(s2));
//     System.out.println(s1.hashCode() == s2.hashCode());
// }

// ========================================================================= 
// 4: getClass() 
// public static void main(String[] args) {
//     Student s = new Student();
//     Btech b =  new Btech();
 
//     // getClass() return runtime clas of an object
//     System.out.println(s.getClass().getName());
//     System.out.println(b.getClass().getName());
// }

// ================================================ 
//  5: instance()  
    public static void main(String[] args) {
    Student s = new Student();
    Btech b =  new Btech();

    // this instanceof operator check if an object is instance of a class or any of its subclass 
    System.out.println(s instanceof Student);
    System.out.println(b instanceof Btech);
    
}








}


