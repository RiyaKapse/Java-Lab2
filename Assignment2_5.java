

interface Message {
    void show();
}

// Outer class
class Outer {

    // Inner class
    class Inner {
        void display() {
            System.out.println("This is inner class.");
        }
    }

    // Method to access Inner class
    void accessInner() {
        Inner in = new Inner();  // create inner class object
        in.display();
    }
}


public class Assignment2_5  {
    public static void main(String[] args) {
        // Accessing Inner class via Outer
        Outer outer = new Outer();
        outer.accessInner();

        // Anonymous inner class implementing Message interface
        Message msg = new Message() {
            public void show() {
                System.out.println("This is anonymous class.");
            }
        };
        msg.show();
    }
}
