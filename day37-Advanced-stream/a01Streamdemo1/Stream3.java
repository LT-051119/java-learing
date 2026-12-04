package a01Streamdemo1;

import java.util.HashMap;

public class Stream3 {
    public static void main(String[] args) {
        //双列集合      无                                  无法直接使用stream流
        //双列集合中要使用stream流需要先获取key,或者直接获取键值对对象
        HashMap<String,Integer>mp=new HashMap<>();
        mp.put("zhangsan",23);
        mp.put("lisi",24);
        mp.put("wangwu",25);
        mp.put("wangmazi",26);
        //1.先获取key再去使用stream
        mp.keySet().stream().forEach(name->System.out.println(name));
        //2.直接获取键值对的对象再去使用stream流
        mp.entrySet().stream().forEach(name->System.out.println(name));
    }
}
