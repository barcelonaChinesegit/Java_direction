import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        //不规则二维数组
        int[][] arr = new int[2][];
        arr[0]=new int[]{1,2};
        arr[1]=new int[]{1,2,3,4};
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main3(String[] args) {
        //二维数组遍历
        //1.Arrays.deepToString
        int[][] arr = {{1, 2, 3}, {4, 5, 6,}};
        String ret = Arrays.deepToString(arr);
        System.out.println(ret);

        System.out.println("##########################");
        //2.foreach
        for (int[] e : arr) {
            for (int x : e) {
                System.out.print(x + " ");
            }
            System.out.println();
        }

        System.out.println("##########################");
        //3.双重for
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main2(String[] args) {
        //二维数组的创建的3种方法
        //1.
        int[][] arr1 = {{1, 2}, {3, 4}};

        //2.
        int[][] arr2 = new int[][]{{1, 2}, {3, 4}};

        //3.
        int[][] arr3 = new int[2][3]; //这种写法行不可以省略,行可以省略
        //int[][] arr3=new int[][3]; 错误;
        int[][] arr4 = new int[2][]; //正确;叫做不规则二维数组
    }

    public static void main1(String[] args) {
//        //1.数组转字符串
//        int[] arr = {1, 2, 5, 3, 4};
//        String ret = Arrays.toString(arr);
//        System.out.println(ret);
//
//        //2.二分查找
//        //找到返回对应值下标,没找到返回负数
//        int n = Arrays.binarySearch(arr, 2);
//        System.out.println(n);
//
//        //3.排序
//        //(1).区间排序
//        Arrays.sort(arr, 0, 4);
//        System.out.println(Arrays.toString(arr));
//        //(2).整体排序
//        Arrays.sort(arr);
//        System.out.println(Arrays.toString(arr));
//
//        //4.相等
//        int[] arr1 = {1, 2, 3};
//        int[] arr2 = {1, 2, 3};
//        boolean b = Arrays.equals(arr1, arr2);
//        System.out.println(b);
//
//        //5.填充
//        int[] arr3 = new int[10];
//        System.out.println(Arrays.toString(arr3));
//        //(1).整体填充
//        Arrays.fill(arr3,9);//将所有元素填充成9
//        System.out.println(Arrays.toString(arr3));
//        //(2).区间填充
//        Arrays.fill(arr3,0,3,6);//将所有元素填充成9
//        System.out.println(Arrays.toString(arr3));
//
//        //6.拷贝
//        int[] arr4 = {1, 2, 3, 4, 5};
//        int[] copy1=Arrays.copyOf(arr4,arr4.length);
//        System.out.println(Arrays.toString(copy1));
//        //也可以扩容使用
//        int[] copy2=Arrays.copyOf(arr4,arr4.length*2);
//        System.out.println(Arrays.toString(copy2));
//
//        //7.区间拷贝
//        int[] arr5 = {1, 2, 3, 4, 5};
//        int[] copy3 = Arrays.copyOfRange(arr5, 0, 3);
//        System.out.println(Arrays.toString(copy3));
//
//        //System.arraycopy
//        int[] arr6 = {1, 2, 3, 4, 5};
//        int[] copy4 = new int[arr6.length];
//        System.arraycopy(arr6, 0, copy4, 0, arr6.length);
//        System.out.println(Arrays.toString(copy4));
    }
}
