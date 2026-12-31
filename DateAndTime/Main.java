package DateAndTime;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println(today.minusDays(1)); // for yesterday's date
        System.out.println(today); // for today's date
        System.out.println(today.plusDays(1));  // for tomorrow's date
        
        System.out.println(today.getDayOfWeek()); // for today's day
        System.out.println(today.getDayOfMonth()); // for what day of the month is.. ex: 31'st day of the month
        System.out.println(today.getDayOfYear()); // for what day of the year today is... ex: 365'th day of the year

        // to find the day of the date in previous or past
        LocalDate myBirthday = LocalDate.of(2006, 01, 27);
        System.out.println(myBirthday);  // prints the date 
        System.out.println(myBirthday.getDayOfWeek());  // will say which day it is on that date 
        
        // to find the diff of any dates or younger or elder
        LocalDate myFriendBithday = LocalDate.of(2005, 03, 24);
        System.out.println(myBirthday.isAfter(myFriendBithday));  
        System.out.println(ChronoUnit.DAYS.between(myFriendBithday, myBirthday));
    }
}