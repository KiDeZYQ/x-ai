package com.rampage.leetcode;

import java.util.Arrays;

public class FindNUniqueIntegerSumUpToZero1304 {
    public int[] sumZero(int n) {
        /**
         * 最简单的就是一个正数一个负数
         * 使用双指针即可
         */
        int[] res =  new int[n];
        int left = 0;
        int right = n - 1;
        res[left++] = -(n / 2);
        res[right--] = (n / 2);
        while (left < right) {
            res[left] = res[left - 1] + 1;
            res[right] = res[right + 1] - 1;
            left++;
            right--;

        }

        return res;
    }

    public static void main(String[] args) {
        FindNUniqueIntegerSumUpToZero1304 f =  new FindNUniqueIntegerSumUpToZero1304();
        System.out.println(Arrays.toString(f.sumZero(15)));
    }
}
