import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.cn/problems/longest-arithmetic-subsequence/
 *
 * @ClassName: LongestArithSeqLength
 * @Author: JacksonLee
 * @Date: 2026/11/30
 */
public class LongestArithSeqLength {

    /**
     * 动态规划:子序列问题
     *
     * @param nums 输入数组
     * @return int
     */
    public int longestArithSeqLength(int[] nums) {
        // 预处理
        int n = nums.length;
        // 用于填表时保存离倒数第二个数最近的数(值与下标绑定)
        Map<Integer, Integer> hash = new HashMap<>();
        hash.put(nums[0], 0);

        // 创建状态表:dp[i][j]表示以i位置和j位置为结尾的所有的子序列中最长的等差数列的长度
        int[][] dp = new int[n][n];

        // 初始化:dp值初始化为2
        for (int[] row : dp) {
            Arrays.fill(row, 2);
        }

        // 填表:先固定倒数第二个数枚举最后一个数
        int ans = 2;
        for (int i = 1; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                // nums[k] = 2*nums[i] - nums[j]
                int b = nums[i], c = nums[j], a = 2*b - c;
                if (hash.containsKey(a)) {
                    int k = hash.get(a);
                    dp[i][j] = dp[k][i] + 1;
                    ans = Math.max(ans, dp[i][j]);
                }
            }
            hash.put(nums[i], i);
        }

        // 返回结果:dp表的最大值
        return ans;
    }

}
