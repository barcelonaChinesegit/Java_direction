class p {
    int a=1;
    int b=2;
    p(){
        System.out.println("p()");
        this.b=2;
    }
}


public class Test extends p{

    public static void main(String[] args) {
        Test test = new Test();
        System.out.println(test.a);
        System.out.println(test.b);
    }
}
