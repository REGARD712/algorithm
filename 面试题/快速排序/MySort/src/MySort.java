/**
 * https://www.nowcoder.com/practice/2baf799ea0594abd974d37139de27896?tpId=196
 * NC140 排序
 *
 * @ClassName: MySort
 * @Author: JacksonLee
 * @Date: 2026/12/15
 */
public class MySort {

    /**
     * 快速排序
     * 时间复杂度: O(nlogn)
     * 空间复杂度: O(logn)
     *
     * @param arr 待排序数组
     * @return int
     */
    public int[] mySort (int[] arr) {
        quickSort(arr, 0, arr.length-1);
        return arr;
    }

    public void quickSort (int[] arr, int start, int end) {
        // 下标范围是否合法
        if (start >= end) {
            return;
        }

        // 划分
        int pivot = patition(arr, start, end);

        // 分别递归以pivot为根的二叉树的左右子树
        quickSort(arr, start, pivot-1);
        quickSort(arr, pivot+1, end);
    }

    public int patition (int[] arr, int left, int right) {
        // 基准值
        int base = arr[left];
        int baseIndex = left;

        while (left < right) {
            // right找比base小的数
            while (left < right && arr[right] >= base) {
                right--;
            }
            // left找比base大的数
            while (left < right && arr[left] <= base) {
                left++;
            }
            // 两个都找到后,互相交换值
            swap(arr, left, right);
        }

        // 当left和right相遇,将该值与基准值交换
        swap(arr, baseIndex, left);

        // 返回pivot
        return left;
    }

    public void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

}
