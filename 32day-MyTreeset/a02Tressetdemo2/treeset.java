package a02Tressetdemo2;

import java.util.TreeSet;
/*
需求：创建TreeSet集合，并添加3个学生对象
学生对象属性：
    姓名，年龄。
要求按照学生的年龄进行排序
同年龄按照姓名字母排列（暂不考虑中文）
同姓名，同年龄认为是同一个人

方式一：
默认的排序规则/自然排序
Student实现Comparable接口，重写里面的抽象方法，再指定比较规则
*/

public class treeset {
    public static void main(String[] args) {
        //创建集合
        TreeSet<Student>ts=new TreeSet<>();
        //添加元素
        ts.add(new Student("zhangsan",23));
        ts.add(new Student("lisi",24));
        ts.add(new Student("wangwu",25));
        //
        System.out.println(ts);
    }
}
