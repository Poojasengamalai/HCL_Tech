package DateAndTime;

import java.time.LocalDate;

public class FindDay {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();  // static functions, it is called directly by using classname.method(), no need to create object for this static funcitons
        LocalDate yesterday = today.minusDays(1);
        System.out.println(today.getDayOfWeek());
        System.out.println(yesterday.getDayOfWeek());
        LocalDate prevDate = yesterday.minusMonths(1);
        System.out.println(prevDate.getDayOfWeek());

        System.out.println(LocalDate.now().minusMonths(3).getDayOfWeek());

        int maxNumber = Math.max(10, 20);  // utility functions, it is called using classname.methodname()
        System.out.println(maxNumber);
    }
}
