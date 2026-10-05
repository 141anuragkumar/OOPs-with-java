package Polimorphism;

public class RuntimePolymorphism {
    // Q1. Employee Salary System (Easy-Medium)

    // Employee abstract class/normal class banao jisme calculateSalary() method ho. Child classes:

    // Manager → fixed salary + 20% bonus
    // Developer → fixed salary + (number of projects completed × ₹2000)
    // Intern → fixed stipend, koi bonus nahi

    // Main me List<Employee> banao (mix of all 3), loop chalao aur calculateSalary() call karo — dekho kaise har type apna alag calculation deta hai.

    abstract class Employee{
        protected String name;
        protected double baseSalary; 

        Employee(String name, double baseSalary){
            this.name = name;
            this.baseSalary = baseSalary; 
        }
        abstract double calculateSalary();
    }
    // child classes
    class Manager extends Employee{
        Manager(String name, double baseSalary){
            super(name, baseSalary);
        }
        @Override 
        double calculateSalary(){
            return baseSalary + (baseSalary + .20);
        }
    }
    class Developer extends Employee{
        private int projectCompleted;
        Developer(String name, double baseSalary,int projectCompleted){
            super(name,baseSalary);
            this.projectCompleted = projectCompleted;
        } 
        @Override 
        double calculateSalary(){
            return baseSalary + projectCompleted*2000;
        }
    }
    class Intern extends Employee{
        Intern(String name,Double stipend){
            super(name,stipend);

        }
        @Override 
        double calculateSalary(){
            return baseSalary;
        }
    }

}
