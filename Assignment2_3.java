
// Base class
class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Derived class Dog
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Derived class Cat
class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}


public class Assignment2_3 {
    public static void main(String[] args) {
        

        Animal a; 
        a = new Dog(); 
        a.sound();      

        a = new Cat();  
        a.sound();      
    }
}
