package a11MythreadSafe3;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Mythread extends Thread{
    static int ticket=0;
    static Lock lock = new ReentrantLock();
    @Override
    public void run() {
        //1.循环
        while (true){
            //上锁
            lock.lock();
            try {
                if (ticket == 100) {
                    break;
                } else {
                    Thread.sleep(10);
                    ticket++;
                    System.out.println(getName() + "卖的第" + ticket + "张票");
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                //有finally前面的代码执行过后都会把锁对象释放
                lock.unlock();
            }
        }
    }
}
