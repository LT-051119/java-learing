package a05Threadmethod2;

public class Thread5 {
    public static void main(String[] args) {
        /*
    setPriority(int newPriority)        设置线程的优先级
    final int getPriority()             获取线程的优先级
*/

//创建线程要执行的参数对象
        MyRunnable mr = new MyRunnable();
//创建线程对象
        Thread t1 = new Thread(mr, "飞机");
        Thread t2 = new Thread(mr, "坦克");
        //给线程对象加上优先级[1，10]，不设这个参数则是默认值5.这个优先级是大概率优先
        t1.setPriority(1);
        t2.setPriority(10);

        t1.start();
        t2.start();

    }
}
