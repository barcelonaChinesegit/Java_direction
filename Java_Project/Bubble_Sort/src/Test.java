import java.util.Arrays;

public class Test {
    public static void Bubble_Sort(int[] arr) {
        if (arr == null) {
            return;
        }

        //i代表趟数
        for (int i = 0; i < arr.length - 1; i++) {
            boolean flg = false;
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                    flg = true;
                }
            }
            if (!flg) {
                //这趟没有交换，可提前结束
                return;
            }
        }
    }


    public static void main(String[] args) {
        int[] arr = {53, 12, 82, 92, 63};
        Bubble_Sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
