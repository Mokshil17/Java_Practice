import java.util.*;

class PalindromeChecker {
    public static boolean isPalindrome(String input) {
        boolean flag = true;
        int i = 0;
        int j = input.length() - 1;

        while (i < j) {
            if (input.charAt(i) != input.charAt(j)) {
                flag = false;
                break;
            }
            i++;
            j--;
        }
        return flag;
    }
}

public class pract4 {
    public static void main(String[] args) {
        String longestpal = "";
        Scanner s = new Scanner(System.in);
        String[] inputs = {"banana", "coloc", "pinnip"};
        
        for (int i = 0; i < inputs.length; i++) {
            if (PalindromeChecker.isPalindrome(inputs[i])) {
                if (longestpal.length() < inputs[i].length()) {
                    longestpal = inputs[i];
                }
            }
        }
        
        System.out.println("The longest palindrome is: " + longestpal);
        s.close();
    }
}
