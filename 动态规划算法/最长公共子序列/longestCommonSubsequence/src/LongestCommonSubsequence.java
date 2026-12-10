/**
 * https://leetcode.cn/problems/longest-common-subsequence/
 *
 * @ClassName: LongestCommonSubsequence
 * @Author: JacksonLee
 * @Date: 2026/12/9
 */
public class LongestCommonSubsequence {

    /**
     * 动态规划: 最长公共子序列
     *
     * @param text1 第一个字符串
     * @param text2 第二个字符串
     * @return int
     */
    public int longestCommonSubsequence(String text1, String text2) {
        // 预处理
        int m = text1.length(), n = text2.length();
        String s1 = "-" + text1, s2 = "-" + text2;

        // 创建状态表
        // dp[i][j]表示s1的[0,i]区间和s2的[0,j]区间内所有子序列中最长公共子序列的长度
        int[][] dp = new int[m+1][n+1];  // 大小为(m+1)x(n+1),防止填表时越界访问

        // 填表:从上往下从左往右
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i) == s2.charAt(j)) {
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
