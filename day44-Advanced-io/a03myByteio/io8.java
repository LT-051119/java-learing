package a03myByteio;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class io8 {
    public static void main(String[] args) throws IOException {
        /*
练习：
    文件拷贝
    把D:\itheima\movie.mp4拷贝到当前模块下。

注意：
    选择一个比较小的文件，不要太大。大文件拷贝我们下一个视频会说。
*/

//1.创建对象
        FileInputStream fis = new FileInputStream("D:\\aaa\\tss.txt");
        FileOutputStream fos = new FileOutputStream("copy.txt");
//2.拷贝
//核心思想：边读边写
        int b;
        while((b = fis.read()) != -1){
            fos.write(b);
        }
//3.释放资源
//规则：先开的最后关闭
        fos.close();
        fis.close();

    }
}
