import java.util.Iterator;
import java.util.Vector;

public class PracticeVectors {
    public static void main(String[] args) {
        Vector<String> monkeys=new Vector<>();
        monkeys.add("Chimpanzee");
        monkeys.add("Gorilla");

        monkeys.add(0,"Chimps");// using index
        //monkeys.addAll can be used to add all items from another vector

        System.out.println(monkeys.get(0));//uses an index
        Iterator<String> iter=monkeys.iterator();
        while(iter.hasNext()){
            System.out.println(iter.next()+",");
        }
        monkeys.remove("Gorilla");// you can also use index here
        monkeys.clear();
        System.out.println(monkeys);
    }
}
