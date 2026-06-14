class Student {
    public String name;
    public int age;
    public static String classRoom;

    public Student() {
        System.out.println("Student()");
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Student(String name, int age)");
    }

    public void print() {
        System.out.println(this.name + " " + this.age);
    }

    public void test() {
        System.out.println("test");
        print();
    }

    static {
        classRoom = "bit1";
        System.out.println("静态的代码块" + classRoom);
    }

    static {
        classRoom = "bit2";
        System.out.println("静态的代码块" + classRoom);
    }

    static {
        classRoom = "bit3";
        System.out.println("静态的代码块" + classRoom);
    }

    {
        System.out.println("构造代码块/实例化代码块");
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}


public class Test1 {
    public static void main(String[] args) {
        Student s1 = new Student("张三", 10);
        System.out.println(s1);
        s1.test();
    }

//    public static void main1(String[] args) {
//        Student student = new Student();
//        student.print();
//    }
}
