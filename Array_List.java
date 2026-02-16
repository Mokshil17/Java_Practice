import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Array_List {
    public static void main(String[] args) {
    List<String> cars = new ArrayList<String>();
    cars.add("BMW");
    cars.add("Ford");
    cars.set(1,"Volvo");
    cars.add(0, "Mazda"); // Insert element at the beginning of the list (0)    
    System.out.println(cars);
    System.out.println(cars.reversed());
    System.out.println(cars.getFirst());
    System.out.println("...");
    Collections.sort(cars, Collections.reverseOrder()); //printing in reverse order

    for (String i : cars) {
      System.out.println(i);
    }
}
}
