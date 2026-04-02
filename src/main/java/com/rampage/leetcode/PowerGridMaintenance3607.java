package com.rampage.leetcode;

import java.util.*;

public class PowerGridMaintenance3607 {
    public int[] processQueries(int c, int[][] connections, int[][] queries) {

        // return selfMethod(c, connections, queries);
        return leetcodeMethod(c, connections, queries);

    }

    private int[] leetcodeMethod(int c, int[][] connections, int[][] queries) {
        /**
         * 自己的方法总是有一定的问题，原因在于没有将属于同一组的放到同一个集合。看答案发现在首次处理之后还有一个使用dfs将同一组的放入同一个地方的情况
         */
        List<Integer>[] g = new ArrayList[c+1];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int[] connection : connections) {
            int a = connection[0];
            int b = connection[1];
            g[a].add(b);
            g[b].add(a);
        }
        // 将属于同一组的放入一个优先队列
        int[] belong = new int[c + 1];
        List<PriorityQueue<Integer>> priorityQueues = new ArrayList<>();
        Arrays.fill(belong, -1);
        for (int i = 1; i <= c; i++) {
            // 已经有归属组了，则直接跳过
            if (belong[i] >= 0) {
                continue;
            }
            PriorityQueue<Integer> heap = new PriorityQueue<>();
            dfs(i, g, heap, priorityQueues.size(), belong);
            priorityQueues.add(heap);
        }

        // 遍历query数组，根据情况设置
        boolean[] offline = new boolean[c+1];
        List<Integer> res = new ArrayList<>();
        for (int[] query : queries) {
            int a = query[0];
            int b = query[1];
            if (a == 2) {
                offline[b] = true;
            } else {
                if (offline[b]) {
                    PriorityQueue<Integer> heap = priorityQueues.get(belong[b]);
                    while (!heap.isEmpty() && offline[heap.peek()]) {
                        heap.poll();
                    }
                    res.add(heap.isEmpty() ? - 1 : heap.peek());
                } else {
                    res.add(b);
                }
            }
        }

        return res.stream().mapToInt(Integer::intValue).toArray();
    }

    private void dfs(int i, List<Integer>[] connectGrids, PriorityQueue<Integer> heap, int idx, int[] belong) {
        belong[i] = idx;
        heap.add(i);
        for (int j : connectGrids[i]) {
            if (belong[j] < 0) {
                dfs(j, connectGrids, heap, idx, belong);
            }
        }
    }

    private int[] selfMethod(int c, int[][] connections, int[][] queries) {
        /**
         * 考虑使用 Map<Integer, TreeSet<Integer>> 来记录每个网格联通的网格的列表
         * 关键点在于如果两个网格之前没有联系，后续通过第三个网格联系了，如果合并这两个列表。
         */
        Map<Integer, TreeSet<Integer>> connectionMap = new HashMap<Integer, TreeSet<Integer>>();
        for (int[] connection : connections) {
            int a =  connection[0];
            int b = connection[1];
            // 判断a或者b是否都已经纳入了某一组
            TreeSet<Integer> setA = connectionMap.get(a);
            TreeSet<Integer> setB = connectionMap.get(b);
            if (setA != null && setB != null) {
                // setA和setB中的元素不同，都需要更新成其并集
                if (!setA.equals(setB)) {
                    // 求setA和setB的差异元素
                    setA.addAll(setB);
                    setB.addAll(setA);
                }
            } else if  (setA != null) {
                setA.add(b);
                connectionMap.put(b, setA);
            } else  if  (setB != null) {
                setB.add(a);
                connectionMap.put(a, setB);
            } else {
                TreeSet<Integer> set = new TreeSet<>();
                set.add(a);
                set.add(b);
                connectionMap.put(a, set);
                connectionMap.put(b, set);
            }
        }

        boolean[] offGrid = new boolean[c + 1];
        List<Integer> res = new ArrayList<Integer>();
        for (int[] query : queries) {
            int a = query[0];
            int b = query[1];
            if (a == 2) {
                offGrid[b] = true;
            } else {
                // 判断当前是否下线，下线则从set中移除，找到下一个
                if (offGrid[b]) {
                    TreeSet<Integer> set = connectionMap.get(b);
                    while (set != null && !set.isEmpty() && offGrid[set.first()]) {
                        set.pollFirst();
                    }
                    res.add(set != null && !set.isEmpty() ? set.first() : -1);
                } else {
                    // 没下线则直接添加当前网格
                    res.add(b);
                }
            }
        }

        return res.stream().mapToInt(i -> i).toArray();
    }

    public static void main(String[] args) {
        PowerGridMaintenance3607 pm = new PowerGridMaintenance3607();
        // System.out.println(Arrays.toString(pm.processQueries(3, new int[][] {{1,2}, {1,3}}, new int[][] {{1,2}, {1,3}, {2, 3}, {1, 1}, {2, 3}, {1, 3}})));
        System.out.println(Arrays.toString(pm.processQueries(11, new int[][] {{2,4},{1,5},{1,11},{9,6},{11,3},{11,6},{7,9},{6,7},{10,9},{8,2},{3,2},{8,11}}, new int[][] {{1,2}, {1,3}, {2, 3}, {1, 1}, {2, 3}, {1, 3}})));
    }
}
