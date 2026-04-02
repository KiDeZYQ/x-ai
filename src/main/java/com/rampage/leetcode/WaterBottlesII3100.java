package com.rampage.leetcode;

public class WaterBottlesII3100 {
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        /**
         * 这个思路和1518基本是一致的，还是要模拟，唯一的区别在于一旦拿空瓶换酒之后，下次换酒的空瓶数量就得加1
         * 还有一个点就是每次换酒只能换一瓶
         */
        int res = 0;
        int emptyBottles = 0;
        while (numBottles > 0 || emptyBottles >= numExchange) {
            // 有酒则喝酒
            if (emptyBottles >= numExchange) {
                // 没酒则换瓶
                emptyBottles -=  numExchange;
                numBottles++;
                numExchange++;

            } else {
                // 喝掉n瓶酒，增加n个空瓶
                res += numBottles;
                emptyBottles += numBottles;
                numBottles = 0;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        WaterBottlesII3100  waterBottles = new WaterBottlesII3100();
        System.out.println(waterBottles.maxBottlesDrunk(10, 3));
        System.out.println(waterBottles.maxBottlesDrunk(13, 6));
    }
}
