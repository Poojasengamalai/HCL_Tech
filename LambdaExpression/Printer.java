package LambdaExpression;
public interface Printer {
    void print(String message);

    default void printAgain(String message){
        System.out.println(message);   // replacing this functional method with lambda expression
    }
}
