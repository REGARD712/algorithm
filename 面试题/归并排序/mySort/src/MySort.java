/**
 * https://www.nowcoder.com/practice/2baf799ea0594abd974d37139de27896?tpId=196
 * 归并排序
 *
 * @ClassName: MySort
 * @Author: JacksonLee
 * @Date: 2026/12/18
 */
public class MySort {

    /**
     * 归并排序
     * 时间复杂度：O(nlogn)
     * 空间复杂度：O(n)
     *
     * @param arr 待排序数组
     * @return int
     */
    public int[] mySort (int[] arr) {
        mergeSort(arr, 0, arr.length-1);
        return arr;
    }

    public void mergeSort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }

        int mid = (start + end) / 2;

        // 分解成两个部分:[start, mid]和[mid+1, end]
        mergeSort(arr, start, mid);
        mergeSort(arr, mid+1, end);

        // 合并
        merge(arr, start, mid, end);
    }

    public void merge(int[] arr, int start, int mid, int end) {
        int[] ans = new int[arr.length];
        int k = 0;

        int formerStart = start;
        int latterStart = mid + 1;

        while (formerStart <= mid && latterStart <= end) {
            if (arr[formerStart] < arr[latterStart]) {
                ans[k++] = arr[formerStart++];
            } else {
                ans[k++] = arr[latterStart++];
            }
        }

        while (formerStart <= mid) {
            ans[k++] = arr[formerStart++];
        }

        while (latterStart <= end) {
            ans[k++] = arr[latterStart++];
        }

        for (int i = 0; i < k; i++) {
            arr[i+start] = ans[i];
        }
    }

}
