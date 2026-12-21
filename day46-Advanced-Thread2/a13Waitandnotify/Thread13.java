package a13Waitandnotify;

public class Thread13 {
    public static void main(String[] args) {
        Foodie f = new Foodie();
        cook c = new cook();

        f.setName("吃货");
        c.setName("厨师");

        f.start();
        c.start();
    }
}
