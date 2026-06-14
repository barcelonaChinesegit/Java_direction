import java.util.Arrays;

public class Test {
    public static boolean check(int[] arr) {
        int count = 0;
        for (int e : arr) {
            if (e % 2 != 0) {
                count++;
                if (count == 3) {
                    return true;
                }
            } else {
                count = 0;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 7, 2, 5, 6, 10};
        System.out.println(check(arr));
        int[] arr2 = {2, 2, 7, 2, 5, 1, 3, 6, 10};
        System.out.println(check(arr2));
    }

    public static int func2(int[] arr) {
        Arrays.sort(arr);
        return arr[arr.length / 2];
    }

    public static int func1(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length / 2;
        int i = arr[0];
        int count = 0;
        for (int e : arr) {
            if (e == i) {
                count++;
                if (count > n) {
                    return e;
                }
            } else {
                i = e;
                count = 1;
            }
        }
        return -1;
    }

    public static void main8(String[] args) {
        int[] arr = {2, 2, 7, 2, 2, 5, 6, 10};
        System.out.println(func1(arr));
        int[] arr2 = {2, 2, 7, 2, 2, 5, 6, 7, 7, 7, 7, 7, 7, 7, 10};
        System.out.println(func1(arr2));

        int[] arr3 = {2, 2, 7, 2, 2, 5, 2, 2, 2, 6, 10};
        System.out.println(func1(arr3));
        int[] arr4 = {2, 2, 7, 2, 2, 5, 6, 7, 7, 7, 7, 7, 7, 7, 10};
        System.out.println(func1(arr4));

    }

    public static int fun(int[] arr) {
        int ret = 0;
        for (int e : arr) {
            ret ^= e;
        }
        return ret;
    }

    public static void main7(String[] args) {
        int[] arr = {2, 2, 4, 4, 6, 8, 8, 10, 10};
        System.out.println(fun(arr));
    }

    public static int[] findNum(int[] arr, int target) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

    public static void main6(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        System.out.println(Arrays.toString(findNum(arr, 8)));
    }

    public static void main5(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        System.out.println(Arrays.binarySearch(arr, 10));
    }

    public static int binarySearch(int[] arr, int key) {
        int i = 0, j = arr.length - 1;
        while (i <= j) {
            int mid = (i + j) / 2;
            if (arr[mid] > key) {
                j = mid - 1;
            } else if (arr[mid] < key) {
                i = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    public static void main4(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        System.out.println(binarySearch(arr, 2));
        System.out.println(binarySearch(arr, 10));
        System.out.println(binarySearch(arr, 6));
    }

    public static void adj(int[] arr) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            while (i < j && arr[i] % 2 != 0) {
                i++;
            }
            while (i < j && arr[j] % 2 == 0) {
                j--;
            }
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
    }

    public static void main3(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 11, 65, 88, 11, 59, 58};
        adj(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void transform(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] *= 2;
        }
    }

    public static int[] transform2(int[] arr) {
        int[] ret = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            ret[i] = 2 * arr[i];
        }
        return ret;
    }

    public static void main2(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] ret = transform2(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(ret));
    }

    public static void move(char pos1, char pos2) {
        System.out.print(pos1 + "=>" + pos2 + " ");
    }

    /**
     * @param n    盘子数
     * @param pos1 起始位置
     * @param pos2 中转位置
     * @param pos3 目的地位置
     */
    public static void hanio(int n, char pos1, char pos2, char pos3) {
        if (n == 1) {
            move(pos1, pos3);
            return;
        }
        hanio(n - 1, pos1, pos3, pos2);
        move(pos1, pos3);
        hanio(n - 1, pos2, pos1, pos3);
    }

    public static void main1(String[] args) {
        hanio(1, 'A', 'B', 'C');
        System.out.println();
        hanio(2, 'A', 'B', 'C');
        System.out.println();
        hanio(3, 'A', 'B', 'C');
        System.out.println();
    }
}
