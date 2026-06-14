package demo2;

import demo1.Test3;

public class Test extends Test3 {
    public void func(){
        System.out.println(a);
        System.out.println(super.a);

        Test3 test3=new Test3();
        // 保护的访问权限不能通过对象调用
        // 而是通过， super的形式调用
        System.out.println(super.a);

        Test test=new Test();
        System.out.println(test.a);
    }

    public static void main(String[] args) {
        Test test3=new Test();
        test3.func();
    }
}
