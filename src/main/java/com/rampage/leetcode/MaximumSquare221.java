package com.rampage.leetcode;

public class MaximumSquare221 {
    public int maximalSquare(char[][] matrix) {
        /**
         * 其实和85题思路基本一致
         * 1. 定义一个height数组， 分别统计以对应行 row 为底时当前已累计的高度
         * 2. 再针对每一行处理完成之后的height统计出现的正方形最大边长
         */
        int n = matrix[0].length;
        int[] height = new int[n + 1]; // 注意这里定义height的长度为n+1,默认最后一个元素为0，使得后续的单调递增栈能有一个结束的哨兵元素0
        int maxSide = 0; // 定义最大边长
        for (char[] row : matrix) {
            for (int i = 0; i < n; i++) {
                if (row[i] == '1') {
                    height[i]++;
                } else {
                    height[i] = 0;
                }
            }

            maxSide = Math.max(maxSide, getMaxSquareSideLength(height));
        }
        return maxSide * maxSide;
    }

    private int getMaxSquareSideLength(int[] height) {
        /**
         * 这里是算法的关键，通过单调递增栈来实现
         * 利用数组来实现单调递增栈，通过最左侧元素存储下标为-1来作为哨兵
         * 当碰到栈顶元素>= 当前遍历到的元素时， 求以栈顶元素为最大边长时的正方形最大边长度
         */
        int n = height.length;
        int[] stack = new int[n];
        int top = -1; // 栈顶指针
        stack[++top] = -1;
        int ans = 0;
        for (int right = 0; right < n; right++) {
            while (top > 0 && height[stack[top]] >= height[right]) {
                int i = stack[top]; // 组成矩形的最小高度
                int left = stack[--top];    // 以height[i]为最小高度时左侧第一个小于height[i]的点
                ans = Math.max(ans, Math.min(height[i], right - left - 1));
            }
        }
        return ans;
    }
}
