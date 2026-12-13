/**
 * https://leetcode.cn/problems/wildcard-matching/
 *
 * @ClassName: IsMatch
 * @Author: JacksonLee
 * @Date: 2026/12/13
 */
public class IsMatch {

    /**
     * 动态规划
     * 时间复杂度:O(mxn)
     * 空间复杂度:O(mxn)
     *
     * @param s 字符串s
     * @param p 通配符字符串p
     * @return boolean
     */
    public boolean isMatch(String s, String p) {
        // 预处理
        int m = s.length(), n = p.length();

        // 创建状态表:大小为(m+1)x(n+1),为了防止填表时越界访问
        // dp[i][j]表示p字符串在区间[0,j]上的子串是否匹配s字符串在区间[0,i]上的子串
        boolean[][] dp = new boolean[m + 1][n + 1];

        // 初始化
        // 第一列全部初始化为false,表示字符串p为空,创建dp表示已初始化无需手动处理
        // 第一行除了第一个为true,其余都要根据p是否为'*'来讨论
        dp[0][0] = true;
        for (int j = 1; j <= n; j++) {
            if (p.charAt(j-1) == '*') {
                dp[0][j] = true;
            } else {
                break;
            }
        }

        // 填表:从上往下从左往右
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char ch = p.charAt(j-1);
                if (ch >= 'a' && ch <= 'z') {
                    if (s.charAt(i-1) == ch && dp[i-1][j-1]) {
                        dp[i][j] = true;
                    }
                } else if (ch == '?') {
                    dp[i][j] = dp[i-1][j-1];
                } else if (ch == '*') {
                    dp[i][j] = dp[i][j-1] || dp[i-1][j];
                }
            }
        }

        // 返回结果
        return dp[m][n];
    }

}
