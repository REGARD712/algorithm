import java.util.HashMap;
import java.util.Map;

/**
 * https://leetcode.cn/problems/two-sum/?envType=problem-list-v2&envId=array
 *
 * @ClassName: TwoSum
 * @Author: JacksonLee
 * @Date: 2026/12/12
 */
public class TwoSum {

    /**
     * 暴力枚举
     *
     * @param nums 数组
     * @param target 目标值
     * @return int
     */
    public int[] twoSum1(int[] nums, int target) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if (nums[i]+nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }

        return new int[0];
    }

    /**
     * 哈希表
     *
     * @param nums 数组
     * @param target 目标值
     * @return int
     */
    public int[] twoSum2(int[] nums, int target) {
        Map<Integer, Integer> hash = new HashMap<>();

        for (int j = 0; j < nums.length; j++) {
            if (hash.containsKey(target - nums[j])) {
                return new int[]{hash.get(target - nums[j]), j};
            }
            hash.put(nums[j], j);
        }

        return new int[0];
    }

}
