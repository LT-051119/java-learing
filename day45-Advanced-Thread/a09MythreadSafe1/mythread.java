package a09MythreadSafe1;

public class mythread extends Thread{
    //问题1.设置为静态，让三个对象都是共享，就不会出现卖票会重复
    static int ticket=0;//0-99

    @Override
    public void run() {
        while (true){
            //问题二：锁，同步代码块，第一个线程进去执行完毕下一个线程才能进来
            synchronized (mythread.class){
                if(ticket<100){
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    ticket++;
                    System.out.println(getName()+"正在卖第"+ticket+"张票");
                }else {
                    break;
                }
            }
        }
    }
}
