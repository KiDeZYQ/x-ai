package com.rampage.leetcode;

public class MinimumASCIIDeleteSumForTwoStrings712 {
    public int minimumDeleteSum(String s1, String s2) {
        /**
         * 使用动态规划，令 dp[i][j] 表示 s1[0,i)与s2[0,j)匹配时需要删除的最小值
         * 则易得dp[0][0] = 0
         * 其他
         * 1. 当i=0,j>0时， dp[0][j] = dp[0][j-1] + s2.charAt(j-1)
         * 2. 当j=0,i>0时，dp[i][0] = dp[i-1][0] + s1.charAt(i-1)
         * 3. 当i>0且j>0时，
         *      如果 s1.charAt[i-1] == s2.charAt[j-1], 则 dp[i][j] = dp[i-1][j-1]
         *      如果不相等，则分两种情况：
         *      第一种s1[0,i-1)和s2[0,j)匹配，此时需要删除s1.charAt(i-1) 即 dp[i][j] = dp[i-1][j] + s1.charAt(i-1)
         *      第二种 dp[i][j] = dp[i][j-1] + s2.charAt(j-1)
         *
         */
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            dp[i][0] = dp[i - 1][0] + s1.codePointAt(i - 1);
        }
        for (int i = 1; i <= n; i++) {
            dp[0][i] = dp[0][i - 1] + s2.codePointAt(i - 1);
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.min(dp[i - 1][j] + s1.codePointAt(i - 1), dp[i][j - 1] +  s2.codePointAt(j - 1)) ;
                }
            }
        }
        return dp[m][n];
    }

    public static void main(String[] args) {
        MinimumASCIIDeleteSumForTwoStrings712 obj = new MinimumASCIIDeleteSumForTwoStrings712();
        System.out.println(obj.minimumDeleteSum("abcd", "abcde"));
        System.out.println(obj.minimumDeleteSum("sea", "eat"));
        System.out.println(obj.minimumDeleteSum("delete", "leet"));
    }
}
