package a02myReflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Parameter;

public class Reflect2 {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
/*
Class类中用于获取构造方法的方法
Constructor<?>[] getConstructors()获取全部“公共”的构造方法。
Constructor<?>[] getDeclaredConstructors()获取全部构造方法，因为Declared（权限），所以可以获取全部的构造方法
Constructor<T> getConstructor(Class<?>... parameterTypes)
Constructor<T> getDeclaredConstructor(Class<?>... parameterTypes)

Constructor类中用于创建对象的方法
T newInstance(Object... initargs)
setAccessible(boolean flag)
*/

//1. 获取class字节码文件对象
        Class clazz = Class.forName("a02myReflect.Student");

//2. 获取构造方法
 /*Constructor[] cons1 = clazz.getConstructors();
for (Constructor con : cons1) {
    System.out.println(con);
}
*/

/*
Constructor[] cons2 = clazz.getDeclaredConstructors();
for (Constructor con : cons2) {
    System.out.println(con);
}

//这些获取单个构造方法的是（）里面的参数获取对应的方法，但还是要注意权限的问题
// 获取单个（权限）的构造方法
Constructor con1 = clazz.getDeclaredConstructor();
System.out.println(con1);

Constructor con2 = clazz.getDeclaredConstructor(String.class);
System.out.println(con2);

Constructor con3 = clazz.getDeclaredConstructor(int.class);
System.out.println(con3);
*/
        Constructor con4 = clazz.getDeclaredConstructor(String.class,int.class);
//获取对应的构造方法修饰符
int modifiers = con4.getModifiers();
System.out.println(modifiers);

Parameter[] parameters = con4.getParameters();
for (Parameter parameter : parameters) {
    // 获取参数类型的修饰符
    System.out.println(parameter);
}

//暴力反射：表示临时取消权限校验
        con4.setAccessible(true);
        Student stu = (Student) con4.newInstance("张三", 23);

        System.out.println(stu);

    }
}
