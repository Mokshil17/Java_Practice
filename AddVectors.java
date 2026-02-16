import java.util.*;

public class AddVectors {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        Vector<Integer> num1 = new Vector<>();
        System.out.println("Enter the first number:");
        num1.add(s.nextInt());

        Vector<Integer> num2 = new Vector<>();
        System.out.println("Enter the numbers:");
        num2.add(s.nextInt());
        num2.add(s.nextInt());

        // Ensure both vectors have the same size for addition
        int minSize = Math.min(num1.size(), num2.size());
        int[] result = new int[minSize];

        for (int i = 0; i < minSize; i++) {
            result[i] = num1.get(i) + num2.get(i);
        }
        
        // Print each result individually
        for (int i = 0; i < result.length; i++) {
            System.out.println("Result " + (i + 1) + ": " + result[i]);
        }

        s.close();
    }
}

