/**
 * https://leetcode.cn/problems/minimum-insertion-steps-to-make-a-string-palindrome/
 *
 * @ClassName: MinInsertions
 * @Author: JacksonLee
 * @Date: 2026/12/8
 */
public class MinInsertions {

    /**
     * 动态规划: 回文串问题
     *
     * @param s 输入字符串
     * @return int
     */
    public int minInsertions(String s) {
        // 预处理
        int n = s.length();
        char[] ss = s.toCharArray();

        // 创建状态表
        // dp[i][j]表示使s区间[i,j]内的子串成为回文串的最少插入次数
        int[][] dp = new int[n][n];

        // 填表:从下往上,从左往右
        for (int i = n-1; i >= 0; i--) {
            for (int j = i+1; j < n; j++) {
                if (ss[i] == ss[j]) {
                    dp[i][j] = dp[i+1][j-1];
                } else {
                    dp[i][j] = Math.min(dp[i][j-1], dp[i+1][j]) + 1;
                }
            }
        }

        // 返回结果
        return dp[0][n-1];
    }

}
