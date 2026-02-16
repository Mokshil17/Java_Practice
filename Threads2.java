class Counter{
    int count;
    public synchronized void increment(){//use this keyword to get consistent results
        count++;
    }
}

public class Threads2 {
    public static void main(String[] args) {
        Counter c=new Counter();
        Runnable ob1= () ->{
            for(int i=0;i<1000;i++){
                c.increment();
            }
        };
        Runnable ob2= () ->{
            for(int i=0;i<1000;i++){
                c.increment();
            }
        };
        Thread T1=new Thread(ob1);
        Thread T2=new Thread(ob2);
        T1.start();
        T2.start();

        try {
            T1.join();
            T2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(c.count);
    }
}
