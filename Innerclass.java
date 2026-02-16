class Outer{
    private int d=10;

    protected void show(){
        System.out.println("Printing in outer class");
    }
    class Inner{
        public void show(){
            System.out.println("printing in inner class "+d);//just to show that it can access private variables
        }
    }
    static class Inner2{
        public void show(){
            System.out.println("printing in inner2 class");
        }
    }

}

public class Innerclass {
    public static void main(String[] args) {
        Outer obj=new Outer();
        obj.show();

        Outer.Inner obj2=obj.new Inner();//use obj.classname for non-static classes
        obj2.show();

        Outer.Inner2 obj3=new Outer.Inner2();// use class.classname for static classes
        obj3.show();
    }
}
