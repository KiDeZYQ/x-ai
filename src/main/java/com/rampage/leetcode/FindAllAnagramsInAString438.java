package com.rampage.leetcode;

import java.util.*;

public class FindAllAnagramsInAString438 {
    public List<Integer> findAnagrams(String s, String p) {
        CharMather charMather = new CharMather(p);
        int left = 0;
        int right = 0;
        List<Integer> res = new ArrayList<>();
        int n =  s.length();
        while (right < n) {
            while (!charMather.matches() && right < n) {
                charMather.removeChar(s.charAt(right++));
            }
            if (charMather.matches() && right - left == p.length()) {
                res.add(left);
            }
            charMather.addChar(s.charAt(left++));
        }
        // 此时可能left再往右移能有结果
        while (left < right) {
            if (charMather.matches() && right - left == p.length()) {
                res.add(left);
            }
            charMather.addChar(s.charAt(left++));
        }
        return res;
    }

    static class CharMather {
        Map<Character, Integer> charCount = new HashMap<>();


        public CharMather(String s) {
            for  (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                charCount.put(c, charCount.getOrDefault(c, 0) + 1);
            }
        }

        public void addChar(char c) {
            if (!charCount.containsKey(c)) {
                return;
            }
            charCount.put(c, charCount.get(c) + 1);
        }

        public void removeChar(char c) {
            if  (!charCount.containsKey(c)) {
                return;
            }
            charCount.put(c, charCount.get(c) - 1);
        }

        public boolean matches() {
            for (Integer count : charCount.values()) {
                if  (count > 0) {
                    return false;
                }
            }

            return true;
        }

    }

    public static void main(String[] args) {
        FindAllAnagramsInAString438 find = new FindAllAnagramsInAString438();
        System.out.println(find.findAnagrams("cbaebabacd", "abc"));
        System.out.println(find.findAnagrams("abab", "ab"));
        System.out.println(find.findAnagrams("aa", "a"));
        System.out.println(find.findAnagrams("a", "a"));
        System.out.println(find.findAnagrams("a", "aa"));
        System.out.println(find.findAnagrams("baa", "aa"));
    }
}
