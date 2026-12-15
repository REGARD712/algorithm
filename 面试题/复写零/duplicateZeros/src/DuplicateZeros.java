/**
 * https://leetcode.cn/problems/duplicate-zeros/
 *
 * @ClassName: DuplicateZeros
 * @Author: JacksonLee
 * @Date: 2026/12/15
 */
public class DuplicateZeros {

    /**
     * 双指针
     * 时间复杂度：O(n)
     * 空间复杂度：O(1)
     *
     * @param arr 输入数组
     * @return void
     */
    public void duplicateZeros(int[] arr) {
        int cur = 0, dest = -1;
        int n = arr.length;

        // 先判断最后复写的位置
        while (cur < n) {
            if (arr[cur] != 0) {
                dest++;
            } else {
                dest += 2;
            }

            // 判断dest是否越界
            if (dest >= n-1) {
                break;
            }
            cur++;
        }

        // 处理特殊情况
        if (dest == n) {
            arr[n-1] = 0;
            cur--;
            dest -= 2;
        }

        // 从后往前复写
        while (cur >= 0) {
            if (arr[cur] != 0) {
                arr[dest--] = arr[cur--];
            } else {
                arr[dest--] = 0;
                arr[dest--] = 0;
                cur--;
            }
        }
    }

}
