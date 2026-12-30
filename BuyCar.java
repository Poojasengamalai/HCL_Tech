public class BuyCar {
    public static void main(String[] args) {
        Car c = new Car("BMW", "Black");
        System.out.println(c.getBrandName());
        Car c1 = new Car("Ferrari", "white");
        System.out.println(c1.getBrandName());
        c.Cost();
        System.out.println("Price of the Car is: " + c.price);
        Car c2 = new Car("Lamborgini", "Wine");
        c2.Cost();
        System.out.println("I bought " + c2.getColor() + " color " + c2.getBrandName() + " which costs " + c2.price);
    }
}
