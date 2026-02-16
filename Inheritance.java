class A{
    public A(){        //by default every class extends class Object 
        System.out.println("Default constructor of A");
    }
    public A(int n){
        System.out.println("Parameterized constructor of A");
    }
}
class B extends A{
    public B(){
        super();  //Is there by default in every constructor
        System.out.println("Default constructor of B");
    }
    public B(int n){
        this();
        System.out.println("Parameterized constructor of B");
    }
    public void print(){
        System.out.println("Hi");
    }
}
public class Inheritance {
    public static void main(String[] args) {
        B x=new B(5);
        x.print();
    }
}
