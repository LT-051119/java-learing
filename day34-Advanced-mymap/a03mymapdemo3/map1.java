package a03mymapdemo3;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class map1 {
    //map的第三种遍历集合方法
    public static void main(String[] args) {
        //创建集合
        Map<String, String> map = new HashMap<>();
        //添加元素
        //键，值
        map.put("曹操", "不可能绝对不可能");
        map.put("刘备", "接着奏乐接着舞");
        map.put("鲁迅", "周树人和我鲁迅有什么关系");
        map.put("奶龙", "我是奶龙");
        //遍历
        map.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String key, String value) {
                System.out.println(key + "=" + value);
            }
        });
        //lambda
        map.forEach((key, value) -> System.out.println(key + "=" + value));
    }
}
