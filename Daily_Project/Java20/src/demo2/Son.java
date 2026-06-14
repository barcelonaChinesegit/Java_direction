package demo2;

public class Son extends Father{
    int a = 3;
    int b = 4;
    int c = 5;

    public void test(){
        System.out.println(this.a);
        System.out.println(this.b);
        System.out.println(super.a);
        System.out.println(super.b);
        System.out.println("==========");
        System.out.println(this.c);
    }

    public static void main(String[] args) {
        new Son().test();
    }
}
