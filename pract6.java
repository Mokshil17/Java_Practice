import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Payfine extends Exception {
    Payfine() {
    }

    Payfine(int data) {
        System.out.println("Fine is $: " + data * 10);
    }
}

public class pract6 {
    public static void main(String[] args) {
        int x = 0;
        LocalDate D1 = LocalDate.of(2024, 9, 4);
        LocalDate D2 = LocalDate.of(2024, 10, 12);

        long daysBetween = ChronoUnit.DAYS.between(D1, D2);
        System.out.println("Days between: " + daysBetween);

        if (D1.getMonth() == D2.getMonth()) {
            x = (int) daysBetween;
            System.out.println(x);
        } else {
            x = (int) daysBetween;
            System.out.println(x);
        }

        try {
            if (x > 7)
                throw new Payfine(x - 7);
            else
                System.out.println("Fees not applicable");
        } catch (Payfine p) {
            // Exception handling logic can be added here if needed
        }
    }
}
