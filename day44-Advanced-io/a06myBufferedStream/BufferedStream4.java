package a06myBufferedStream;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedStream4 {
    public static void main(String[] args) throws IOException {
        /*
         * 字符缓冲输出流
         * 构造方法：
         *      public BufferedWriter(Writer r)
         * 特有方法：
         *      public void newLine()      跨平台的换行。自动调节换行更好的的拷贝
         */

//1.创建字符缓冲输出流的对象
        BufferedWriter bw = new BufferedWriter(new FileWriter("b.txt", true));
//2.写出数据
        bw.write("123");
        bw.newLine();
        bw.write("456");
        bw.newLine();
//3.释放资源
        bw.close();

    }
}
