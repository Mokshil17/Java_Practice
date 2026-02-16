@FunctionalInterface // lambda expressions are only applicable for functionsal interface
interface Noise{
    public void sound();
}

@FunctionalInterface 
interface Meth{
    public int add(int i,int j);
}

public class Functional_Interface {
    public static void main(String[] args) {
        Noise obj = () -> System.out.println("Awooooooooo");
        obj.sound();

        Meth meth=(i,j) ->  i+j;// no need to mention return
        int result=meth.add(5,4);
        System.out.println(result);
    }
}
