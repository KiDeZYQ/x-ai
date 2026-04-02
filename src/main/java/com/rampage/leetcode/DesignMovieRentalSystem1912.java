package com.rampage.leetcode;

import java.util.*;

public class DesignMovieRentalSystem1912 {
    public static void main(String[] args) {
        MovieRentingSystem  m = new MovieRentingSystem(10, new int[][] {
                {4,374,55},
                {1,6371,21},
                {8,3660,24},
                {1,56,32},
                {5,374,71},
                {3,4408,36},
                {6,9322,73},
                {6,9574,92},
                {8,7834,62},
                {2,6084,27},
                {7,3262,89},
                {2,8959,53},
                {0,3323,41},
                {6,6565,45},
                {0,4239,20}
        });
        m.rent(0, 4239);
        m.drop(0, 4239);
        m.rent(3, 4408);
        m.rent(2, 6084);
        m.rent(0, 4239);
        m.drop(0, 4239);
        m.search(9346);
        System.out.println(m.report());
        m.rent(6, 9322);
        m.search(8698);
    }
}


class MovieRentingSystem {

    /**
     * 存储未出租的电影
     * 依次为：电影、价格、门店
     */
    private Map<Integer, TreeMap<Integer, TreeSet<Integer>>> unRentals = new HashMap<>();

    /**
     * 存储已出租的电影
     * 依次为：价格、门店、电影
     */
    private Map<Integer, TreeMap<Integer, TreeSet<Integer>>> rentals = new TreeMap<>();

    /**
     * 存储每个商店电影价格的映射
     */
    private Map<String, Integer> shopMoivePriceMap = new HashMap<>();

    public MovieRentingSystem(int n, int[][] entries) {
        for  (int[] entry : entries) {
            /**
             * entries[i] = [shopi, moviei, pricei]
             */
            unRentals.computeIfAbsent(entry[1], k -> new TreeMap<>()).computeIfAbsent(entry[2], k -> new TreeSet<>()).add(entry[0]);

            shopMoivePriceMap.put(getKey(entry[0], entry[1]), entry[2]);
        }
    }

    private String getKey(int shop, int movie) {
        return shop + "-" + movie;
    }

    public List<Integer> search(int movie) {
        TreeMap<Integer, TreeSet<Integer>> map = unRentals.get(movie);
        if (map == null || map.isEmpty()) {
            return Collections.emptyList();
        }
        List<Integer> res = new ArrayList<>();
        // 此时按照价格遍历下面的map
        for  (Map.Entry<Integer, TreeSet<Integer>> entry : map.entrySet()) {
            // 这里面的shop是同价格按照shop从小到大排序的
            for (Integer shop : entry.getValue()) {
                res.add(shop);
                if (res.size() == 5) {
                    return res;
                }
            }
        }

        return  res;
    }

    public void rent(int shop, int movie) {
        // 获取到价格和店铺的映射
        TreeMap<Integer, TreeSet<Integer>> map = unRentals.get(movie);
        // 快速找到门店影片的价格，然后找到对应的未出租门店列表移除
        Integer price = shopMoivePriceMap.get(getKey(shop, movie));
        TreeSet<Integer> shops =  map.getOrDefault(price, new TreeSet<>());
        shops.remove(shop);

        // 添加已出租的map
        rentals.computeIfAbsent(price, k -> new TreeMap<>()).computeIfAbsent(shop, k -> new TreeSet<>()).add(movie);

    }

    public void drop(int shop, int movie) {
        // 快速找到门店影片的价格，然后找到对应的未出租门店列表移除
        Integer price = shopMoivePriceMap.get(getKey(shop, movie));
        TreeMap<Integer, TreeSet<Integer>> shops =  rentals.get(price);
        TreeSet<Integer> movies = shops.get(shop);
        movies.remove(movie);

        // 添加已出租的map
        unRentals.computeIfAbsent(movie, k -> new TreeMap<>()).computeIfAbsent(price, k -> new TreeSet<>()).add(shop);
    }

    public List<List<Integer>> report() {
        if (rentals.isEmpty()) {
            return Collections.emptyList();
        }
        List<List<Integer>> res = new ArrayList<>();
        for  (Map.Entry<Integer, TreeMap<Integer, TreeSet<Integer>>> entry : rentals.entrySet()) {
            for (Map.Entry<Integer, TreeSet<Integer>> shop : entry.getValue().entrySet()) {
                for (int movie : shop.getValue()) {
                    res.add(Arrays.asList(shop.getKey(), movie));
                    if (res.size() == 5) {
                        return res;
                    }
                }
            }
        }

        return res;
    }
}