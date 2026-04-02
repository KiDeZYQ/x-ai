package com.rampage.leetcode;

public class MaxDotProductOfTwoSubsequences1458 {
    public int maxDotProduct(int[] nums1, int[] nums2) {
        /**
         * leetcode的解法： 利用动态规划，定义dp[i][j] 表示nums1[0-i] nums2[0-j]的点积最大值
         * 则易得题目所求解为 dp[m-1][n-1] m = nums1.length; n = nums2.length;
         * 状态转移方程：
         * 1. 如果仅取 nums1[i] 和 nums2[j] 则为 nums1[i]*nums2[j]
         * 2. 前面最大的点积再加上取nums1[i]和nums2[j] 则为： dp[i-1][j-1] + nums1[i]*nums2[j]
         * 3. nums1取前i-1个，nums2取前j个  此时为： dp[i-1][j]
         * 4. nums1取前i个，nums2取前j-1个 此时为： dp[i][j-1]
         * 5. nums1[i]和nums2[j]都不取  此时为： dp[i-1][j-1]  ---- 实际上这种包含在3/4中
         */
        int m = nums1.length;
        int n = nums2.length;
        int[][] dp = new int[m][n];
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                int x = nums1[i] * nums2[j];
                dp[i][j] = x;
                if (i > 0) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - 1][j]);
                }
                if (j > 0) {
                    dp[i][j] = Math.max(dp[i][j], dp[i][j - 1]);
                }
                if (i > 0 && j > 0) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - 1][j - 1] + x);
                }
            }
        }
        return dp[m - 1][n - 1];
    }
}
