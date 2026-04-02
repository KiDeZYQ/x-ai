package com.rampage.leetcode;

public class MaximumProductOfSplittedBinaryTree1339 {

    private int total;

    private long ans;

    public int maxProduct(TreeNode root) {
        /**
         * 按照leetcode思路，先求整颗树的元素的和total，然后再通过dfs求得每颗子树的和s1，两个子树的和的乘积即为
         * (total-s1) * s1
         */
        total = dfs1(root);
        ans = 0;
        dfs2(root);
        return (int) (ans % 1000000007);
    }

    private int dfs2(TreeNode root) {
        if (root == null) return 0;
        int s1 = root.val + dfs2(root.left) + dfs2(root.right);
        ans = Math.max(ans, (long) (total - s1) * s1);
        return s1;
    }

    private int dfs1(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return root.val  +  dfs1(root.left) + dfs1(root.right);
    }

}
