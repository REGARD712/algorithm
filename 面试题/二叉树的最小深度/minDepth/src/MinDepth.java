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
     * dfs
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

}
