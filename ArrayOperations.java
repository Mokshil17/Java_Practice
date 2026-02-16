public class ArrayOperations {
    private int[] array; // Encapsulated field to store the array

    // Constructor 1: Initialize with a specified size (default values will be 0)
    public ArrayOperations(int size) {
        this.array = new int[size];
    }

    // Constructor 2: Initialize with an existing array
    public ArrayOperations(int[] array) {
        this.array = array;
    }

    // Method to set an element (Demonstrating encapsulation with a setter)
    public void setElement(int index, int value) {
        if (index >= 0 && index < this.array.length) {
            this.array[index] = value;
        } else {
            System.out.println("Index out of bounds!");
        }
    }

    // Method to calculate the average
    public double calculateAverage() {
        int sum = 0;
        for (int value : this.array) {
            sum += value;
        }
        return (double) sum / this.array.length;
    }

    // Method to find the minimum value
    public int findMin() {
    if (this.array.length == 0) {
        throw new IllegalStateException("Array is empty. Cannot find minimum value.");
    }
    int min = this.array[0];
    for (int value : this.array) {
        if (value < min) {
            min = value;
        }
    }
    return min;
}

// Method to find the maximum value
public int findMax() {
    if (this.array.length == 0) {
        throw new IllegalStateException("Array is empty. Cannot find maximum value.");
    }
    int max = this.array[0];
    for (int value : this.array) {
        if (value > max) {
            max = value;
        }
    }
    return max;
}


    // Method overloading: print array elements in two different ways
    public void printArray() {
        for (int value : this.array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    public void printArray(String prefix) {
        System.out.print(prefix + ": ");
        for (int value : this.array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Using Constructor 1
        ArrayOperations arr1 = new ArrayOperations(5);
        arr1.setElement(0, 10);
        arr1.setElement(1, 20);
        arr1.setElement(2, 30);
        arr1.setElement(3, 40);
        arr1.setElement(4, 50);
        arr1.printArray("Array 1");

        // Using Constructor 2
        int[] existingArray = { 5, 15, 25, 35, 45 };
        ArrayOperations arr2 = new ArrayOperations(existingArray);
        arr2.printArray("Array 2");

        // Demonstrating the methods
        System.out.println("Average of Array 1: " + arr1.calculateAverage());
        System.out.println("Min of Array 1: " + arr1.findMin());
        System.out.println("Max of Array 1: " + arr1.findMax());

        System.out.println("Average of Array 2: " + arr2.calculateAverage());
        System.out.println("Min of Array 2: " + arr2.findMin());
        System.out.println("Max of Array 2: " + arr2.findMax());
    }
}
