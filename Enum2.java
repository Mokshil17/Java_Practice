enum Season {
    WINTER("Cold Season"),
    SPRING("Pleasant Season"),
    SUMMER("Hot Season"),
    FALL("Cool Season");

    private String description;

    // Constructor
    Season(String description) {
        this.description = description;
    }


    public String getDescription() {
        return description;
    }
}

public class Enum2 {
    public static void main(String[] args) {
        for (Season season : Season.values()) {
            System.out.println(season + ": " + season.getDescription());
        }
    }
}
