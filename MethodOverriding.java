class Animal{
    public void sound(){
        System.out.println("Animal sound");
    }
}

class Dog extends Animal{
    @Override
    public void sound(){
        System.out.println("Dog Barks");
    }
}

class Lion extends Animal{
    @Override
    public void sound(){
        System.out.println("Lion Roars");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sound();
        Animal lion = new Lion();
        lion.sound();
    }
}
