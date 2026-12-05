/**
 * https://leetcode.cn/problems/longest-palindromic-substring/
 *
 * @ClassName: LongestPalindrome
 * @Author: JacksonLee
 * @Date: 2026/12/5
 */
public class LongestPalindrome {

    /**
     * 动态规划: 回文串问题
     *
     * @param s 
     * @return String
     */
    public String longestPalindrome(String s) {
        // 预处理
        int n = s.length();
        char[] ss = s.toCharArray();

        // 创建状态表
        // dp[i][j]表示[i,j]子串是否是回文子串
        boolean[][] dp = new boolean[n][n];

        // 填表
        int ans = 0, begin = 0;
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (ss[i] == ss[j]) {
                    dp[i][j] = (i + 1 < j) ? dp[i + 1][j - 1] : true;
                }
                if (dp[i][j] && j - i + 1 > ans) {
                    ans = j - i + 1;
                    begin = i;
                }
            }
        }

        // 返回结果:dp表中最长的子串
        return s.substring(begin, begin + ans);
    }

}
