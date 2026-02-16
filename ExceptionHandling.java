class MyException extends Exception {
    public MyException(String string) {
        super(string);
    }
}

public class ExceptionHandling {
    public static void main(String[] args) {
        int i = 20;
        int j = 0;
        try {
            if (j == 0) {
                throw new MyException("Invalid input: Division by zero is not allowed.");
            }
            int result = i / j; // This line will only execute if j is not zero
            System.out.println("Result: " + result);
        } catch (MyException e) {
            System.out.println(e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General Exception: " + e.getMessage());
        } finally {
            System.out.println("bye");
        }
    }
}
