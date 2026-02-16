import java.util.HashMap;

public class Hash_Map {
    public static void main(String[] args) {
    HashMap<String, String> capitalCities = new HashMap<String, String>();
    capitalCities.put("England", "London");
    capitalCities.put("Germany", "Berlin");
    capitalCities.put("Norway", "Oslo");
    capitalCities.put("USA", "Washington DC");

    System.out.println(capitalCities.get("England"));
    capitalCities.remove("England");

    for(String i: capitalCities.keySet()){
        System.out.println(i+" "+capitalCities.get(i));
    }

    // Create a HashMap object called people
    HashMap<String, Integer> people = new HashMap<String, Integer>();

    // Add keys and values (Name, Age)
    people.put("John", 32);
    people.put("Steve", 30);
    people.put("Angie", 33);
    
    for (String i : people.keySet()) {
      System.out.println("key: " + i +";"+ " value: " + people.get(i));
    }

    }
}