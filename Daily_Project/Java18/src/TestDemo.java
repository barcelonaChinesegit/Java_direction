public class TestDemo{

    private int count;

    public static void main(String[] args) {

        TestDemo test=new TestDemo(88);

//        test.count=1;
        System.out.println(test.count);

    }

    TestDemo(int a) {

        count=a;

    }

}