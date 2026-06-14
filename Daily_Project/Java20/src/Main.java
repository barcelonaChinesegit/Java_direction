class Student{
    //实例成员变量
    private String name="a";
    private String sex="a";
    private int age=1;
    //静态成员变量
    private static String classRoom="a";

    public Student() {
        System.out.println("I am Student init()!");
        this.name="b";
        this.sex="b";
        this.age=2;
    }

    static {
        classRoom="b";
        System.out.println("I am static init()!");
    }

    //实例代码块
    {
        this.name = "bit";
        this.age = 12;
        this.sex = "man";
        System.out.println("I am instance init()!");
    }
    public void show(){
        System.out.println("name: "+name+" age: "+age+" sex: "+sex+" classRoom: "+classRoom);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", sex='" + sex + '\'' +
                ", age=" + age +
                ", classRoom="+ classRoom +
                '}';
    }
}

public class Main {
    public static void main(String[] args) {
        Student stu = new Student();
        //stu.show();
        System.out.println(stu);
    }
}


