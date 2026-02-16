
import java.util.Scanner;

class AgeVerificationException extends Exception {
    public AgeVerificationException(String message) {
    super(message);
    }
}

public class pract6_Postlab {
    
    public static void verifyAge(int age, int eligibilty, String task) throws AgeVerificationException {
        if (age < eligibilty) {
            throw new AgeVerificationException("MUST BE " + eligibilty + " years old to " + task + ".");
        } else {
            System.out.println("You are eligible to " + task + ".");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Enter your age: ");
            int age = scanner.nextInt();


            verifyAge(age, 18, "vote");
            verifyAge(age, 16, "drive");
            verifyAge(age, 21, "purchase alcohol");

        } catch (AgeVerificationException awe) {

            System.out.println(awe.getMessage());
        }
        scanner.close();
        }
    }
