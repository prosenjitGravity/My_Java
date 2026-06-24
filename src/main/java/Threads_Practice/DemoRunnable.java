package Threads_Practice;

class AA implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("HI");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class BB implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hello");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class DemoRunnable {
    public static void main(String[] args) {

//        Runnable objAA = new AA();
        Runnable objAA = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("HI");
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
        Runnable objBB = new BB();
        Thread thread1 = new Thread(objAA);
        Thread thread2 = new Thread(objBB);


        thread1.start();
        thread2.start();
    }
}
/*
* Mutation Concept
*
* */