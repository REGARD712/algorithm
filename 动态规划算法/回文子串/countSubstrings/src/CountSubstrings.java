/**
 * https://leetcode.cn/problems/palindromic-substrings/
 *
 * @ClassName: CountSubstrings
 * @Author: JacksonLee
 * @Date: 2026/12/2
 */
public class CountSubstrings {

    /**
     * 动态规划:回文串问题
     *
     * @param s 输入字符串
     * @return int
     */
    public int countSubstrings(String s) {
        // 预处理
        int n = s.length();
        char[] ss = s.toCharArray();

        // 创建状态表
        // dp[i][j]表示子串[i,j]是否是回文子串
        boolean[][] dp = new boolean[n][n];

        // 填表:从下往上,从左往右填
        int ans = 0;
        for (int i = n-1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (ss[i] == ss[j]) {
                    dp[i][j] = i + 1 >= j || dp[i + 1][j - 1];
                }
                if (dp[i][j]) {
                    ans++;
                }
            }
        }

        // 返回结果:dp表中值为true的个数
        return ans;
    }

}
