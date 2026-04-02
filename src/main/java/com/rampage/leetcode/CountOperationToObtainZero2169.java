package com.rampage.leetcode;

public class CountOperationToObtainZero2169 {
    public int countOperations(int num1, int num2) {
        /**
         * 这题直接用模拟就行了
         */
        int large = Math.max(num1, num2);
        int small = Math.min(num1, num2);
        int res = 0;
        while (large != 0 && small != 0) {
            int sub = large - small;
            large = Math.max(sub, small);
            small = Math.min(sub, small);
            res++;
        }

        return res;
    }
}
