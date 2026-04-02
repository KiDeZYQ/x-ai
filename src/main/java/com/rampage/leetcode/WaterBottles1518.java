package com.rampage.leetcode;

public class WaterBottles1518 {
    public int numWaterBottles(int numBottles, int numExchange) {
        int res = 0;
        int left = numBottles;
        int emptyBottles = 0;
        while (left > 0) {
            res += left;
            int temp = (left + emptyBottles) / numExchange;
            emptyBottles = (left + emptyBottles) % numExchange;
            left = temp;
        }

        return res;
    }

    public static void main(String[] args) {
        WaterBottles1518 waterBottles = new WaterBottles1518();
        System.out.println(waterBottles.numWaterBottles(9, 3));
        System.out.println(waterBottles.numWaterBottles(15, 4));
        System.out.println(waterBottles.numWaterBottles(10, 3));
    }
}
