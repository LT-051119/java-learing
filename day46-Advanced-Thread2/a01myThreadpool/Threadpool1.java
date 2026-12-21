package a01myThreadpool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Threadpool1 {
    /*
public static ExecutorService newCachedThreadPool()        创建一个没有上限的线程池
public static ExecutorService newFixedThreadPool (int nThreads) 创建有上限的线程池
*/
    public static void main(String[] args) {
        /*
        ExecutorService pool = Executors.newCachedThreadPool();
         */
        ExecutorService pool1 = Executors.newFixedThreadPool(3);
        //提交任务
        pool1.submit(new MyRunnable());
        pool1.submit(new MyRunnable());
        pool1.submit(new MyRunnable());
        //创造多的线程也不会报错，或者多一个线程来执行任务
        pool1.submit(new MyRunnable());
        //结束线程池

        pool1.shutdown();

    }
}
