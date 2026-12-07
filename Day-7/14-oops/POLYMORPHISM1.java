// 5. POLYMORPHISM - METHOD OVERRIDING
class Animal {
    void sound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog Bark");
    }
}

public class POLYMORPHISM1 {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();
    }
}
