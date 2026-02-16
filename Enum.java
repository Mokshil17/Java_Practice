enum Status{
    Running,Failed,Pending,Success;
}

public class Enum {
    public static void main(String[] args) {
        Status s=Status.Running;
        System.out.println(s.getClass().getSuperclass());//gets and shows that enum extends Enum Class

        Status[] ss=Status.values();// gets all the enum constants and returns an array
        for(Status p:ss)
        System.out.println(p+" : "+p.ordinal());// ordinal gets the index value

        switch(s){
                    case Success-> System.out.println("Success");

                    case Failed-> System.out.println("Failed");

                    case Running-> System.out.println("Running");

                    default-> System.out.println("Pending");
        }
    }
}