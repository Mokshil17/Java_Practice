abstract class Primary{
    abstract public void show();// abstract class cant have objects
}

public class AbstractAnnonymousInnerclass {
    public static void main(String[] args) {
        Primary obj=new Primary() {//creating an annoymous(must be declared at the time of instantiation) inner class
            public void show(){
                System.out.println("Annonymous abstract inner class ");
            }
        };
        obj.show();
    }
}
