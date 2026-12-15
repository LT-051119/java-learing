package a04myByteio;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public class io13 {
    public static void main(String[] args) throws UnsupportedEncodingException {
        /*
Java中编码的方法
    public byte[] getBytes()                使用默认方式进行编码
    public byte[] getBytes(String charsetName) 使用指定方式进行编码

Java中解码的方法
    String(byte[] bytes)                    使用默认方式进行解码
    String(byte[] bytes, String charsetName) 使用指定方式进行解码
*/

        //1.编码默认编码为utf-8
        String str = "ai你哟";
        byte[] bytes1= str.getBytes();
        System.out.println(Arrays.toString(bytes1));

        byte[] bytes2=str.getBytes("GBK");
        System.out.println(Arrays.toString(bytes2));

        //2.解码
        String str1 = new String(bytes1);
        System.out.println(str1);
        //解码使用的数据源在编码的使用方式要与解码一致，不然会报错
        String str2 = new String(bytes1,"GBK");
        System.out.println(str2);
    }
}
