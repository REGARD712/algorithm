/**
 * https://leetcode.cn/problems/maximum-subarray/
 * 最大子数组和
 *
 * @ClassName: MaxSubArray
 * @Author: JacksonLee
 * @Date: 2026/12/15
 */
public class MaxSubArray {

    /**
     * 动态规划: 子数组问题
     * 时间复杂度: O(n)
     * 空间复杂度: O(n)
     *
     * @param nums 输入的整数数组
     * @return int
     */
    public int maxSubArray(int[] nums) {
        // 预处理
        int n = nums.length;

        // 创建状态表
        // dp[i]表示以i位置为结尾的所有子数组中的最大和
        int[] dp = new int[n+1];

        // 填表
        int ans = -Integer.MAX_VALUE;
        for (int i = 1; i <= n; i++) {
            dp[i] = Math.max(nums[i-1], dp[i-1]+nums[i-1]);
            ans = Math.max(ans, dp[i]);
        }

        // 返回结果:dp表的最大值
        return ans;
    }

}
