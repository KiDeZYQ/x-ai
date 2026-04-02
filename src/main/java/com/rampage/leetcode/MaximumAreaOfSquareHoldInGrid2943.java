package com.rampage.leetcode;

import java.util.HashSet;
import java.util.Set;

public class MaximumAreaOfSquareHoldInGrid2943 {
    public int maximizeSquareHoleArea(int n, int m, int[] hBars, int[] vBars) {
        /**
         * 跟2975的题目差不多 差异在于这里移除栅栏之后的长度要看连续栅栏的个数，也就是如果 2和4处有栅栏，则移除之后最大长度仅仅是2
         * 如果2/3处有栅栏，则移除之后的最大长度为3
         * 如果不排序的话想要O(n)时间得解，则考虑使用set来实现
         */
        int side = Math.min(maxConsecutiveLength(hBars), maxConsecutiveLength(vBars)) + 1;
        return side * side;
    }

    private int maxConsecutiveLength(int[] vBars) {
        Set<Integer> set = new HashSet<>();
        for (int v : vBars) {
            set.add(v);
        }

        int res = 0;
        for (Integer x : set) {
            // 如果包含x-1，说明x不是连续队列的起点，直接跳过连续队列长度探测
            if (set.contains(x - 1)) {
                continue;
            }
            int y = x + 1;
            while (set.contains(y)) {
                y++;
            }
            res = Math.max(res, y - x);
        }
        return res;
    }
}
