import javax.swing.tree.TreeNode;

/**
 * https://leetcode.cn/problems/minimum-depth-of-binary-tree/
 * 二叉树的最小深度
 *
 * @ClassName: MinDepth
 * @Author: JacksonLee
 * @Date: 2026/12/17
 */
public class MinDepth {

    static class TreeNode {
         int val;
         TreeNode left;
         TreeNode right;
         TreeNode() {}
         TreeNode(int val) { this.val = val; }
         TreeNode(int val, TreeNode left, TreeNode right) {
             this.val = val;
             this.left = left;
             this.right = right;
         }
    }

    int ans = Integer.MAX_VALUE;

    /**
     * 自顶向下递归
     * 时间复杂度: O(n)
     * 空间复杂度: O(n)
     *
     * @param root 二叉树的根节点
     * @return int
     */
    public int minDepth(TreeNode root) {
        dfs(root, 0);
        return root == null ? 0 : ans;
    }

    /**
     * dfs
     *
     * @param root 二叉树的根节点
     * @param count 当前深度
     * @return void
     */
    public void dfs(TreeNode root, int count) {
        if (root == null) {
            return;
        }

        count++;
        if (root.left == null && root.right == null) {
            // 遇到叶子节点,更新结果
            ans = Math.min(ans, count);
            // 结束递归
            return;
        }

        dfs(root.left, count);
        dfs(root.right, count);
    }

    /**
     * 最优性剪枝
     *
     * @param root 二叉树的根节点
     * @param count 当前深度
     * @return void
     */
    public void dfsPrune(TreeNode root, int count) {
        if (root == null || ++count >= ans) {
            return;
        }

        // 遇到叶子节点,更新ans
        if (root.left == null && root.right == null) {
            ans = Math.min(ans, count);
            return;
        }

        // 递归左右子树
        dfs(root.left, count);
        dfs(root.right, count);
    }

}
