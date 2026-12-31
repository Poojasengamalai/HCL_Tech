package Optional;

import java.util.Map;
import java.util.Optional;

public class OptionalClass {
    static Map<Integer, String> map1 = Map.of(1, "John", 2, "Kumar");
    public static void main(String[] args) {
        // 1. Using a default value if the box is empty.
        System.out.println(find(1).orElse("Cannot find the User!"));
        System.out.println(find(9).orElse("Cannot find the User!"));

        // 2. do something if there is a value
        find(1).ifPresent(name -> System.out.println("Hi " + name));
        find(9).ifPresent(name -> System.out.println("Hi " + name));

        System.out.println(find(1).map(name -> name.toUpperCase()));  // here map is a method 
        System.out.println(find(8).map(name -> name.toUpperCase()));

        System.out.println(find(1).orElse("Cannot find the User!"));
        System.out.println(find(1).orElseGet(() -> "Cannot find the User!"));
    }
        public static Optional<String> find(int id){
            return Optional.ofNullable(map1.get(id));
        }

        // public static String find(int id){
        //     return map.get(id);
        // }
}
