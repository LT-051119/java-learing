package a14Waitandnotify;

import java.util.concurrent.ArrayBlockingQueue;

public class Cook extends Thread{
    ArrayBlockingQueue<String>queue;
    public Cook(ArrayBlockingQueue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true){
            try {
                queue.put("制作面条");
                System.out.println("制作一碗面条");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
