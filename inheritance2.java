
//Dynamic Method Dispatch
//Here we are assigning a new obj of an inherited class to the same refernce of super 

class Rohan {
    public void show() {
        System.out.println("Show in R");
    }
}

class Anne extends Rohan {
    public void show() {
        System.out.println("Show in A");
    }
}
class Carol extends Rohan {
    public void show() {
        System.out.println("Show in C");
    }
}

public class inheritance2 {
    public static void main(String[] args) {
        Rohan obj = new Rohan();
        obj.show(); // Output: Show in R

        obj = new Anne();
        obj.show(); // Output: Show in A

        obj = new Carol();
        obj.show(); // Output: Show in C
    }
}