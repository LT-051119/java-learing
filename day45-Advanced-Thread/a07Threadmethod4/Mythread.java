package a07Threadmethod4;

public class Mythread extends Thread{
    @Override
    public void run() {
        for (int i = 1; i <= 50; i++) {
            System.out.println(getName()+"@"+i);
            //礼让线程,让出此次的线程
            Thread.yield();
        }
    }
}
