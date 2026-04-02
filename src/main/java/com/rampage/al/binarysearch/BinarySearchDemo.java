package com.rampage.al.binarysearch;

public class BinarySearchDemo {
    public static void main(String[] args) {
        /**
         * 给一个递增的整数数组和目标值 target 返回数组中大于target的最小元素位置
         */

        int[] nums = new int[] {2, 5, 7, 8, 10};
        int target = 11;
        // 1: 使用左闭右开来实现
        System.out.println(bs1(nums, target));
        // 2: 使用左闭右闭的方式来实现
        System.out.println(bs2(nums, target));
    }

    private static int bs2(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    private static int bs1(int[] nums, int target) {
        int left = 0;
        int right =  nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
