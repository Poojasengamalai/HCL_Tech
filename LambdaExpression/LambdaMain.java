package LambdaExpression;
public class LambdaMain {
    public static void main(String[] args){
        greet((String message) -> System.out.println(message));
        greet(message -> System.out.println(message));
    }
    static void greet(Printer printer){
        printer.print("Hell0 World!");
    }
}
