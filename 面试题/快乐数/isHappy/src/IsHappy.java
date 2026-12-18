/**
 * https://leetcode.cn/problems/happy-number/
 * 快乐数
 *
 * @ClassName: IsHappy
 * @Author: JacksonLee
 * @Date: 2026/12/18
 */
public class IsHappy {

    /**
     * 双指针-快慢指针
     * 时间复杂度：O(log)
     * 空间复杂度：O(1)
     *
     * @param n 输入的整数
     * @return boolean
     */
    public boolean isHappy(int n) {
        int slow = n, fast = isHappyNum(n);

        while (slow != fast) {
            slow = isHappyNum(slow);
            fast = isHappyNum(isHappyNum(fast));
        }

        return (slow == 1) ? true : false;
    }

    public int isHappyNum(int n) {
        int temp = 0, ans = 0;

        while (n > 0) {
            temp = n % 10;
            n /= 10;
            ans += temp * temp;
        }

        return ans;
    }

}
