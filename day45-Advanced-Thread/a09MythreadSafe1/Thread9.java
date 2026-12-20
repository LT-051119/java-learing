package a09MythreadSafe1;

public class Thread9 {
    public static void main(String[] args) {
        /*
        需求：
        某电影院目前正在上映国产大片，共有100张票，而它有3窗口进行卖票
         同步代码块
         */


        mythread t1 = new mythread();
        mythread t2 = new mythread();
        mythread t3 = new mythread();

        t1.setName("窗口一");
        t2.setName("窗口二");
        t3.setName("窗口三");

        t1.start();
        t2.start();
        t3.start();
    }
}
