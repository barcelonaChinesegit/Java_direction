public class Test {

    public static void main(String[] args) {
        String str ="hello";
        System.out.println(str);
        System.out.println(str.length());
    }


    public static void mainexchange(String[] args) {
        int a=100;
        long b=10L;
        b=a;
        System.out.println(b);

        b=10L;
        a=(int)b;
        System.out.println(a);
    }

    public static void mainchar(String[] args) {
        char c1='A';
        char c2='张';
        System.out.println(c1);
        System.out.println(c2);

        boolean flg=true;
        System.out.println(flg);
    }

    public static void mainfloat(String[] args){
        //float f=12.5; 默认12.5是double,8字节;会报错
        float f=12.5f; //12.5f是4字节
        System.out.println(f);
    }

    public static void maindouble(String[] args){
        byte a=10;
        System.out.println(a);
        System.out.println(Byte.MAX_VALUE);
        System.out.println(Byte.MIN_VALUE);
        double d=3.14;
        System.out.println(d);
    }

    public static void mainint(String[] args) {
        /*
        System.out.println("hello");
        System.out.println(12.5);
        int a=10;
        int b;
        b=19;
        System.out.println(b);

        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        */
        int a=10;
        System.out.println(2147483647+1);
        System.out.println(2147483647+a);
    }
}
