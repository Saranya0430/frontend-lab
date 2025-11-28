
class Animal {
    void sound() {
        System.out.println("Animal makes sounds");
    }
}
class Dog extends Animal {
    void sound() {
        System.out.println("Dog Barks");
    }
}
class Cat extends Animal {
    void sound() {
        System.out.println("Cat meows");
    }
}
class Cow extends Animal {
    void sound() {
        System.out.println("Cow  moos");
    }
}

// Main class to demonstrate dynamic binding
public class Domestic {
    public static void main(String[] args) {
        Animal d = new Dog();     
        Animal c = new Cat();     
        Animal co = new Cow();    

        d.sound();  
        c.sound();  
        co.sound(); 
    }
}