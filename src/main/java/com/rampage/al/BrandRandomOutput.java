package com.rampage.al;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.*;

public class BrandRandomOutput {
    /**
     * 输入 权重，广告id，
     * 输出 按照权重随机展示广告id
     * 例如 输入广告id A 权重2  广告id B 权重3
     * 输出 1000次 那A大概是400次 B大概是600次
     */
    public static void main(String[] args) {
        List<Brand> brands = new ArrayList<>();
        brands.add(new Brand("A", 2));
        brands.add(new Brand("B", 3));
        BrandRandomOutput brandRandomOutput = new BrandRandomOutput();
        List<String> res = brandRandomOutput.solution(brands, 1000);
        int countA = 0;
        int countB = 0;
        for (String one : res) {
            if ("A".equals(one)) {
                countA++;
            } else {
                countB++;
            }
        }
        System.out.println("A:" + countA + ", B:" + countB);
    }

    public List<String> solution(List<Brand> inputs, int outputCount) {
        int totalWeight = 0;
        // 存储广告key和权重的总大小
        Map<String, Integer> keyIndex =  new HashMap<>();
        for (Brand brand : inputs) {
            // 总权重累加
            totalWeight += brand.getWeight();
            // 某一个key占用的权重
            keyIndex.put(brand.getKey(), keyIndex.getOrDefault(brand.getKey(), 0) + brand.getWeight());
        }

        List<Integer> weightList = new ArrayList<>();
        int curWeight = 0;
        List<String> keys = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : keyIndex.entrySet()) {
            // key的权重开始的下标和key的映射
            keys.add(entry.getKey());
            curWeight += entry.getValue();
            weightList.add(curWeight);
        }

        List<String> res = new ArrayList<>();
        for (int i = 0; i < outputCount; i++) {
            curWeight = new Random().nextInt(totalWeight);
            int index = search(weightList, curWeight);
            res.add(keys.get(index));
            System.out.println("curWeight:" + curWeight + ", index:" + index);
        }

        return res;
    }

    private int search(List<Integer> list, int target) {
        // 查找大于等于target的最小的下标
        int left = 0;
        int right = list.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left;
    }

    @Data
    @AllArgsConstructor
    private static class Brand {
        private String key;

        private Integer weight;
    }
}
