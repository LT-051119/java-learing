package a05args;

public class args1 {
    public static void main(String[] args) {
        int i=getsum(1,2,3,4,5,6,7,8,9);
        System.out.println(i);
    }
    public static int getsum(int...args){
        int sum =0;
        for (int i :args){
        sum = sum +i;
        }
        return sum;
    }
}
