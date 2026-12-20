package a10MYthreadSafe2;

public class MyRunnable implements Runnable {
    //由于使用的对象是MYRunnable,只有一个对象就不需要使用static方法去强调共享
    int ticket = 0;//0-99
    @Override
    public void run() {
        //1.循环
        while (true){
            if (method()){break;}
        }
    }
    //2.上锁
    public synchronized boolean method(){
                //3.判断条件是否结束
                if (ticket ==100) {
                    return true;
                    //4.条件没有结束则继续运行线程
                } else {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    ticket++;
                    System.out.println(Thread.currentThread().getName() + "正在卖第" + ticket + "张票");
                }
    return false;
    }
}