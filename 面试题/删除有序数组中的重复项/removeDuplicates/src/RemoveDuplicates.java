/**
 * http://leetcode.cn/problems/remove-duplicates-from-sorted-array/
 * 删除有序数组中的重复项
 *
 * @ClassName: RemoveDuplicates
 * @Author: JacksonLee
 * @Date: 2026/12/21
 */
public class RemoveDuplicates {

    /**
     * 双指针
     * 时间复杂度:O(n)
     * 空间复杂度:O(1)
     *
     * @param nums 有序数组
     * @return int
     */
    public int removeDuplicates(int[] nums) {
        // prev用来修改,指向修改后数组的最后一个位置
        int prev = 0;

        // cur遍历原数组
        for (int cur = 0; cur < nums.length; cur++) {
            // 当两个指针所指位置的值不同,将cur的值更新到++prev位置
            if (nums[prev] != nums[cur]) {
                nums[++prev] = nums[cur];
            }
            // 当两个指针所指位置相同,cur++
        }

        // 返回结果:prev的值+1
        return prev + 1;
    }

}
