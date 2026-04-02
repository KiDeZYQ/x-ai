package com.rampage.leetcode;

public class FindTheMostFrequentVowelAndConsonant3541 {
    public int maxFreqSum(String s) {
        /**
         * 这题比较简单，直接统计每个字符的出现次数，然后计算元音和非元音的最大次数
         */
        int len = s.length();
        int[] count = new int[26];
        for (int i = 0; i < len; i++) {
            count[s.charAt(i) - 'a']++;
        }

        int maxVowel = 0;
        int maxConsonant = 0;
        for (int i = 0; i < 26; i++) {
            if (i == 0 || i == ('e' - 'a') || i == ('i' - 'a') || i == ('o' - 'a') || i == ('u' - 'a')) {
                maxVowel = Math.max(maxVowel, count[i]);
            } else  {
                maxConsonant = Math.max(maxConsonant, count[i]);
            }
        }

        return maxVowel + maxConsonant;
    }
}
