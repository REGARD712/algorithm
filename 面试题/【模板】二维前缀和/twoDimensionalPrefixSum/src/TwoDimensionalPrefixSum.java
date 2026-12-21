import java.util.Scanner;

/**
 * https://www.nowcoder.com/practice/99eb8040d116414ea3296467ce81cbbc?tpId=230
 * 【模板】二维前缀和
 *
 * @ClassName: TwoDimensionalPrefixSum
 * @Author: JacksonLee
 * @Date: 2026/12/21
 */
public class TwoDimensionalPrefixSum {

    /**
     * 二维前缀和
     * 时间复杂度：O(n*m)+O(q)
     * 空间复杂度：O(n*m)
     *
     * @param args
     * @return void
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(), m = in.nextInt(), q = in.nextInt();

        // 1. 输入原矩阵
        int[][] arr = new int[n+1][m+1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                arr[i][j] = in.nextInt();
            }
        }

        // 2. 预处理前缀和矩阵
        // dp[i][j]表示左上角[1,1]到右下角[i,j]内的所有数之和
        long[][] dp = new long[n+1][m+1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                dp[i][j] = dp[i-1][j] + dp[i][j-1] + arr[i][j] - dp[i-1][j-1];
            }
        }

        // 3. 使用前缀和矩阵解决
        while (q != 0) {
            int x1 = in.nextInt(), y1 = in.nextInt(), x2 = in.nextInt(), y2 = in.nextInt();
            long ans = dp[x2][y2] - dp[x1-1][y2] - dp[x2][y1-1] + dp[x1-1][y1-1];
            System.out.println(ans);
            q--;
        }
    }

}
