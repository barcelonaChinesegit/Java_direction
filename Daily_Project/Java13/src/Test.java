class A{
    int a=1;
    public A() {
        System.out.println("A()");
    }
}

class B extends A{
    int b=2;
    public B() {
        System.out.println("B()");
    }
}

class C extends B{
    int c=3;
    int a=4;
    public C() {
        System.out.println("C()");
        System.out.println("父类-->"+super.a);
        System.out.println("子类-->"+this.a);
    }
}


public class Test {
    public static void main(String[] args) {
        C c = new C();
        System.out.println();
    }
}
