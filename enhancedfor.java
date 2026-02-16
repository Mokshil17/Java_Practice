import java.util.*;
public class enhancedfor {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] nums = new int[5];

        System.out.println("Enter the numbers:");
        for (int i = 0; i < nums.length; i++) {
            nums[i] = s.nextInt(); // This updates the actual array element
        }

        System.out.println("You entered:");
        for (int n : nums) {
            System.out.println(n); // Enhanced for loop to print values
        }

        s.close();
    }
}
