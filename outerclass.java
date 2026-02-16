
    public class outerclass {
        public void displayNumbers(int limit) {
            // Local Inner Class defined inside the method
            class NumberPrinter {
                public void printNumbers() {
                    for (int i = 1; i <= limit; i++) {
                        System.out.println("Number: " + i);
                    }
                }
            }
            // Creating an instance of the local inner class and invoking its method
            NumberPrinter printer = new NumberPrinter();
            printer.printNumbers();
        }
    
        public static void main(String[] args) {
            
            outerclass outer = new outerclass();
            outer.displayNumbers(5);
        }
    }