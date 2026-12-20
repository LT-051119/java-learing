package a10MYthreadSafe2;

public class Thread10 {
    public static void main(String[] args) {
        /*
        需求：
        某电影院目前正在上映国产大片，共有100张票，而它有3窗口进行卖票
         同步方法
         参考同步代码块

         StringBuilder用途不考虑数据安全的时候，单线程
         StringBuffer用途考虑数据安全，多线程
         */
        MyRunnable mr = new MyRunnable();

        Thread t1 = new Thread(mr,"窗口一");
        Thread t2 = new Thread(mr,"窗口二");
        Thread t3 = new Thread(mr,"窗口三");

        t1.start();
        t2.start();
        t3.start();
    }
}
