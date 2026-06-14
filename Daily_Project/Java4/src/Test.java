import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        int n = 7;
        for (int i = 31; i >= 0; i -= 2) {
            System.out.print(((n >>> i) & 1) + " ");
        }
        System.out.println();
        for (int i = 30; i >= 0; i -= 2) {
            System.out.print(((n >>> i) & 1) + " ");
        }
    }

    public static void main9(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int count = 0;
        while (n != 0) {
            count++;
            n = n & (n - 1);
        }
        System.out.println(count);
    }

    public static void main8(String[] args) {
        for (int i = 0; i < 999999; i++) {
            int tmp = i;
            int count = 0;
            while (tmp != 0) {
                count++;
                tmp /= 10;
            }
            tmp = i;
            double sum = 0;
            while (tmp != 0) {
                if (tmp % 10 != 0) {
                    sum += Math.pow(tmp % 10, count);
                }
                tmp /= 10;
            }
            if (sum == i) {
                System.out.println(i);
            }
        }
    }

    public static void main7(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + "*" + j + "=" + (i * j) + " ");
            }
            System.out.println();
        }
    }

    public static void main6(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 3;
        while (count > 0) {
            System.out.println("请输入您的密码：");
            String p = sc.nextLine();
            if (p.equals("123")) {
                System.out.println("登录成功");
                break;
            } else {
                count--;
                System.out.println("密码错误请重新输入，还剩" + count + "次机会！");
            }
        }
    }

    public static void main5(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (i == j || i + j == n - 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
    }


    public static void main4(String[] args) {
        double sum = 0;
        int flag = 1;
        for (int i = 1; i <= 100; i++) {
            sum += flag * (1.0 / i);
            flag = -flag;
        }
        System.out.println(sum);
    }

    public static void main3(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();

        if (a == 0 || b == 0) {
            System.out.println(0);
        } else {
            int max = a > b ? a : b;
            int min = a < b ? a : b;
            int ret = 1;

            if (max % min == 0)
                ret = min;
            else {
                for (int i = min; i > 1; i--) {
                    if (min % i == 0 && max % i == 0) {
                        ret = i;
                        break;
                    }
                }
            }
            System.out.println(ret);
        }
    }

    public static void main2(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextInt()) {
            int num = scanner.nextInt();
            int flag = 1;
            //一个数字n，能用两个数相乘得到。其中必有一个数小于等于根号n。
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0)
                    flag = 0;
            }
            if (flag == 1)
                System.out.println("是素数");
            else
                System.out.println("不是素数");
        }
    }
//    public static void main2(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        while (scanner.hasNextInt()) {
//            int num = scanner.nextInt();
//            int flag = 1;
//            for (int i = num - 1; i > 1; i--) {
//                if (num % i == 0)
//                    flag = 0;
//            }
//            if (flag == 1)
//                System.out.println("是素数");
//            else
//                System.out.println("不是素数");
//        }
//    }


    public static void main1(String[] args) {
        int sum = 0;
        for (int i = 0; i <= 100; i++) {
            int a = i / 10, b = i % 10;

            if (a == 9)
                sum++;
            if (b == 9)
                sum++;
        }
        System.out.println(sum);
    }

}
