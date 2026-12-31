package LambdaExpression;

import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.function.Predicate;

public class FuncInterTask {
    public static void main(String[] args) {
        Consumer<String> consumer1 = (String name) -> System.out.println("Welcome, " + name + "!");
        Supplier<String> supplier1 = () -> "M.Kumarasamy College of Engineering";
        Function<String, Integer> function1 = (String collegeName) -> collegeName.length();
        Predicate<Integer> predicate1 = (Integer num) -> num % 2 == 0;
        
        String collegeName = supplier1.get();
        System.out.println("College Name: " + collegeName);

        int length = function1.apply(collegeName);
        System.out.println("Length: " + length);

        boolean isEven = predicate1.test(length);
        System.out.println("Is length even? " + isEven);

        consumer1.accept(collegeName);
    }
}

