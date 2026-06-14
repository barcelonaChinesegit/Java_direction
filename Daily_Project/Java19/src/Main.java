class Student{
    //实例成员变量
    private String name="a";
    private String sex="a";
    private int age=1;
    public Student() {
        System.out.println("I am Student init()!");
        this.name="b";
        this.sex="b";
        this.age=2;
    }

    public Student(String name, String sex, int age, double score) {
        this.name = name;
        this.sex = sex;
        this.age = age;
    }

    //实例代码块
    {
        this.name = "bit";
        this.age = 12;
        this.sex = "man";
        System.out.println("I am instance init()!");
    }
    public void show(){
        System.out.println("name: "+name+" age: "+age+" sex: "+sex);
    }
}
public class Main {
    public static void main(String[] args) {
        Student stu = new Student();
        stu.show();
    }
}


