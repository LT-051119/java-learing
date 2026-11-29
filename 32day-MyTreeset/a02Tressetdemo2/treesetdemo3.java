package a02Tressetdemo2;

import java.util.TreeSet;
/* 需求：创建4个学生对象
属性：(姓名，年龄，语文成绩，数学成绩，英语成绩)，
按照总分从高到低输出到控制台
如果总分一样，按照语文成绩排
如果语文一样，按照数学成绩排
如果数学成绩一样，按照英语成绩排
如果英文成绩一样，按照年龄排
如果年龄一样，按照姓名的字母顺序排
如果都一样，认为是同一个学生，不存。
*/

public class treesetdemo3 {
    public static void main(String[] args) {
        //创建对象
        Student2 s1 = new Student2("zhangsan",23,99,90,70);
        Student2 s2 = new Student2("lisi",24,99,92,74);
        Student2 s3 = new Student2("wangwu",25,95,93,70);
        Student2 s4 = new Student2("wangmazi",26,95,93,71);
        //创建集合
        TreeSet<Student2>ts = new TreeSet<>();
        ts.add(s1);
        ts.add(s2);
        ts.add(s3);
        ts.add(s4);
        //遍历集合
        for(Student2 s:ts){
            System.out.println(s);
        }
    }
}
