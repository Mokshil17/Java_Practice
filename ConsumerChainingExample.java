import java.util.function.Consumer;

public class ConsumerChainingExample {
    public static void main(String[] args) {
        // Define two Consumers
        Consumer<String> printConsumer = s -> System.out.println("Print: " + s);
        Consumer<String> lengthConsumer = s -> System.out.println("Length: " + s.length());

        // Chain the Consumers
        Consumer<String> combinedConsumer = printConsumer.andThen(lengthConsumer);

        // Use the combined Consumer
        combinedConsumer.accept("Functional Interfaces");
    }
}
