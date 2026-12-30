public class Car {
    String brand;
    String color;
    long price;

    public void Cost(){
        price = 10000000;
    }

    Car(String brand, String color){
        this.brand = brand;
        this.color = color;
    }

    public String getBrandName(){
        return brand;
    }
    public String getColor(){
        return color;
    }
}
