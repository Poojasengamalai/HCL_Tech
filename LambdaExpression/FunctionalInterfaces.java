package LambdaExpression;

import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.function.Predicate;

public class FunctionalInterfaces {
    public static void main(String[] args) {
        Consumer<String> consumer = (String message) -> {System.out.println(message);};
        Supplier<String> supplier = () -> "Java";
        Function<String, String> function = (String word) -> word.toUpperCase();
        Predicate<String> predicate = (String word) -> word.startsWith("J");

        String name = supplier.get();

        if(predicate.test(name)) {
            consumer.accept(function.apply(name));
        }

        // consumer.accept(name);
        // String name = supplier.get();
        // String anotherValue = function.apply(name);
        // predicate.test(anotherValue);

    }
}
