import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.cn/problems/length-of-longest-fibonacci-subsequence/
 *
 * @ClassName: LenLongestFibSubseq
 * @Author: JacksonLee
 * @Date: 2026/11/29
 */
public class LenLongestFibSubseq {

    /**
     * 动态规划: 子序列问题
     *
     * @param arr 输入数组
     * @return int
     */
    public int lenLongestFibSubseq(int[] arr) {
        /* 预处理 */
        int n = arr.length;
        // 将arr[i]与下标i绑定
        Map<Integer, Integer> hash = new HashMap<>();
        for (int i = 0; i < n; i++) {
            hash.put(arr[i], i);
        }

        // 创建状态表
        // dp[i][j]表示以i位置和j位置为结尾的所有子序列中最长的斐波那契子序列的长度
        int[][] dp = new int[n][n];

        // 初始化:将dp表所有的值初始化为2
        for (int[] row : dp) {
            Arrays.fill(row, 2);
        }

        // 从上往下填表
        int ans = 2;
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < n; j++) {
                // arr[k] = arr[j] - arr[i]
                int b = arr[i], c = arr[j], a = c-b;
                if (hash.containsKey(a)) {
                    int k = hash.get(a);
                    if (a < b) {
                        dp[i][j] = dp[k][i] + 1;
                    }
                }
                ans = Math.max(ans, dp[i][j]);
            }
        }

        // 返回结果:dp表中的最大值
        return ans < 3 ? 0 : ans;
    }

}
