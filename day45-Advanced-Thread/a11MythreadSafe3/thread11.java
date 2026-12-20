package a11MythreadSafe3;
//lock
public class thread11 {
    public static void main(String[] args) {
        /*
        需求：
        某电影院目前正在上映国产大片，共有100张票，而它有3窗口进行卖票
        Lock锁的实现
         */
        Mythread t1 = new Mythread();
        Mythread t2 = new Mythread();
        Mythread t3 = new Mythread();

        t1.setName("窗口一");
        t2.setName("窗口二");
        t3.setName("窗口三");

        t1.start();
        t2.start();
        t3.start();
    }
}
