public class outerClassAnonymous{
    public static void main(String[] args){
        MyInterface obj = new MyInterface(){
        public void display(){
            System.out.println("Anonymous inner class");
        }
    };
    obj.display();
    }
}
interface MyInterface{
void display();
}