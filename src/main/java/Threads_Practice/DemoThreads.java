package Threads_Practice;

/*
* Threads are Important
* */

class A extends  Thread{
    public void run(){
        for (int i =0;i<100;i++){
            System.out.println(i+" Hello Threads IN A");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
class B extends Thread{
    public void run(){
        for (int i =0;i<100;i++){
            System.out.println(i+" Hello Threads In -------- B");
        }
    }
}
public class DemoThreads {
    public static void main(String[] args){
        A objA = new A();
        B objB = new B();
        System.out.println();
//        objB.setPriority(Thread.MAX_PRIORITY);
        System.out.println(objA.getPriority());

        objA.start();
        try{
            Thread.sleep(2);
        }catch (InterruptedException e){
            System.out.println(e);
        }
        objB.start();
    }
}
