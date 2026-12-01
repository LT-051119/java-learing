package a03mymapdemo3;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class maptest {
    public static void main(String[] args) {
        /*
需求：创建一个HashMap集合，键是学生对象(Student)，值是籍贯(String)。
存储三个键值对元素，并遍历
要求：同姓名，同年龄认为是同一个学生

核心点：
HashMap的键位置如果存储的是自定义对象，需要重写hashCode和equals方法。
*/
        //创建集合
        Map<Student, String> map = new HashMap<>();
        //创建对象
        Student s1 = new Student("zhangsan",23);
        Student s2 = new Student("lisi",24);
        Student s3 = new Student("wangwu",25);
        Student s4 = new Student("wangwu",23);
        //添加元素
        map.put(s1,"山东");
        map.put(s2,"重庆");
        map.put(s3,"四川");
        map.put(s4,"浙江");
        //遍历
        //第一种
        //获得所有键，把这些键放入一个单列集合
        Set<Student>keys = map.keySet();
        for(Student key: keys){
            //获取key返回值是对应的value
            String value= map.get(key);
            System.out.println(key +"="+value);
        }
        System.out.println("------------------------------");
        //第二种遍历
        //获取键值对对象放入Set双列集合当中
        Set<Map.Entry<Student,String>> entry = map.entrySet();
        for(Map.Entry<Student,String> entry1 : entry){
            Student key = entry1.getKey();
            String value= entry1.getValue();
            System.out.println(key +"="+ value);
        }
        System.out.println("-------------------------------");
        //第三种遍历
        map.forEach(( student,  s)-> System.out.println(student+"="+s));
    }
}
