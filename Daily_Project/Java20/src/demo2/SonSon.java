package demo2;

public class SonSon extends Son{
    int a = 6;
    int b = 7;

    public void test(){
        System.out.println(this.a);
        System.out.println(this.b);
        System.out.println(super.a);
        System.out.println(super.b);
        System.out.println("==========");
        System.out.println(this.c);
    }

    public static void main(String[] args) {
        new SonSon().test();
    }
}
