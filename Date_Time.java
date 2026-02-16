import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Date_Time{
    public static void main(String[] args) {
        LocalDate date=LocalDate.now();
        LocalDate day=LocalDate.of(2024, 12, 6);
        System.out.println(day);
        System.out.println(date);

        LocalTime time=LocalTime.now();
        System.out.println(time);

        LocalDateTime Date_Time=LocalDateTime.now();
        System.out.println(Date_Time);

        DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("E, MMM dd yyyy");
        DateTimeFormatter formatobj=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String newDate=myFormatObj.format(Date_Time);
        String newDate2=formatobj.format(Date_Time);
        System.out.println(newDate);
        System.out.println(newDate2);
    }
}