/**
 * https://leetcode.cn/problems/longest-palindromic-subsequence/
 *
 * @ClassName: LongestPalindromeSubseq
 * @Author: JacksonLee
 * @Date: 2026/12/7
 */
public class LongestPalindromeSubseq {

    /**
     * 动态规划: 回文串问题
     *
     * @param s 输入字符串
     * @return int
     */
    public int longestPalindromeSubseq(String s) {
        // 预处理
        int n = s.length();
        char[] ss = s.toCharArray();

        // 创建状态表
        // dp[i][j]表示s区间[i,j]中所有子序列中最长回文子序列的长度
        int[][] dp = new int[n][n];

        // 填表:从下往上从左往右
        for (int i = n-1; i >= 0; i--) {
            dp[i][i] = 1;
            for (int j = i+1; j < n; j++) {
                if (ss[i] == ss[j]) {
                    dp[i][j] = dp[i+1][j-1] + 2;
                } else {
                    dp[i][j] = Math.max(dp[i][j-1], dp[i+1][j]);
                }
            }
        }

        // 返回结果
        return dp[0][n-1];
    }

}
