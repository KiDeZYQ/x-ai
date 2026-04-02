package com.rampage.leetcode;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class VowelSpellChecker966 {
    public String[] spellchecker(String[] wordlist, String[] queries) {
        /**
         * 首先理解题目要求的四个优先级规则：
         * 1. 如果存在完全匹配的字符串，则输出该字符串
         * 2. 如果存在仅大小写不一致的则输出第一个满足的
         * 3. 如果存在仅替换元音字符后即相等的则输出第一个满足的
         * 4. 1/2/3都不满足，则输出空字符串
         *
         * 可以用三个辅助map来实现
         * 第一个map以原始的word作为key value都写死为1
         * 第二个map将原始的字符串都转换成小写然后，以转换为小写的后的word作为key，原word作为value
         * 第三个map将原始字符串转换成小写，然后再将元音字母全部替换成1（原字符串中不会出现的字符）作为key，原word作为value
         * 因为如果满足是要返回第一个，所以按照从后往前的顺序进行遍历
         */
        Map<String, Boolean> originalMap = new HashMap<>();
        Map<String, String> lowerCaseMap = new HashMap<>();
        Map<String, String> vowelReplaceMap = new HashMap<>();
        int len = wordlist.length;
        for (int i = len - 1; i >= 0; i--) {
            String word = wordlist[i];
            originalMap.put(word, true);
            String lowerCaseWord = word.toLowerCase();
            lowerCaseMap.put(lowerCaseWord, word);
            vowelReplaceMap.put(vowelReplace(lowerCaseWord), word);
        }

        len =  queries.length;
        String[] res = new String[len];
        for (int i = 0; i < len; i++) {
            String word = queries[i];
            String lowerCaseWord = word.toLowerCase();
            if (originalMap.containsKey(word)) {
                res[i] = word;
            } else if  (lowerCaseMap.containsKey(lowerCaseWord)) {
                res[i] = lowerCaseMap.get(lowerCaseWord);
            } else res[i] = vowelReplaceMap.getOrDefault(vowelReplace(lowerCaseWord), "");
        }

        return res;
    }

    private String vowelReplace(String word) {
        // 首先转换成小写
        char[] arr = word.toCharArray();
        // 其次替换元音字符为1
        int len = arr.length;
        for (int i = 0; i < len; i++) {
            if (arr[i] == 'a' || arr[i] == 'e' || arr[i] == 'i' || arr[i] == 'o' || arr[i] == 'u') {
                arr[i] = '1';
            }
        }
        return new String(arr);
    }
}
