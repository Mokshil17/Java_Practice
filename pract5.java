import java.util.ArrayList;
import java.util.Scanner;

public class pract5 {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner s = new Scanner(System.in);

        int j, total = 0;
        int choice;

        ArrayList<String> trees = new ArrayList<>();
        ArrayList<Integer> count = new ArrayList<>();

        do {
            System.out.println("Enter the operation to be performed: ");
            System.out.println("1) Add a tree 2) Remove a tree 3) Count the number of trees 4) Display the trees 5) Exit");

            choice = s.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter the name of the tree:");
                    trees.add(s.next());
                    System.out.println("Enter the number of trees of this type:");
                    count.add(s.nextInt());
                    break;

                case 2:
                    System.out.println("Enter the name of the tree to be removed:");
                    String data = s.next();
                    int index = trees.indexOf(data);
                    if (index != -1) {
                        count.remove(index);
                        trees.remove(index);
                    } else {
                        System.out.println("Tree not found.");
                    }
                    break;

                case 3:
                    total = 0; // Reset total
                    for (j = 0; j < count.size(); j++) {
                        total += count.get(j);
                    }
                    System.out.println("Total number of trees: " + total);
                    break;

                case 4:
                    System.out.println("Trees: " + trees);
                    break;

                case 5:
                    System.out.println("Exiting the program.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (true);
        // s.close(); // This line is unreachable due to the infinite loop
    }
}
