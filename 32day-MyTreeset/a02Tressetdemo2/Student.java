package a02Tressetdemo2;

public class Student implements Comparable<Student> {
    private String name;
    private int age;

    public Student(String zhangsan, int i, int i1, int i2, int i3) {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public int compareTo(Student o) {
        //this.getAge()是比较的后一个数字，o.getAge()是前者存进去的
        return this.getAge()-o.getAge();
    }
}
