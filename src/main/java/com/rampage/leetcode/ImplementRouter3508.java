package com.rampage.leetcode;

import java.util.*;

public class ImplementRouter3508 {

}

class Packet {
    int source;

    int destination;

    int timestamp;

    Packet(int source, int destination, int timestamp) {
        this.source = source;
        this.destination = destination;
        this.timestamp = timestamp;
    }
}

class Router {

    /**
     * 用来存储队列允许的总容量
     */
    private int limit;

    /**
     * 用来存储packet队列
     */
    private Deque<Packet> queue;

    /**
     * 用于快速判断对应的包是否已经存在
     */
    private Set<String> packetKey;

    /**
     * 目标和时间映射关系，用来快速计算getCount
     */
    private Map<Integer, List<Integer>> destinationTimeMap;

    public Router(int memoryLimit) {
        this.limit = memoryLimit;
        queue = new ArrayDeque<>(memoryLimit);
        packetKey = new HashSet<>(memoryLimit);
        destinationTimeMap = new HashMap<>(memoryLimit);
    }

    public boolean addPacket(int source, int destination, int timestamp) {
        String key = getKey(source, destination, timestamp);
        if (packetKey.contains(key)) {
            return false;
        }
        packetKey.add(key);
        // 如果队列已满，则移除第一个FIFO
        if (queue.size() == limit) {
            pollFirst();
        }
        queue.add(new Packet(source, destination, timestamp));
        List<Integer> list = destinationTimeMap.computeIfAbsent(destination, k -> new ArrayList<>());
        list.add(timestamp);
        return true;
    }

    private String getKey(int source, int destination, int timestamp) {
        return source + "_" + destination + "_" + timestamp;
    }

    public int[] forwardPacket() {
        Packet first = pollFirst();
        return first == null ? new int[0] : new int[]{first.source, first.destination, first.timestamp};
    }

    private Packet pollFirst() {
        Packet first = queue.pollFirst();
        if (first != null) {
            List<Integer> list =  destinationTimeMap.get(first.destination);
            list.remove((Integer)first.timestamp);
            packetKey.remove(getKey(first.source, first.destination, first.timestamp));
        }
        return first;
    }

    public int getCount(int destination, int startTime, int endTime) {
        List<Integer> list = destinationTimeMap.get(destination);
        if (list == null || list.isEmpty()) {
            return 0;
        }
        /**
         * ["Router","addPacket","addPacket","getCount"]
         * [[4],[4,2,1],[3,2,1],[2,1,1]]
         * res: [null,true,true,2]
         * 为了解决这种情况，endIndex在binarySearch的时候要找大于endTime的最小值
         */
        int startIndex = searchStartIndex(list, startTime, false);
        int endIndex = searchStartIndex(list, endTime, true);
        // 这里直接遍历还是会超时，end的也需要通过二分搜索得到
        /*int res = 0;
        for (int i = index; i < list.size(); i++) {
            if (list.get(i) > endTime) {
                break;
            }
            res++;
        }*/
        return endIndex - startIndex;
    }

    private int searchStartIndex(List<Integer> list, int startTime, boolean findGreaterThan) {
        int left = 0;
        int right = list.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if ((!findGreaterThan && list.get(mid) < startTime) || (findGreaterThan && list.get(mid) <= startTime)) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
}