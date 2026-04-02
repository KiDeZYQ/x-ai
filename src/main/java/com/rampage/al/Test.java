package com.rampage.al;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.*;

public class Test {
    /**
     * 输入 权重，广告id，
     * 输出 按照权重随机展示广告id
     * 例如 输入广告id A 权重2  广告id B 权重3
     * 输出 1000次 那A大概是400次 B大概是600次
     */
    public static void main(String[] args) {
        List<Broad> broads = new ArrayList<>();
        broads.add(new Broad("A", 2));
        broads.add(new Broad("B", 3));
        Test test = new Test();
        List<String> res = test.solution(broads, 1000);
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

    public List<String> solution(List<Broad> inputs, int outputCount) {
        int totalWeight = 0;
        // 存储广告key和权重的总大小
        Map<String, Integer> keyIndex =  new HashMap<>();
        for (Broad broad : inputs) {
            // 总权重累加
            totalWeight += broad.getWeight();
            // 某一个key占用的权重
            keyIndex.put(broad.getKey(), keyIndex.getOrDefault(broad.getKey(), 0) + broad.getWeight());
        }

        List<Integer> weightList = new ArrayList<>();
        // FIXME: 这里可以优化成直接用List存储广告的key，使得
        Map<Integer, String> keyWeightIndexMap = new HashMap<>();
        int curWeight = 0;
        for (Map.Entry<String, Integer> entry : keyIndex.entrySet()) {
            // key的权重开始的下标和key的映射
            keyWeightIndexMap.put(weightList.size(), entry.getKey());
            weightList.add(curWeight);
            curWeight += entry.getValue();
        }

        List<String> res = new ArrayList<>();
        for (int i = 0; i < outputCount; i++) {
            curWeight = new Random().nextInt(totalWeight);
            int index = search(weightList, curWeight);
            res.add(keyWeightIndexMap.get(index));
            System.out.println("curWeight:" + curWeight + ", index:" + index);
        }

        return res;
    }

    private int search(List<Integer> list, int num) {
        int left = 0;
        int right = list.size() - 1;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (list.get(mid) < num) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // 关键点在这，最终left还是得判断一下
        return list.get(left) < num ? left : left - 1;
    }

    @Data
    @AllArgsConstructor
    private static class Broad {
        private String key;

        private Integer weight;
    }
}
