package com.rampage.leetcode;

import java.util.*;

public class MaximumSquareAreaByRemovingFencesFromAField2975 {
    public int maximizeSquareArea(int m, int n, int[] hFences, int[] vFences) {
        /**
         * 其实可以分别求得移除横向栅栏和纵向栅栏之后的长和宽的所有可能值，而正方形只要长和宽相等即可，求出最大的正方形边长
         * 即可得到最大面积
         */
        Set<Integer> hLens = getLength(hFences, m);
        Set<Integer> wLens = getLength(vFences, n);
        long maxSize = 0;
        for (Integer hLen : hLens) {
            if (wLens.contains(hLen)) {
                maxSize = Math.max(maxSize, hLen);
            }
        }
        if  (maxSize == 0) {
            return -1;
        }
        return (int) ((maxSize * maxSize) % 1000000007);
    }

    private Set<Integer> getLength(int[] fences, int n) {
        List<Integer> boarders =  new ArrayList<>(fences.length + 2);
        boarders.add(1);
        boarders.add(n);
        for (int fence: fences) {
            boarders.add(fence);
        }
        Collections.sort(boarders);

        Set<Integer> res =  new HashSet<>(boarders.size());
        int len = boarders.size();
        for (int i = 0; i < len; i++) {
            for  (int j = i + 1; j < len; j++) {
                res.add(boarders.get(j) - boarders.get(i));
            }
        }
        return res;
    }
}
