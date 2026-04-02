package com.rampage.leetcode;

public class FindTheLargestAreaOfSquareInsideTwoRectangles3047 {
    public long largestSquareArea(int[][] bottomLeft, int[][] topRight) {
        /**
         * leetcode思路，通过两重循环，外层i从0到n-1内层j从i+1到n-1，分别判断两个矩形重叠的宽度和高度，
         * 重叠部分最大的正方形的边长应该是宽度和高度的较小值  求得这个重叠部分的最大边长然后再平方 即为题目所求
         */
        int n = bottomLeft.length;
        long maxSide = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int w = Math.min(topRight[i][0], topRight[j][0])
                        - Math.max(bottomLeft[i][0], bottomLeft[j][0]);
                int h = Math.min(topRight[i][1], topRight[j][1])
                        - Math.max(bottomLeft[i][1], bottomLeft[j][1]);
                maxSide = Math.max(maxSide, Math.min(w, h));
            }
        }
        return  maxSide * maxSide;
    }
}
