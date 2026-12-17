import java.util.HashSet;
import java.util.Set;

/**
 * https://leetcode.cn/problems/is-unique-lcci/
 * 判定字符是否唯一
 *
 * @ClassName: IsUnique
 * @Author: JacksonLee
 * @Date: 2026/12/17
 */
public class IsUnique {

    /**
     * 哈希表
     * 时间复杂度：O(n)
     * 空间复杂度：O(n)
     *
     * @param astr 字符串
     * @return boolean
     */
    public boolean isUnique1(String astr) {
        Set<Character> hash = new HashSet<>();

        for (int i = 0; i < astr.length(); i++) {
            char ch = astr.charAt(i);
            if (hash.contains(ch)) {
                return false;
            }
            hash.add(ch);
        }

        return true;
    }

}
