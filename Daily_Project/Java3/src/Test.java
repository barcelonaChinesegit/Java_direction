import java.util.Random;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Random random = new Random();
        int randNum = random.nextInt(100); //生成[0-100)范围的一个随机数
        Scanner scanner = new Scanner(System.in);
        System.out.println("随机生成的数字"+randNum);
        while(true){
            System.out.println("请输入你要猜的数字：");
            int guess = scanner.nextInt();
            if(guess<randNum)
            {
                System.out.println("猜小了！");
            } else if (guess>randNum) {
                System.out.println("猜大了！");
            }
            else {
                System.out.println("猜对了！");
                break;
            }
        }
    }

    public static void main8(String[] args) {
        Scanner sc = new Scanner(System.in);
//        while(sc.hasNextInt()){
//            int a = sc.nextInt();
//            System.out.println(a);
//        }
        while(sc.hasNextLine()){
            String a = sc.nextLine();
            System.out.println(a);
        }
    }

    public static void main7(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入你的姓名：");
        String name = scanner.nextLine();
        System.out.println(name);

        System.out.println("请输入你的年龄");
        int age = scanner.nextInt();
        System.out.println(age);

        System.out.println("请输入你的工资");
        float f = scanner.nextFloat();
        System.out.println(f);

    }

    public static void main6(String[] args) {
        System.out.println("输出且换行");
        System.out.print("输出不换行");
        System.out.printf("%s\n","输出");
    }

    public static void main5(String[] args) {
        System.out.println("fafafasfsds");
        for (int i = 0; i < 10; i++) {
            System.out.println(i);

        }
    }
    
    public static void main4(String[] args) {
        //找到1-100之间   既能被3整除 也能被5整除的 数据
        // 要求使用break或者continue
        int  i = 1;
        while (i <= 100) {
            if(i % 15 == 0)
                System.out.println(i);
            i++;
        }
    }

    public static void main3(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        switch (a) {
            case 1: {
                System.out.println(1);
                break;
            }
            case 2: {
                System.out.println(2);
                break;
            }
            default: {
                System.out.println("default");
                break;
            }
        }
    }

    public static void main2(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int year = scanner.nextInt();

        if (year % 100 == 0) {
            if (year % 400 == 0) {
                System.out.println("世纪闰年");
            } else {
                System.out.println("不是闰年");
            }
        } else {
            if (year % 4 == 0) {
                System.out.println("普通闰年");
            } else {
                System.out.println("不是闰年");
            }
        }
    }

    public static void main1(String[] args) {
        int x = 10;
        int y = 10;
        if (x == 10)
            if (y == 10)
                System.out.println("aaa");
            else
                System.out.println("bbb");
    }
}
