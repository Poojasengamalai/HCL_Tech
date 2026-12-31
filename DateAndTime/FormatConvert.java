package DateAndTime;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FormatConvert {
    public static void main(String[] args) {
        DateTimeFormatter indianFormatter = DateTimeFormatter.ofPattern("dd/MM/yyy");
        LocalDate isoDate = LocalDate.parse("27/01/2006", indianFormatter);
        System.out.println(isoDate);

        System.out.println(isoDate.format(indianFormatter));
    }
}
