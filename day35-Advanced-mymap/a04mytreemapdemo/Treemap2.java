package a04mytreemapdemo;

import java.util.TreeMap;

public class Treemap2 {
    /*
TreeMap集合：基本应用
需求2：
    键：学生对象
    值：籍贯
    要求：按照学生年龄的升序排列，年龄一样按照姓名的字母排列，同姓名年龄视为同一个人。
*/
    public static void main(String[] args) {
        //创建集合
        TreeMap<Student,String>mp=new TreeMap<>();
        //添加元素
        Student s1 = new Student("zhangsan",23);
        Student s2 = new Student("lisi",24);
        Student s3 = new Student("wangwu",25);
        mp.put(s1,"山东");
        mp.put(s2,"河南");
        mp.put(s3,"重庆");

        System.out.println(mp);
    }
}
