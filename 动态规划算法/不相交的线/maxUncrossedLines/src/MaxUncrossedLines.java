/**
 * https://leetcode.cn/problems/uncrossed-lines/
 *
 * @ClassName: MaxUncrossedLines
 * @Author: JacksonLee
 * @Date: 2026/12/10
 */
public class MaxUncrossedLines {

    /**
     * 动态规划: 最长公共子序列
     *
     * @param nums1 数组1
     * @param nums2 数组2
     * @return int
     */
    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        // 预处理
        int m = nums1.length, n = nums2.length;

        // 创建状态表(m+1)x(n+1)
        // dp[i][j]表示以nums1在区间[0,i]和nums2在区间[0,j]中所有子序列中公共子序列的长度
        int[][] dp = new int[m+1][n+1];

        // 填表:从上往下从左往右
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (nums1[i-1] == nums2[j-1]) {
                    dp[i][j] = dp[i-1][j-1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }

        // 返回结果
        return dp[m][n];
    }

}
