package Revision;

public class Encapsulat {
    
    // new class name student

    static class Student{
        private String name;
        private int age;
        private String college;

        Student(String name, int age, String college){
            this.name = name;
            this.age = age;
            this.college = college;
        }

    // getter/setter function

    public void setname(String name){
        this.name = name;
    }
    public String getname(){
        return name;
    }

    public void setage(int age){
        this.age = age;
    }
    public int getage(){
        return age;
    }

    public void setcollege(String college){
        this.college = college;
    }
    public String getcollege(){
        return college;
    }
 
}
    public static void main(String[] args) {
        Student st = new Student("Anurag",20,"Greater noida college");

        st.setname("Anurag kumar");
        st.setage(21);
        st.setcollege("Gn group");

        System.out.println(st.getname());
        System.out.println(st.getage());
        System.out.println(st.getcollege());
    }

}
