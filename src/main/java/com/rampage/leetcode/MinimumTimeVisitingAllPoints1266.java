package com.rampage.leetcode;

public class MinimumTimeVisitingAllPoints1266 {
    public int minTimeToVisitAllPoints(int[][] points) {
        /**
         * 其实就是遍历point然后判断需要的最短路径 其实就是
         * x和y的差值的绝对值的较大值
         */
        int[] pre = points[0];
        int ans = 0;
        for (int i = 1; i < points.length; i++) {
            ans += Math.max(Math.abs(points[i][0] - pre[0]), Math.abs(points[i][1] - pre[1]));
            pre = points[i];
        }
        return ans;
    }
}
