package com.rampage.leetcode;

import java.util.Arrays;

public class MoveZero238 {
    public void moveZeroes(int[] nums) {
        int zeroIndex = -1;
        int curIndex = -1;
        int n = nums.length;
        // 找到第一个0
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                zeroIndex = i;
                break;
            }
        }
        // 找到第一个0后面的第一个非0.用来和其进行交换
        for (int i = zeroIndex + 1; i < n; i++) {
            if (nums[i] != 0) {
                curIndex = i;
                break;
            }
        }

        // 注意这个边界判断
        if (zeroIndex < 0 || curIndex < 0) {
            return;
        }

        while (curIndex < n && zeroIndex < curIndex) {
            swap(nums, zeroIndex, curIndex);
            zeroIndex++;
            while (zeroIndex < n && nums[zeroIndex] != 0) {
                zeroIndex++;
            }
            curIndex = zeroIndex + 1;
            while (curIndex < n && nums[curIndex] == 0) {
                curIndex++;
            }
        }
    }

    private void swap(int[] nums, int zeroIndex, int curIndex) {
        int temp = nums[zeroIndex];
        nums[zeroIndex] = nums[curIndex];
        nums[curIndex] = temp;
    }


    public static void main(String[] args) {
        MoveZero238 moveZero238 = new MoveZero238();
        int[] arr = new int[] {0, 1};
        moveZero238.moveZeroes(arr);
        System.out.println(Arrays.toString(arr));
        arr = new int[] {0, 1, 0, 3, 12};
        moveZero238.moveZeroes(arr);
        System.out.println(Arrays.toString(arr));
        arr = new int[] {0, };
        moveZero238.moveZeroes(arr);
        System.out.println(Arrays.toString(arr));
        arr = new int[] {1, 2, 0, 3, 1};
        moveZero238.moveZeroes(arr);
        System.out.println(Arrays.toString(arr));
        arr = new int[] {1, 0, 0};
        moveZero238.moveZeroes(arr);
        System.out.println(Arrays.toString(arr));
    }
}
