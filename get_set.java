 class Human {
    private String name;
    private int age;

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

public class get_set {
    public static void main(String[] args) {
        Human man = new Human();
        man.setName("Rajesh Koli");
        man.setAge(50);
        System.out.println("Name: " + man.getName() + " Age: " + man.getAge());
    }
}
