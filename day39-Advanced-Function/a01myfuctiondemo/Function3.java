package a01myfuctiondemo;

import java.util.ArrayList;
import java.util.Collections;

public class Function3 {
    public static void main(String[] args) {
        /*
方法引用（引用成员方法）
格式
    其他类：其他类对象::方法名
    本类： this::方法名（引用处不能是静态方法）
    父类： super::方法名
需求：
集合中有一些名字，按照要求过滤数据
数据： "张无忌","周芷若","赵敏","张强","张三丰"
要求：只要以张开头，而且名字是3个字的
*/
        //1.创建一个集合
        ArrayList<String>list=new ArrayList<>();
        Collections.addAll(list,"张无忌","周芷若","赵敏","张强","张三丰");
        //2.要求：只要以张开头，而且名字是3个字的
        //list.stream().filter(s -> s.startsWith("张") && s.length()==3).forEach(s -> System.out.println(s));
        //改为方法引用
        //其他类：其他类对象::方法名
        list.stream().filter(new edg()::test).forEach(s -> System.out.println(s));
    }
}
