package a05args;
//可变参数注意点
//1.可变参数可以收取很多的数，可变参数只能在方法体里面写一个
//2.在写形参的时候，要把可变参数写在所有参数后边
public class args2 {
    public static void main(String[] args) {
        int a=getsum(9,1,2,3,4,5,6,7,8,9);
        System.out.println(a);
    }
    public static int getsum(int a,int...args){
        for (int i : args) {
            a = a +i;
        }
    return a;
    }
}
