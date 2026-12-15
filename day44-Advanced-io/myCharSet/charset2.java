package myCharSet;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class charset2 {
    public static void main(String[] args) throws IOException {
        //1.创建对象
        FileInputStream fis = new FileInputStream("a.txt");
        FileOutputStream fos = new FileOutputStream("copy.txt");
//2.拷贝
        int b;
        while((b = fis.read()) != -1){
            fos.write(b);
        }
//3.释放资源
        fos.close();
        fis.close();

    }
}
