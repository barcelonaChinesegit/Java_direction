public class Test {
    public static int fib2(int n){
        if (n==1){
            return 0;
        } else if (n==2) {
            return 1;
        }
        int a=0;
        int b=1;
        int ret=0;
        for (int i=3;i<=n;i++){
            ret=a+b;
            a=b;
            b=ret;
        }
        return ret;
    }

    public static int fib(int n){
        if (n==1){
            return 0;
        } else if (n==2) {
            return 1;
        }else {
            return fib(n-1)+fib(n-2);
        }

    }

    public static void main6(String[] args) {
        System.out.println(fib(5));
        System.out.println(fib(40));
        System.out.println(fib(7));
        System.out.println(fib2(5));
        System.out.println(fib2(40));
        System.out.println(fib2(7));
    }

    public static int test(int n) {
        if (n==1){
            return 1;
        }
        return n*test(n-1);
    }

    public static void main5(String[] args) {
        System.out.println(test(3));
    }

    public static int max(int a, int b) {
        return a > b ? a : b;
    }

    public static int max(int a, int b, int c) {
        return max2(max2(a, b), c);
    }

    public static void main4(String[] args) {
        System.out.println(max(1, 2));
        System.out.println(max(1, 2, 3));
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b, double c) {
        return a + b + c;
    }

    public static void main3(String[] args) {
        System.out.println(add(1, 2));
        System.out.println(add(1.2, 3.4, 5.6));
    }

    public static int funSum(int n) {
        int sum = 0;
        for (int i = n; i > 0; i--) {
            sum += fun(i);
        }
        return sum;
    }

    public static int fun(int n) {
        int ret = 1;
        for (int i = n; i > 0; i--) {
            ret *= i;
        }
        return ret;
    }

    public static void main2(String[] args) {
        System.out.println(funSum(3));
        System.out.println(fun(3));
    }

    public static int max2(int a, int b) {
        return a > b ? a : b;
    }

    public static int max3(int a, int b, int c) {
        return max2(max2(a, b), c);
    }

    public static void main1(String[] args) {
        System.out.println(max2(1, 2));
        System.out.println(max3(1, 2, 3));
    }
}
