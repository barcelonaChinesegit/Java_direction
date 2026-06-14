import java.util.Arrays;
import java.util.Scanner;

public class test {
    // 递归函数：把 n 个盘子从 from 移到 to，借助 aux
    public static void hanoi(int n, char from, char aux, char to) {
        // 递归结束条件：只剩 1 个盘子，直接移动
        if (n == 1) {
            System.out.println("Move disk 1 from " + from + " to " + to);
            return;
        }

        // 1. 先把 n-1 个盘子从 from 移到 aux，借助 to
        hanoi(n - 1, from, to, aux);

        // 2. 再把第 n 个盘子从 from 移到 to
        System.out.println("Move disk " + n + " from " + from + " to " + to);

        // 3. 最后把那 n-1 个盘子从 aux 移到 to，借助 from
        hanoi(n - 1, aux, from, to);
    }

    public static void main(String[] args) {
        int n = 3;  // 盘子数量，可以改
        hanoi(n, 'A', 'B', 'C');
    }

    public static int max(int a, int b, int c){
        return max(a,max(b,c));
    }

    public static int max(int a, int b) {
        return a>b?a:b;
    }

    public static void main13(String[] args) {
        System.out.println(max(1, 2));
        System.out.println(max(1, 2, 3));
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static float add(float a, float b,float c) {
        return a + b + c;
    }

    public static void main12(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(add(a,b));
        float c = sc.nextFloat();
        float d = sc.nextFloat();
        float e = sc.nextFloat();
        System.out.println(add(c,d,e));
    }

//    public static int max3(int a, int b, int c){
//        return max2(a,max2(b,c));
//    }
//
//    public static int max2(int a, int b) {
//        return a>b?a:b;
//    }

//    public static void main11(String[] args) {
//        System.out.println(max2(1, 2));
//        System.out.println(max3(1, 2, 3));
//    }

    public static void main10(String[] args) {
        int[] arr = new int[]{1,2,3,4,5,6};
//        法一：for
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }

//        法二：for-each
//        for(int i: arr){
//            System.out.println(i);
//        }

//        法三：Arrays
        System.out.println(Arrays.toString(arr));
    }

    public static int sum(int n){
        if(n==1)
            return 1;
        return n+sum(n-1);
    }

    public static int func(int n){
        if(n<10){
            return n;
        }
        return n%10+func(n/10);
    }

    public static void main9(String[] args) {
//        System.out.println(sum(10));
        System.out.println(func(1729));
    }

    public static void main8(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i  =sc.nextInt();
        System.out.println(countBits(i));
    }

    public static int countBits(int i){
        int count=0;
        while(i!=0){
            if((i&1)==1){
                count++;
            }
            i = i>>>1;
        }
        return count;
    }

    public static void main7(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(gcd(a, b));
    }

    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void main6(String[] args) {
        double sum = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 1) {  // 奇数项 +
                sum += 1.0 / i;
            } else {           // 偶数项 -
                sum -= 1.0 / i;
            }
        }
        System.out.println(sum);
    }

    public static void main5(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();    // 上限 n

        for (int i = 100; i <= n; i++) {
            int a = i / 100;         // 百位
            int b = (i / 10) % 10;   // 十位
            int c = i % 10;          // 个位

            int sum = a * a * a + b * b * b + c * c * c;
            if (sum == i) {
                System.out.println(i);
            }
        }
    }


    public static void main4(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            int n = sc.nextInt();
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    if (j == i || j == n - i + 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;        // 0、1、负数都不是素数
        if (n == 2) return true;         // 2 是最小的素数
        if (n % 2 == 0) return false;    // 偶数大于 2 都不是素数

        // 只需要判断到 sqrt(n)
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main3(String[] args) {
        System.out.println(isPrime(29));
    }

    public static void main2(String[] args) {
        // 编写程序数一下 1到 100 的所有整数中出现多少个数字9
        int cnt = 0;
        for (int i = 0; i <= 100; i++) {
            int tmp = i;
            while (tmp % 10 == 9) {
                cnt++;
                tmp /= 10;
            }
        }
        System.out.println(cnt);
    }

    public static void main1(String[] args) {
/*        System.out.println("Hello World");
        int a =10;
        System.out.println(a);
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        short b = 10;
        System.out.println(b);
        System.out.println(Short.MAX_VALUE);
        byte c =10;
        System.out.println(c);
        System.out.println(Byte.MAX_VALUE);*/
        char ch1 = 'a';
        char ch2 = '我';
        System.out.println(ch1);
        System.out.println(ch2);
        boolean d = true;
        System.out.println(d);
    }

    public static void fun() {

    }
}
