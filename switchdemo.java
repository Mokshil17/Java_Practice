import java.util.*;
public class switchdemo {
    public static void main(String[] args) {
        Scanner s =new Scanner(System.in);
        System.out.println("Enter the day");
        String day=s.next();
        String schedule ="";
        schedule= switch(day){
            case "Tuesday"-> "4pm";
            case "Sunday" -> "rest";
            case "Saturday"-> "8pm";
            default -> "free";
        };
        System.out.println(schedule);
        s.close();
    }
}