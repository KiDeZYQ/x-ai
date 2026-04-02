package com.rampage.leetcode;

public class MinimumOperationsToMakeArrayElementsZero3495 {

    private static long[] fourPow = new long[26];

    private static long[] divideCount = new long[27];

    static {
        // 初始化4的n次方数组
        fourPow[0] = 1;
        for  (int i = 1; i < 26; i++) {
            fourPow[i] = fourPow[i - 1] * 4;
        }

        // divideCount[i]初始化到4的i+1次方为止需要除以4的总次数
        divideCount[1] = 3;
        long count = 3; // 统计4的i-1到4的i次方的元素的个数
        for (int i = 2; i < 27; i++) {
            // 两个4的次方之间元素的个数其实每次都是翻4倍
            count *= 4;
            divideCount[i] = count * i;
        }
        // 如果想快速得到总的次数，需要将divideCount转换成前缀和数组
        for  (int i = 1; i < 27; i++) {
            divideCount[i] += divideCount[i - 1] ;
        }

    }

    public long minOperations(int[][] queries) {
        /**
         * 通过模拟发现：每次选择最大操作次数能为0的数和最小操作次数为0的数为一组，
         * 会能够使得最终操作数最少
         * 现在是如何求得每一组的最小操作数呢
         * 我们发现这么操作之后，整个数组除以4的操作次数减2
         * 另外不难发现如果一个数n >= 4 ^ m, 则n需要除以4的次数为 m + 1
         * 考虑预处理增加处理速度 而一个数是4的多少次方，每次往右移动两位，看什么时候为0
         */
        long res = 0;
        for (int[] query : queries) {
            int startPow = getFourPow(query[0]);
            int endPow = getFourPow(query[1]);
            long total = 0;
            if (startPow == endPow) {
                total = (long) (query[1] - query[0] + 1) * endPow;
            } else {
                // startPow 和 endPow 之间的所有数需要除以4的总次数为
                total = divideCount[endPow - 1] - divideCount[startPow];
                // 加上开始元素到 fourPow[startPow]之间元素需要除以4的总次数
                total += (fourPow[startPow] - query[0]) * startPow;
                // 加上  fourPow[endPow-1] 到 query[1] 之间的元素需要除以4的总次数
                total += (query[1] - fourPow[endPow - 1] + 1) * endPow;
            }


            res += (total + 1) / 2;
        }

        return res;
    }

    private int getFourPow(int num) {
        int count = 0;
        while (num > 0) {
            num >>= 2;
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        MinimumOperationsToMakeArrayElementsZero3495 m = new MinimumOperationsToMakeArrayElementsZero3495();
        System.out.println(m.minOperations(new int[][]{{1,2}, {2, 4}}));
        System.out.println(m.minOperations(new int[][]{{1,2}, {2, 16}}));
    }
}
