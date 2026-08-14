class Animal1
{
    String color = "Brown";

    void eat() {
        System.out.println("Animal is eating");

    }
}

class Dog extends Animal1 {
    void bark() {
        System.out.println(" Dog is barking");
    }
}

public class Animal {
    public static void main(String[] args)
    {
        Dog d= new Dog() ;
        System.out.println("Color:" + d.color);
        d.eat();
        d.bark();
    }
}