package demo1;

class Base {
    int a=1;
    int b=1;
    public void methodA(){
        System.out.println("Base中的methodA()");
    }
    public void methodB(){
        System.out.println("Base中的methodB()");
    }
}

class Derived extends Base{
    int a=2;  // 与父类中成员变量同名且类型相同
    char b;  // 与父类中成员变量同名但类型不同
    int c=99;
    public void print(){
        System.out.println(this.c+" "+this.b+" "+this.a);
    }

}

public class Test2 {
    public static void main1(String[] args) {
        Derived d1=new Derived();
        d1.print();
    }
}