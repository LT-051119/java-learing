package a07Threadmethod4;

public class Thread7 {
    public static void main(String[] args) {
        /*
    public static void yield()    出让线程/礼让线程。尽可能去平均每一次线程的输出
*/

        Mythread t1 = new Mythread();
        Mythread t2 = new Mythread();

        t1.setName("飞机");
        t2.setName("坦克");

        t1.start();
        t2.start();

    }
}
