import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        int[] array = {100, 12, 31, 14, 15};
        reverse(array);
        System.out.println(Arrays.toString(array));
    }

    public static void reverse(int[] arr) {
        if (arr == null) {
            return;
        }
        int i = 0, j = arr.length - 1;
        while (i < j) {
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
            i++;
            j--;
        }
    }

    public static void main5(String[] args) {
        int[] array = {100, 12, 31, 14, 15};
        System.out.println(Arrays.toString(array));
        System.out.println(myToString(array));

        int[] array2 = null;
        System.out.println(Arrays.toString(array2));
        System.out.println(myToString(array2));

        int[] array3 = {};
        System.out.println(Arrays.toString(array3));
        System.out.println(myToString(array3));

    }

    public static String myToString(int[] array) {
        if (array == null) {
            return "null";
        }
        if (array.length == 0) {
            return "[]";
        }
        String ret = "[";
        for (int i = 0; i < array.length; i++) {
            ret += array[i];
            if (i != array.length - 1) {
                ret += " , ";
            }
        }
        ret += "]";
        return ret;
    }

    public static void main4(String[] args) {
        int[] array = {100, 12, 31, 14, 15};
        System.out.println(Arrays.toString(array));
        //区间排序
        Arrays.sort(array, 0, 2);
        System.out.println(Arrays.toString(array));
        //排序
        Arrays.sort(array);
        System.out.println(Arrays.toString(array));
    }

    public static void main3(String[] args) {
        int[] ret = func4();
        for (int i = 0; i < ret.length; i++) {
            System.out.println(ret[i]);
        }
    }

    public static int[] func4() {
        int[] ret = {1, 2, 3};
        return ret;
    }

    public static int[] func3() {
        int[] ret = new int[2];
        ret[0] = 99;
        ret[1] = 199;
        return ret;
    }

    public static void main2(String[] args) {
        int[] array = {1, 2, 3, 4};
        array = new int[]{11, 22, 33, 44, 55};
        for (int x : array) {
            System.out.println(x + " ");
        }
    }

    public static void main1(String[] args) {
        int[] array = {1, 2, 3, 4};
        /*
            当我 分开调用func1和 func2
            func1();
            func2();
            array这个数组里面的值分别是多少？
         */
        func1(array);
        for (int x : array) {
            System.out.print(x + " ");
        }
        System.out.println();
        func2(array);
        for (int x : array) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void func1(int[] array) {
        array[0] = 99;
    }

    public static void func2(int[] array) {
        array = new int[]{11, 22, 33, 44, 55};
    }
}
