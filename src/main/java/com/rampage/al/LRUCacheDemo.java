package com.rampage.al;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCacheDemo {
    static class LinkedMapCache<K, V> extends LinkedHashMap<K, V> {
        private final int capacity;

        public LinkedMapCache(int capacity) {
            // 注意第3个参数表示按照访问顺序排序
            super(capacity, 0.75F, true);
            this.capacity = capacity;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry eldest) {
            return this.size() > capacity;
        }
    }

    static class NodeCache<K, V> {
        static class Node<K, V> {
            private K key;

            private V value;

            private Node<K, V> next;

            private Node<K, V> pre;
        }

        private final int capacity;

        // 声明头结点和尾节点
        private final Node<K, V> head;

        private final Node<K, V> tail;

        private final Map<K, Node<K, V>> cachedData = new HashMap<K, Node<K, V>>();

        public NodeCache(int capacity) {
            this.capacity = capacity;
            head = new  Node<>();
            tail = new  Node<>();
            head.next = tail;
            tail.pre = head;
        }

        public V get(K key) {
            Node<K, V> node = cachedData.get(key);
            if (node == null) {
                return null;
            }
            moveToHead(node);
            return node.value;
        }

        public void put(K key, V value) {
            Node<K, V> node = cachedData.get(key);
            if (node == null) {
                Node<K, V> newNode = new Node<K, V>();
                newNode.key = key;
                newNode.value = value;
                addToHead(newNode);
            } else {
                node.value = value;
                moveToHead(node);
            }
        }

        private void moveToHead(Node<K,V> node) {
            // 先将node从原双向列表删除
            removeNode(node);
            // 再将node移到队列头部
            addToHead(node);
        }

        private void removeNode(Node<K, V> node) {
            Node<K, V> prev = node.pre;
            Node<K, V> next = node.next;
            prev.next = next;
            next.pre = prev;
        }


        private void addToHead(Node<K,V> node) {
            Node<K, V> next = head.next;
            node.pre = head;
            head.next = node;
            node.next = next;
            next.pre = node;
            this.cachedData.put(node.key, node);

            // 如果超过了容量，则移除末端的head
            if (this.cachedData.size() > this.capacity) {
                cachedData.remove(tail.pre.key);
                removeNode(tail.pre);

            }
        }
    }

    public static void main(String[] args) {
        NodeCache<String, Integer> cache = new NodeCache<>(1);
        cache.put("1", 1);
        cache.put("2", 2);
        System.out.println(cache.get("1"));
        System.out.println(cache.get("2"));

        LinkedMapCache<String, Integer>  cache2 = new LinkedMapCache<>(1);
        cache2.put("1", 1);
        cache2.put("2", 2);
        System.out.println(cache2.get("1"));
        System.out.println(cache2.get("2"));
    }
}
