package a04mytreemapdemo;

import java.util.StringJoiner;
import java.util.TreeMap;

public class Treemap3 {
    /* 需求:
字符串"aababcabcdabcde"
请统计字符串中每一个字符出现的次数，并按照以下格式输出
输出结果：
a（5）b（4）c（3）d（2）e（1）

新的统计思想：利用map集合进行统计
如果题目中没有要求对结果进行排序，默认使用HashMap
如果题目中要求对结果进行排序，请使用TreeMap

键：表示要统计的内容
值：表示次数
*/
    public static void main(String[] args) {
        String s = "aababcabcdabcde";
        //创建集合
        TreeMap<Character,Integer>mp=new TreeMap<>();
        //遍历
        for (int i = 0; i < s.length(); i++) {
            //获取字符串里面的元素
            char c =s.charAt(i);
            //判断集合里面存在这个元素
            if (mp.containsKey(c)) {
                //获取
                Integer count =mp.get(c);
                count++;
                mp.put(c,count);
            }else {
                mp.put(c,1);
            }
        }
        //遍历集合
        /*StringBuilder sb = new StringBuilder();
        mp.forEach(( key,value)-> sb.append(key).append("(").append(value).append(")"));
            System.out.println(sb);*/
        StringJoiner sb = new StringJoiner("","","");
        mp.forEach((key,value)-> sb.add(key+"").add("(").add(value+"").add(")"));
        System.out.println(sb);
    }
}
