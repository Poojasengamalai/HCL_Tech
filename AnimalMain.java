class Animal {
    public void eat(){
        System.out.println("Animals Eat");
    }
}
class Duck extends Animal{
    public void walk(){
        System.out.println("Duck Walks and also swims");
    }
}
class Fish extends Animal{
    public void swim(){
        System.out.println("Fish Swims");
    }
}

public class AnimalMain {
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.eat();
        Fish fish = new Fish();
        fish.eat();
        fish.swim();
    }
}
