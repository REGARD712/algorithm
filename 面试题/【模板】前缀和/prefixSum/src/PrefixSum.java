import java.util.Scanner;

/**
 * https://www.nowcoder.com/practice/acead2f4c28c401889915da98ecdc6bf?tpId=230
 *
 * @ClassName: PrefixSum
 * @Author: JacksonLee
 * @Date: 2026/12/12
 */
public class PrefixSum {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(), m = in.nextInt();

        // 1. 初始数组
        int[] arr = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            arr[i] = in.nextInt();
        }

        // 2. 预处理前缀和数组,为避免出现数据溢出,使用long类型
        long[] sum = new long[n + 1];   // 长度和初始数组一样
        for (int i = 1; i <= n; i++) {
            sum[i] = sum[i - 1] + arr[i];
        }

        // 3. 使用前缀和数组直接求得区间和
        while (m > 0) {
            int l = in.nextInt(), r = in.nextInt();
            long ret = sum[r] - sum[l - 1];
            System.out.println(ret);
            m--;
        }
    }

}
