package DateAndTime;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LendMoney {
    public static void main(String[] args) {
        int amount = 100;
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(10);
        LocalDate returnDate = today.plusDays(14);
        // long lateDays = ChronoUnit.DAYS.between(dueDate, returnDate);
        
        // if(lateDays > 0){
        //     amount += (int) ((amount * lateDays * 20) / 100);
        //     System.out.println("Simple Interest: " + amount);
        // }

        // while(lateDays > 0){
        //     amount += (int) (amount * 0.2);
        //     lateDays--;
        // }
        // System.out.println("Compound Interest: " + amount);

        double interestRate = 0.20D;
        int interstApplicableDays = (int)ChronoUnit.DAYS.between(dueDate, returnDate);
        double totalAmount = amount + (interstApplicableDays * interestRate * amount);
        System.out.println(totalAmount);
    }
}