/**
 * https://leetcode.cn/problems/minimum-operations-to-reduce-x-to-zero/
 * 谷歌-2024-开发、字节跳动-2024-开发
 *
 * @ClassName: MinOperations
 * @Author: JacksonLee
 * @Date: 2026/12/12
 */
public class MinOperations {

    /**
     * 滑动窗口
     * 时间复杂度：O(n)
     * 空间复杂度：O(1)
     *
     * @param nums 输入数组
     * @param x 目标值
     * @return int
     */
    public int minOperations(int[] nums, int x) {
        int n = nums.length, left = 0, right = 0;
        int sum = 0, target = 0, len = -1;

        for (int num : nums) {
            target += num;
        }
        target -= x;
        // 当x比数组中元素总和大，target为负数，返回-1
        if (target < 0) {
            return -1;
        }

        while (right < n) {
            sum += nums[right];  // 进窗口

            // sum大于target，需要出窗口
            while (sum > target) {
                sum -= nums[left++];
            }
            // sum等于target，更新结果
            if (sum == target) {
                len = Math.max(len,right - left + 1);
            }
            // sum小于target，需要继续进窗口
            right++;
        }

        // 返回最终结果
        return len==-1 ? len : (n - len);
    }

}
