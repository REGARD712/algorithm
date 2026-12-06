import java.util.Arrays;

/**
 * https://leetcode.cn/problems/palindrome-partitioning-ii/
 *
 * @ClassName: MinCut
 * @Author: JacksonLee
 * @Date: 2026/12/6
 */
public class MinCut {

    /**
     * 动态规划: 回文串问题
     *
     * @param s 输入字符串
     * @return int
     */
    public int minCut(String s) {
        // 预处理
        int n = s.length();
        char[] ss = s.toCharArray();
        // isPalind[i][j]表示s在[i,j]的子串是回文子串
        boolean[][] isPalind = new boolean[n][n];
        // 预处理isPalind表
        for (int i = n-1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (ss[i] == ss[j]) {
                    isPalind[i][j] = i+1 < j ? isPalind[i+1][j-1] : true;
                }
            }
        }

        // 创建dp表
        // dp[i]表示[0,i]区间上的最长子串最少的分割次数
        int[] dp = new int[n];

        // 初始化:将dp表所有值初始化为无穷大
        Arrays.fill(dp, Integer.MAX_VALUE);

        // 填表
        for (int i = 0; i < n; i++) {
            if (isPalind[0][i]) {
                dp[i] = 0;
            } else {
                for (int j = 1; j <= i; j++) {
                    if (isPalind[j][i]) {
                        dp[i] = Math.min(dp[j-1]+1, dp[i]);
                    }
                }
            }
        }

        // 返回结果:dp表最后一个位置的值
        return dp[n-1];
    }

}
