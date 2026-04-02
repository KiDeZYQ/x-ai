package com.rampage.leetcode;

public class MaximumScoreOfAGoodSubarray1793 {
    public int maximumScore(int[] nums, int k) {
        /**
         * 双指针模式，以nums[k]开始，分别定义左右两个指针，同时定义一个区间最小值，开始区间最小值指定为
         * nums[k] 当移动指针不改变区间最小值时则不停左右移动指针，扩大区间宽度，不满足条件时计算区间面积，同时更新下一个最小值
         * 如此以往，直到左右指针都到达边界
         */
        int min = nums[k];
        int n = nums.length;
        int left = k - 1;
        int right = k + 1;
        int ans = 0;
        while (true) {
            while (left >= 0 && nums[left] >= min) {
                left--;
            }
            while (right < n && nums[right] >= min) {
                right++;
            }
            ans = Math.max(ans, (right - left - 1)  * min);
            if (left == -1 && right == n) {
                break;
            }
            min = Math.max(left == - 1 ? -1 : nums[left], right == n ? -1 : nums[right]);
            if (min == -1) {
                break;
            }
        }
        return ans;
    }
}
