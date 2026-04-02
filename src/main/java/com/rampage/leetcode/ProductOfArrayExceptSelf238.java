package com.rampage.leetcode;

public class ProductOfArrayExceptSelf238 {
    public int[] productExceptSelf(int[] nums) {
        /**
         * 需要注意的是题目只保证answer数组的值在int范围内，但是不保证nums所有元素的乘积在int范围内，所以之前想的是将所有
         * 元素相乘的积保存在一个数中，然后answer[i] = totalProduct / nums[i] 不行
         * 考虑将nums[i]之外的数的乘积分为左侧和右侧两部分。首先用answer[i]存储nums[i]左侧数的乘积， 然后再从后往前遍历nums，以一个
         * 固定值R标识右侧数的乘积不断迭代，求得最终解
         */
        int n = nums.length;
        int[] answer = new int[n];
        answer[0] = 1;
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * nums[i - 1];
        }
        int r = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= r;
            r *= nums[i];
        }
        return answer;
    }
}
