package project;

public class Encap_inherit {

    // Que: Problem: Library Membership System 📚
// Ek library hai jisme members register hote hain aur books issue karte hain.
// Requirements:

// ⭐Base Class: Member (Encapsulation)

// Private fields: memberId, name, booksIssued (count), maxBooksAllowed, finePerDay
// Getters/setters — koi bhi field directly access na ho, sirf methods se
// Method: issueBook() → agar booksIssued < maxBooksAllowed hai to count badhao, warna error/message do ("Limit reached")
// Method: returnBook() → count ghatao
// Method: calculateFine(daysLate) → daysLate * finePerDay

// ⭐2. Child Classes: StudentMember, TeacherMember (Inheritance)

// Dono Member ko extend karein
// StudentMember:
// maxBooksAllowed = 3 (constructor me set karo)
// finePerDay = 5
// Extra field: studentClass (jaise "12th", "BCA 2nd year")
// TeacherMember:
// maxBooksAllowed = 10
// finePerDay = 2
// Extra field: subject

// ⭐3.Extra Logic (real-world twist):

// StudentMember me ek extra method: payFine(daysLate) — agar fine >50 hai to message do "Please pay at counter", warna "Fine paid successfully"
// Ek Library class banao:
// List<Member> store kare
// addMember(Member m)
// showAllMembers() (name, booksIssued, maxBooksAllowed print kare)
// issueBookToMember(memberId) — usme se relevant member dhoond ke uska issueBook() call kare
// ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

class member{
    private String memberId;
    private String name;
    private int bookIssued;
    private int maxBooksAllowed;
    private double finePerDay;


    public member(String memberId, String name, int bookIssued, int maxBooksAllowed, double finePerDay){
        this.memberId = memberId;
        this.name = name;
        this.bookIssued = bookIssued;
        this.maxBooksAllowed = maxBooksAllowed;
        this.finePerDay = finePerDay;
        this.bookIssued = 0;
}
//getters
public String getmenberId(){
    return memberId;
}
public String getname(){
    return name;
}
public int getbookIssued(){
    return bookIssued;
}
public int getmaxBooksAllowed(){
    return maxBooksAllowed;
}
public double getfinePerDay(){
    return finePerDay;
}
// setter
public void setname(String name){
    this.name = name;
}
 //  issueBook
   public void issueBook(){
        if(bookIssued < maxBooksAllowed){
        bookIssued++;
        System.out.println("Book successfully booked "+name);
    }
        else{
            System.out.println("Book limit is reached "+name);
        }

    }
 // book return hone par count kam karo
    public void returnBook(){
        if(bookIssued > 0){
            bookIssued--;
            System.out.println("Book returned successfully "+name);
        }
        else{
            System.out.println("No book to return "+name);
        }
    }
 // calculateFine
    public double calculatefine(int daysLate){
        return daysLate * finePerDay;
    }

}
// ---------------------------------------
// child class 1
class StudentMember extends member{
    private String studentClass;

    public StudentMember(String memberId, String name, String studentClass){
        super(memberId, name,3,4);
        this.studentClass = studentClass;
    }
    // getter/setter for studentClass
    public String getStudentClass() {
        return studentClass;
    }
    public String getStudentClass(){
        return studentClass;
    }
    public void setStudentclass(String studentClass){
        this.studentClass=studentClass;
    }

} 

// child class 2
class TeacherMember extends member{

}









}
