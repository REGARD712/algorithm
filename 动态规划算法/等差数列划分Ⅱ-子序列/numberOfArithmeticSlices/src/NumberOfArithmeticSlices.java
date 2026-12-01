import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * https://leetcode.cn/problems/arithmetic-slices-ii-subsequence/
 *
 * @ClassName: NumberOfArithmeticSlices
 * @Author: JacksonLee
 * @Date: 2026/12/1
 */
public class NumberOfArithmeticSlices {

    /**
     * 动态规划: 子序列问题
     *
     * @param nums 输入数组
     * @return int
     */
    public int numberOfArithmeticSlices(int[] nums) {
        // 预处理
        int n = nums.length;
        // 哈希表绑定<nums[iₙ],<i₁,i₂,...,iₙ>>
        Map<Long, List<Integer>> hash = new HashMap<>();
        for (int i = 0; i < n; i++) {
            long num = (long) nums[i];
            if (!hash.containsKey(num)) {
                hash.put(num, new ArrayList<>());
            }
            hash.get(num).add(i);
        }

        // 创建状态表
        // dp[i][j]表示以i位置和j位置为结尾的所有子序列中等差子序列的数目
        int[][] dp = new int[n][n];

        // 填表:先固定最后一个数再枚举倒数第二个数
        int ans = 0;
        for (int j = 2; j < n; j++) {
            for (int i = 1; i < j; i++) {
                // nums[k] = 2*nums[i] - nums[j]
                long a = 2L*nums[i] - nums[j];
                if (hash.containsKey(a)) {
                    for (int k : hash.get(a)) {
                        if (k < i) {
                            dp[i][j] += dp[k][i] + 1;
                        } else {
                            break;
                        }
                    }
                }
                ans += dp[i][j];
            }
        }

        // 返回结果:dp表中所有值之和
        return ans;
    }

}
