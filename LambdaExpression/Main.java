package LambdaExpression;
import java.util.*;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        // List<Integer> list1 = List.of(10, 20, 30);

        // // for(Integer number : list1){
        // //     System.out.println(number);
        // // }  
        
        // // whole foreach loop is replaced with the lambda function
        // list1.forEach((Integer number) -> {System.out.print(number + " ");});

        // Consumer<Integer> c = number -> {System.out.println(number);};
        // c.accept(40);
        
        // list1.forEach(c);


        List<String> list = List.of("John", "Alice");
        // two functions to link using andThen()

        Consumer<String> printExact = word -> System.out.println(word);
        Consumer<String> printUpperCase = word -> System.out.println(word.toUpperCase());

        list.forEach(printUpperCase.andThen(printExact));
    }
}
