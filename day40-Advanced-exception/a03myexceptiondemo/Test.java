package a03myexceptiondemo;

import java.util.Scanner;
/*
需求：
键盘录入自己心仪的女朋友姓名和年龄。
姓名的长度在 3 - 10 之间，
年龄的范围为 18 - 40岁，
超出这个范围是异常数据不能赋值，需要重新录入，一直录到正确为止。
提示：
需要考虑用户在键盘录入时的所有情况。
比如：录入年龄时超出范围，录入年龄时录入了abc等情况
 */
public class Test {
    public static void main(String[] args) {
        //键盘录入
        Scanner sc = new Scanner(System.in);
        //创建对象
        GirlFriend gf = new GirlFriend();
        while (true){
        try {
            System.out.println("请输入女朋友的名字");
            String name = sc.nextLine();
            gf.setName(name);
            System.out.println("请输入女朋友的年龄");
            String agestr = sc.nextLine();
            int age = Integer.parseInt(agestr);
            gf.setAge(age);
            break;
        } catch (NumberFormatException e) {
            System.out.println("年龄格式有问题，请输入数字");
        } catch (RuntimeException e) {
            System.out.println("名字长度或者年龄大小超过了范围");
        }
        System.out.println(gf);
        }
    }
}