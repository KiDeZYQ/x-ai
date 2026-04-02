package com.rampage.leetcode;

public class SeparateSquaresI3453 {
    public double separateSquares(int[][] squares) {
        /**
         * leetcode 的解法，先求得整个正方形的面积和，然后利用二分查找法去求截取的y值
         */
        double minY = Double.MAX_VALUE;
        double maxY = Double.MIN_VALUE;
        double totalArea = 0;
        for (int[] square : squares) {
            double y = square[1];
            minY = Math.min(minY, y);
            maxY = Math.max(maxY, y + square[2]);
            // 这个一定要用double
            totalArea += (double) (square[2] * square[2]);
        }
        double eps = 1e-5;
        while (Math.abs(maxY - minY) > eps) {
            double mid = (minY + maxY) / 2;
            if (check(mid, squares, totalArea)) {
                maxY = mid;
            } else {
                minY = mid;
            }
        }
        return maxY;
    }

    private boolean check(double mid, int[][] squares, double totalArea) {
        double area = 0;
        for (int[] square : squares) {
            int y = square[1];
            int l =  square[2];
            if (y < mid) {
                area += (double) l * Math.min(mid - y, (double) l);
            }
        }
        return area >= totalArea / 2;
    }
}
