import java.util.Arrays;

/**
 * https://leetcode.cn/problems/distinct-subsequences/
 *
 * @ClassName: NumDistinct
 * @Author: JacksonLee
 * @Date: 2026/12/11
 */
public class NumDistinct {

    /**
     * 动态规划: 不同的子序列
     *
     * @param s 字符串s
     * @param t 目标字符串t
     * @return int
     */
    public int numDistinct(String s, String t) {
        // 预处理
        int n = s.length(), m = t.length();

        // 创建状态表
        // dp[i][j]表示在s区间[0,i]的所有子序列中t区间[0,j]子串的个数
        int[][] dp = new int[m+1][n+1];

        // 初始化:将dp[0][j]初始化为1
        Arrays.fill(dp[0], 1);

        // 填表:从上往下从左往右
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                dp[i][j] = dp[i][j-1];
                if (t.charAt(i-1) == s.charAt(j-1)) {
                    dp[i][j] += dp[i-1][j-1];
                }
            }
        }

        // 返回结果
        return dp[m][n];
    }

}
