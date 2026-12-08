package a01myexeceptiondemo;

public class exception2 {
    public static void main(String[] args) {
        /*
    异常作用一：异常是用来查询bug的关键参考信息
    异常作用二：异常可以作为方法内部的一种特殊返回值，以便通知调用者底层的执行情况
*/
        //通过在javabean当中的setAge中使用throw new RuntimeException();这种方式去进行对代码问题的直接提出
//1.创建学生对象
        Student2 s1 = new Student2();
//年龄：（同学） 18~40岁
        s1.setAge(50);//就知道了50赋值失败
        //选择1：自己悄悄处理
        //选择2：打印在控制台上

    }
}
