package com.rampage.leetcode;

public class RectangleArea223 {
    public int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {
        /**
         * 其实就是矩形面积为x轴重合的长度乘以y轴重合的长度
         */
        int x = Math.min(bx2, ax2) - Math.max(bx1, ax1);
        int y = Math.min(ay2, by2) - Math.max(ay1, by1);
        return (ax2 - ax1) * (ay2 - ay1) + (bx2 - bx1) * (by2 - by1) -  Math.max(x, 0) * Math.max(y,0);
    }
}
