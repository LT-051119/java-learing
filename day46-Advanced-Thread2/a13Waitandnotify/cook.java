package a13Waitandnotify;
/*
 * 1. 循环
 * 2. 同步代码块
 * 3. 判断共享数据是否到了末尾（到了末尾）
 * 4. 判断共享数据是否到了末尾（没有到末尾，执行核心逻辑）
 * */

public class cook extends Thread{
    @Override
    public void run() {
        //1.循环
        while (true){
            //2.同步代码块
            synchronized (Desk.Lock){
                //3.判断桌面上还有面条吗？桌面上有面条就等待
                if (Desk.count==0) {
                    break;
                }
                while (Desk.foodFlag == 1) {
                    try {
                        Desk.Lock.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                    //桌面上没有面条，就开始制作
                    System.out.println("制作了一碗面条");
                    //修改桌面上的状态
                    Desk.foodFlag=1;
                    //叫醒消费者
                    Desk.Lock.notifyAll();
                }
            }
    }
}

