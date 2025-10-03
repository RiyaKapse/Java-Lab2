
// Interface Printable
interface Printable {
    void printDetails(); 
}

// Interface Showable
interface Showable {
    void showInfo(); 
}

// Student class implementing both interfaces
class Student implements Printable, Showable {
    String name;
    int roll;
    double marks;

    
    Student(String name, int roll, double marks) {
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }

    // Implementing Printable method
    
    public void printDetails() {
        System.out.println("Printing Student Details...");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll);
        System.out.println("Marks: " + marks);
    }

    // Implementing Showable method
    
    public void showInfo() {
        System.out.println("Showing Student Information...");
    }
}


public class Assignment2_2 {
    public static void main(String[] args) {
       
        Student student = new Student("Ritika", 10, 95.5);

        
        student.printDetails();
        student.showInfo();
    }
}

