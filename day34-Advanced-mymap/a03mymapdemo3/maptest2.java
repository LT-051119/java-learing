package a03mymapdemo3;
/*
某个班级80名学生，现在需要组成秋游活动，
班长提供了四个景点依次是（A、B、C、D），
每个学生只能选择一个景点，请统计出最终哪个景点想去的人数最多。
*/

import java.util.*;

public class maptest2 {
    public static void main(String[] args) {
        //1.创建数组4个景点
        String [] arr = {"A","B","C","D"};
        //创建集合
        ArrayList<String>list = new ArrayList<>();
        //生成随机数对景点进行投票
        Random r = new Random();
        //80个同学对景点进行投票
        for (int i = 0; i < 80; i++) {
            int Index = r.nextInt(arr.length);
            //把获取的这些索引进行添加进集合当中
            list.add(arr[Index]);
        }
        System.out.println(list);
        //2.对这些投票结果进行归类
        //创建双列Set集合，对这些景点进行计数
        HashMap<String,Integer>entries = new HashMap<>();
        //遍历集合元素
        for (String name : list) {
            //两种情况，被添加过
            if (entries.containsKey(name)) {
                int count = entries.get(name);//返回值为value
                count++;
                //覆盖，又添加一次
                entries.put(name,count);
            }else {
                //第一次添加出现,把第一次出现的标记为一
                entries.put(name,1);
            }
        }
        System.out.println(entries);
        //把这些ABCD景点归类完成
        //3.判断最大值
        //创建双列Set集合
        //获取最大值
        int max = 0;
        Set<Map.Entry<String,Integer>>entries1=entries.entrySet();
        for (Map.Entry<String, Integer> stringIntegerEntry : entries1) {
            //获取value
            int value = stringIntegerEntry.getValue();
            if (value>max) {
                max = value;
            }
        }
        System.out.println(max);
        //获取最大值的景点名字
        for (Map.Entry<String, Integer> stringIntegerEntry : entries1) {
            //获取value
            int value = stringIntegerEntry.getValue();
            if (value==max) {
                System.out.println(stringIntegerEntry.getKey());
            }
        }
    }
}
