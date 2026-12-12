import java.util.*;

/**
 * https://leetcode.cn/problems/third-maximum-number/
 * 亚马逊-2024-开发
 *
 * @ClassName: ThirdMax
 * @Author: JacksonLee
 * @Date: 2026/12/12
 */
public class ThirdMax {

    /**
     * Set去重+排序
     * 时间复杂度：O(nlogn)
     * 空间复杂度：O(n)
     *
     * @param nums 数组
     * @return int
     */
    public int thirdMax1(int[] nums) {
        Set<Integer> hash = new HashSet<>();

        for (int num : nums) {
            hash.add(num);
        }

        List<Integer> list = new ArrayList<>(hash);
        Collections.sort(list);

        int n = list.size();
        return n<3 ? list.get(n-1) : list.get(n-3);
    }

    /**
     * 有限变量遍历
     * 时间复杂度：O(n)
     * 空间复杂度：O(1)
     *
     * @param nums 数组
     * @return int
     */
    public int thirdMax2(int[] nums) {
        long max = -Long.MAX_VALUE, subMax = max, thirdMax = max;

        for (int num : nums) {
            if (num > max) {
                thirdMax = subMax;
                subMax = max;
                max = num;
            } else if (num<max && num>subMax) {
                thirdMax = subMax;
                subMax = num;
            } else if (num<subMax && num>thirdMax) {
                thirdMax = num;
            }
        }

        return thirdMax!=-Long.MAX_VALUE ? (int) thirdMax : (int) max;
    }

}
