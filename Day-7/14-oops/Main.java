// 1. CLASS & OBJECT
class Student {
    String name;
    void display() {
        System.out.println("Name: " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Vasu";
        s1.display();
    }
}