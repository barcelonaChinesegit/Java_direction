import java.util.Arrays;

public class TestDemo {
//    给你一个整数数组 arr，请你判断数组中是否存在连续三个元素都是奇数的情况：如果存在，请返回 true ；否则，返回 false 。
//    示例 1：
//    输入：arr = [2,6,4,1]
//    输出：false
//    解释：不存在连续三个元素都是奇数的情况。
//    示例 2：
//    输入：arr = [1,2,34,3,4,5,7,23,12]
//    输出：true
//    解释：存在连续三个元素都是奇数的情况，即 [5,7,23] 。

    public static boolean func4(int[] arr) {
        int i =0;
        for (int j=0;j<arr.length;j++){
            if(arr[j]%2!=0){
                i++;
                if(i>=3){
                    return true;
                }
            }else{
                i=0;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr ={1,2,1,1,1,1,8};
        for(int i:arr){
            System.out.print(i+" ");
        }
        System.out.println();
        System.out.println(func4(arr));

        int[] arr1 ={1,2,1,2,1,1,8};
        for(int i:arr1){
            System.out.print(i+" ");
        }
        System.out.println();
        System.out.println(func4(arr1));
    }

    public static int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }

        return candidate;
    }

    public static void main9(String[] args) {
        int[] arr ={1,2,1,1,1,1,8};
        for(int i:arr){
            System.out.print(i+" ");
        }
        System.out.println();
        int ret = majorityElement(arr);
        System.out.println(ret);
    }

    public static int func3(int[] arr){
        //给定一个非空整数数组，除了某个元素只出现一次以外，其余每个元素均出现两次。找出那个只出现了一次的元素。
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum^=arr[i];
        }
        return sum;
    }

    public static void main8(String[] args) {
        int[] arr ={1,2,1,2,5,8,8};
        for(int i:arr){
            System.out.print(i+" ");
        }
        System.out.println();
        int ret = func3(arr);
        System.out.println(ret);
    }

    public static int[] find_add(int[] arr, int target){
        //给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target 的那 两个 整数，并返回它们的数组下标。
        //你可以假设每种输入只会对应一个答案。但是，数组中同一个元素在答案里不能重复出现。
        //你可以按任意顺序返回答案。
        //示例 1：
        //输入：nums = [2,7,11,15], target = 9
        //输出：[0,1]
        //解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。
        for(int i = 0; i < arr.length; i++){
            for (int j = i + 1; j < arr.length; j++){
                if(arr[i] + arr[j] == target && i != j){
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    public static void main7(String[] args) {
        int[] arr ={2,7,11,15};
        for(int i:arr){
            System.out.print(i+" ");
        }
        System.out.println();
        int[] ret = find_add(arr, 9);
        if(ret==null) System.out.println("null");
        else System.out.println(Arrays.toString(ret));
    }

    static public void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            boolean flag = true;
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    flag = false;
                }
            }
            if (flag) {break;}
        }
    }

    public static void main6(String[] args) {
        int[] arr ={1,22,53,24,75,6};
        for(int i:arr){
            System.out.print(i+" ");
        }
        System.out.println();
        bubbleSort(arr);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }

    static public int binarysearch(int[] arr, int key){
        int low = 0;
        int high = arr.length-1;
        while(low<=high){
            int mid =(low+high)/2;
            if(key==arr[mid]) return mid;
            else if(key<arr[mid]){
                high = mid-1;
                continue;
            }else if(key>arr[mid]){
                low = mid+1;
                continue;
            }
        }
        return -1;
    }

    public static void main5(String[] args) {
//        给定一个有序整型数组, 实现二分查找
        int[] arr ={1,2,3,4,5,6,7,8,9};
        for(int i:arr){
            System.out.print(i+" ");
        }
        System.out.println();
        int index =binarysearch(arr,7);
        System.out.println(index);
    }

    static public void func2(int[] arr){
//        调整数组顺序使得奇数位于偶数之前。调整之后，不关心大小顺序。
//        如数组：[1,2,3,4,5,6]
//        调整后可能是：[1, 5, 3, 4, 2, 6]
        for (int i = 0; i < arr.length-1; i++) {
            boolean flg = true;
            for (int j = 0; j < arr.length-1-i; j++) {
                if(arr[j]%2==0 && arr[j+1]%2==1){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flg = false;
                }
            }
            if(flg){break;}
        }
    }

    public static void main4(String[] args) {
        int[] arr ={1,2,3,4,5,6};
        for(int i:arr){
            System.out.print(i+" ");
        }
        System.out.println();
        func2(arr);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }

    static public void transform(int[] arr){
        for(int i=0;i<arr.length;i++){
            arr[i]*=2;
        }
    }

    public static void main3(String[] args) {
//        实现一个方法 transform, 以数组为参数, 循环将数组中的每个元素乘以2, 并设置到对应的数组元素上.
//        例如 原数组为 {1, 2, 3}, 修改之后为 {2, 4, 6}
        int[] arr ={1,2,3};
        for(int i:arr){
            System.out.println(i);
        }
        System.out.println();
        transform(arr);
        for(int i:arr){
            System.out.println(i);
        }
    }

    public static void main2(String[] args) {
        int[][] array = {{1,2,3},{4,5,6}};
        System.out.println(Arrays.toString(array));
        System.out.println(Arrays.deepToString(array));
    }


    public static int[] func1 (int[] array){
        int[] ret = new int[array.length];
        int i =0;
        for(int a :array){
            ret[i]=2*a;
            i++;
        }
        return ret;
    }

    public static int binarySearch(int[] array,int key){
        //默认升序
        int left = 0;
        int right = array.length-1;
        while(left<=right){
            int m = (left+right)/2;
            if(array[m]==key) return m;
            else if(array[m]>key) right=m-1;
            else left = m+1;
        }
        return -1;
    }

    public static void main1(String[] args) {
        int[] array = {1,52,31,14,5};
        System.out.println(Arrays.toString(array));
        Arrays.sort(array);
        System.out.println(Arrays.toString(array));
        System.out.println(Arrays.binarySearch(array, 5));
//        System.out.println(binarySearch(array, 5));
//        int[] ret = func1(array);
//        String sret = Arrays.toString(ret);
//        System.out.println(sret);

    }
}
