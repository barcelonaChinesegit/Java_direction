class Parent {
    public Parent() {
        System.out.println("Parent constructor");
    }

    public Parent(int value) {
        System.out.println("Parent constructor with value: " + value);
    }
}

class Child extends Parent {
    public Child() {
        this(10);  // 调用当前类的另一个构造方法
        System.out.println("Child constructor");
    }

    public Child(int value) {
        // 在这里，编译器会自动插入 super() 调用父类的无参构造方法
        System.out.println("Child constructor with value: " + value);
    }
}

public class Test {
    public static void main(String[] args) {
        Child child = new Child();  // 会报错
    }
}
