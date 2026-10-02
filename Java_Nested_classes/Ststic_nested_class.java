package Java_Nested_classes;

import Java_Nested_classes.Ststic_nested_class.Student.Address;

public class Ststic_nested_class {
    
    // Static nested class tab use karo jab wo class sirf apni Outer class ke context
    //  me hi matlab rakhti ho, aur usko Outer class ke kisi specific object se judne ki
    //  zarurat na ho. 

// isko use karne ke liye Outer class ka object banane ki zarurat nahi padti: 

//  class outer{
//     static class inner{
//         void chai(){
//             System.out.println("The tea is ready.");
//         }
//     }
    
//  } 
//  public static void main(String[] args) {
//         outer.inner obj = new outer.inner();

//         obj.chai();
//     }
// }

// --------------------------------------
// Q1. Student Report Card (Easy — "helper data" pattern)
    // Student class banao jisme name aur rollNumber ho. Iske andar ek static nested class Address banao jisme city, state, pincode ho.
    // Student ke paas ek Address type ka field ho
    // Main me Student.Address ka object independently banao (bina Student ka object banaye), phir usko Student object ko assign karo
    // Socho: Address ko static nested kyu rakha — kya ye kabhi Student se alag, independently matlab rakhta hai?
    static class Student{
        String name;
        int roll_no;
        Address address;
        Student(String name, int roll_no, Address address){
            this.name = name;
            this.roll_no = roll_no;
            this.address = address;

        }
        // @Override //if want to print putput in single line
        // public String toString(){
        //     return "Name: " + name + ", Roll No: " + roll_no +
        //         ", City: " + address.city + ", State: " + address.state + ", Pin Code: " + address.pin_code;
        // }
        static class Address{
            String city;
            String state;
            int pin_code;
            Address(String city, String state, int pin_code){
                this.city = city;
                this.state = state;
                this.pin_code = pin_code;
            }
        }
    }
    public static void main(String[] args) {
        Student.Address adrs = new Student.Address("Greater noida","Uttar pradesh",201310);
        Student stu = new Student("Anurag kumar",23665185,adrs);
        System.out.print(stu);

    }
// ------------------------------------------------------------------------------------------ 
// Q2. Linked List with Node (Medium — sabse classic real-world use)
// Apna khud ka simple Singly Linked List banao:
// MyLinkedList class banao jisme ek static nested class Node ho (fields: int data, Node next)
// Methods: addNode(int data) (end me add kare), printList() (sab nodes print kare)
// Dhyan do: Node ko static nested banane ki wajah ye hai ki Node ko kabhi MyLinkedList ke kisi specific object ke outer fields ki zarurat nahi padti — ye bilkul standalone data structure hai.









}