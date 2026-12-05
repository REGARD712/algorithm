/**
 * https://leetcode.cn/problems/palindrome-partitioning-iv/
 *
 * @ClassName: CheckPartitioning
 * @Author: JacksonLee
 * @Date: 2026/12/5
 */
public class CheckPartitioning {

    /**
     * 动态规划：回文串问题
     *
     * @param s 输入字符串
     * @return boolean
     */
    public boolean checkPartitioning(String s) {
        // 预处理
        int n = s.length();
        char[] ss = s.toCharArray();

        // 创建dp表
        boolean[][] dp = new boolean[n][n];

        // 填表
        for (int i = n-1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (ss[i] == ss[j]) {
                    dp[i][j] = i+1 < j ? dp[i+1][j-1] : true;
                }
            }
        }

        // 枚举所有字符串:验证三段子串是否均为回文子串,都满足就返回true
        for (int i = 1; i < n-1; i++) {
            for (int j = i; j < n-1; j++) {
                if (dp[0][i-1] && dp[i][j] && dp[j+1][n-1]) {
                    return true;
                }
            }
        }

        // 返回结果false
        return false;
    }

}
