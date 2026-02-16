class nos1 extends Thread{
    public void run(){
        for(int i=0;i<100;i++){
            System.out.println(i);
        }
    }
}

class nos2 extends Thread{
    public void run(){
        for(int i=100;i<200;i++){
            System.out.println(i);
        }
    }
}


public class Threads{
    public static void main(String[] args) throws InterruptedException {
        nos1 x=new nos1();
        //nos1 z =new nos1();//every child thread should be a new object and not necessarily a new class
        nos2 y=new nos2();
        x.start();
        //x.join();//basically it waits for x to complete its work and join back
        // it throws an exception so tackle it with a try and catch block or a throws

        //do{
        //}while(x.isAlive());//another method in place of join

        y.start();
        //y.join();//basically it waits for x to complete its work and join back
    }
}