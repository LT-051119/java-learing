package a04mytreemapdemo;

import java.util.Comparator;
import java.util.TreeMap;

public class Treemap1 {
    /*
TreeMap集合：基本应用
需求1：
    键：整数表示id
    值：字符串表示商品名称
    要求1：按照id的升序排列

    要求2：按照id的降序排列
*/
    public static void main(String[] args) {
//1.创建集合对象
//Integer Double 默认情况下都是按照升序排列的
//String 按照字母再ASCII码表中对应的数字升序进行排列
//abcdefg ...
        TreeMap<Integer,String>mp=new TreeMap<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        });
        //使用默认put添加没有其他操作，排序默认为升序
        //使用comparator可以自己调节是升序还是降序
        //添加元素
        mp.put(1,"雷碧");
        mp.put(2,"奥利奥");
        mp.put(3,"康帅傅");
        mp.put(4,"九个核桃");
        mp.put(5,"可恰可乐");
        //打印
        System.out.println(mp);
    }
}