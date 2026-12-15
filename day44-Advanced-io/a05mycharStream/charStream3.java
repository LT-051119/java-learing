package a05mycharStream;
/*
第一步：创建对象
public FileWriter(File file)                          创建字符输出流关联本地文件
public FileWriter(String pathname)                    创建字符输出流关联本地文件
public FileWriter(File file, boolean append)          创建字符输出流关联本地文件，续写
public FileWriter(String pathname, boolean append)    创建字符输出流关联本地文件，续写

第二步：读取数据
void write(int c)                                     写出一个字符
void write(String str)                                写出一个字符串
void write(String str, int off, int len)              写出一个字符串的一部分
void write(char[] cbuf)                               写出一个字符数组
void write(char[] cbuf, int off, int len)             写出字符数组的一部分

第三步：释放资源
public void close()                                   释放资源/关流

'我'   25105
*/

import java.io.FileWriter;
import java.io.IOException;
//字符流：适合写文本，可以自动的强转为文字
public class charStream3 {
    public static void main(String[] args) throws IOException {
        //1.创建对象
        FileWriter fw = new FileWriter("a.txt", true);

//写出一个字符
        fw.write(25105);

//写出一个字符串
        fw.write("你好威啊????");

//写出一个字符串的一部分
        String s = "abcdef";
        fw.write(s,1,3);

//写出一个字符数组
        char[] chars = {'a','b','c','我'};
        fw.write(chars);

//写出字符数组的一部分
        char[] arr = {'a','b','c','d','e'};
        fw.write(arr,0,3);

//2.释放资源
        fw.close();

    }
}
