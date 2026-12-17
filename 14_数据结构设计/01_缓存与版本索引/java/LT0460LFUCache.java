package com.shinnlove.springall.algorithm.leetcode.design_14.cache;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 460 · LFU 缓存 / LFU Cache · Hard
 * 配套笔记  ../LT_0460_数据结构设计_LFU_缓存.md
 * 再按访问次数分桶，每个频率内维护 LRU。
 * 自测  连续访问同一个键，再覆盖旧值，核对条目数量、访问顺序或历史版本是否仍符合接口约定。
 * 14_数据结构设计 / 01_缓存与版本索引 · 全局 #265
 * https://leetcode.cn/problems/lfu-cache/
 * 双哈希表 + 双向链表、Doubly 链表、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0460.LFU%20Cache/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lfu-cache.md
 */
public class LT0460LFUCache {
    /**
     * 解法 1 · 双哈希表 + 双向链表
     * LFU 要在 $O(1)$ 内读写，容量满时淘汰频率最低且最久未用的键。单一哈希表能取值，不能同时维护频率与 LRU 次序。 键到结点的哈希表保证查找； $freq\to$ 双向链表存放同频结点，新结点插到链表头表示最近。另记 $minFreq$，淘汰时删该链表尾。 访问或更新后把结点移到 $freq+1$ 的链表；若原链表空且频率等于 $minFreq$，最小频率加一。新键频率为 $1$，最小频率重置为 $1$。 我们定义两个哈希表，其中： - 哈希表 $map$：用于存储缓存的键值对，哈希表的键 $key$ 对应到缓存节点 $node$，方便 $O(1)$ 时间内获取缓存节点。 - 哈希表 $freqMap$：用于存储使用频率相同的缓存节点的双向链表，哈希表的键 $freq$ 对应到双向链表 $list$，方便 $O(1)$ 时间内获取使用频率相同的缓存节点的双向链表。
     * 时间复杂度方面，操作 get 和 put 的时间复杂度都是 O(1)。空间复杂度 O(n)，其中 n 为缓存的容量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0460.LFU%20Cache/README.md
     */
    public static class Method1 {
        public static class LFUCache {

            private final Map<Integer, Node> map;
            private final Map<Integer, DoublyLinkedList> freqMap;
            private final int capacity;
            private int minFreq;

            public LFUCache(int capacity) {
                this.capacity = capacity;
                map = new HashMap<>(capacity, 1);
                freqMap = new HashMap<>();
            }

            public int get(int key) {
                // LFU 要在 O(1) 内读写，容量满时淘汰频率最低且最久未用的键。单一哈希表能取值，不能同时维护频率与 LRU 次序。 键到结点的哈希表保证查找； freq\to 双向链表存放同频结点，新结点插到链表头表示最近。另记 minFreq，淘汰时删该链表尾。 访问或更新后把结点移到 freq+1 的链表；若原链表空且频率等于 minFreq，最小频率加一。新键频率为 1，最小频率重置为 1。
                if (capacity == 0) {
                    return -1;
                }
                if (!map.containsKey(key)) {
                    return -1;
                }
                Node node = map.get(key);
                incrFreq(node);
                return node.value;
            }

            public void put(int key, int value) {
                if (capacity == 0) {
                    return;
                }
                if (map.containsKey(key)) {
                    Node node = map.get(key);
                    node.value = value;
                    incrFreq(node);
                    return;
                }
                if (map.size() == capacity) {
                    DoublyLinkedList list = freqMap.get(minFreq);
                    map.remove(list.removeLast().key);
                }
                Node node = new Node(key, value);
                addNode(node);
                map.put(key, node);
                minFreq = 1;
            }

            private void incrFreq(Node node) {
                int freq = node.freq;
                DoublyLinkedList list = freqMap.get(freq);
                list.remove(node);
                if (list.isEmpty()) {
                    freqMap.remove(freq);
                    if (freq == minFreq) {
                        minFreq++;
                    }
                }
                node.freq++;
                addNode(node);
            }

            private void addNode(Node node) {
                // 样例 1 中，观察本行执行后 freq 的变化（节选）  1 → 1 → 2 → 1。
                int freq = node.freq;
                DoublyLinkedList list = freqMap.getOrDefault(freq, new DoublyLinkedList());
                list.addFirst(node);
                freqMap.put(freq, list);
            }

            private static class Node {
                int key;
                int value;
                int freq;
                Node prev;
                Node next;

                Node(int key, int value) {
                    this.key = key;
                    this.value = value;
                    this.freq = 1;
                }
            }

            private static class DoublyLinkedList {

                private final Node head;
                private final Node tail;

                public DoublyLinkedList() {
                    head = new Node(-1, -1);
                    tail = new Node(-1, -1);
                    head.next = tail;
                    tail.prev = head;
                }

                public void addFirst(Node node) {
                    node.prev = head;
                    node.next = head.next;
                    head.next.prev = node;
                    head.next = node;
                }

                public Node remove(Node node) {
                    node.next.prev = node.prev;
                    node.prev.next = node.next;
                    node.next = null;
                    node.prev = null;
                    return node;
                }

                public Node removeLast() {
                    return remove(tail.prev);
                }

                public boolean isEmpty() {
                    return head.next == tail;
                }
            }
        }
    }

    /**
     * 解法 2 · Doubly 链表
     * To achieve O(1) operations, we need fast access to a key's current node and to the least recently used node inside each frequency group. We use a hash map from frequency to a doubly linked list of cache nodes, and a separate key-to-node map for direct access. Each linked list maintains recency order within one frequency bucket, so the head is the eviction candidate for ties. We also track the current minimum frequency to qu…
     * 时间: 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lfu-cache.md
     */
    public static class Method2 {
        public static class ListNode {
            int key, val, freq;
            ListNode prev, next;

            ListNode(int key, int val) {
                this.key = key;
                this.val = val;
                this.freq = 1;
            }
        }

        public static class DoublyLinkedList {
            private ListNode left, right;
            private int size;

            DoublyLinkedList() {
                this.left = new ListNode(0, 0);
                this.right = new ListNode(0, 0);
                this.left.next = this.right;
                this.right.prev = this.left;
                this.size = 0;
            }

            public int length() {
                return size;
            }

            public void pushRight(ListNode node) {
                ListNode prev = this.right.prev;
                prev.next = node;
                node.prev = prev;
                node.next = this.right;
                this.right.prev = node;
                // 样例 1 中，观察本行执行后 size 的变化（节选）  1 → 2 → 1 → 1。
                size++;
            }

            public void pop(ListNode node) {
                ListNode prev = node.prev, next = node.next;
                prev.next = next;
                next.prev = prev;
                node.prev = null;
                node.next = null;
                size--;
            }

            public ListNode popLeft() {
                ListNode node = this.left.next;
                pop(node);
                return node;
            }
        }

        public static class LFUCache {
            private int capacity;
            private int lfuCount;
            private Map<Integer, ListNode> nodeMap;
            private Map<Integer, DoublyLinkedList> listMap;

            public LFUCache(int capacity) {
                this.capacity = capacity;
                this.lfuCount = 0;
                this.nodeMap = new HashMap<>();
                this.listMap = new HashMap<>();
            }

            private void counter(ListNode node) {
                int count = node.freq;
                listMap.get(count).pop(node);

                if (count == lfuCount && listMap.get(count).length() == 0) {
                    lfuCount++;
                }

                node.freq++;
                listMap.putIfAbsent(node.freq, new DoublyLinkedList());
                listMap.get(node.freq).pushRight(node);
            }

            public int get(int key) {
                if (!nodeMap.containsKey(key)) {
                    return -1;
                }
                ListNode node = nodeMap.get(key);
                counter(node);
                return node.val;
            }

            public void put(int key, int value) {
                if (capacity == 0) {
                    return;
                }

                if (nodeMap.containsKey(key)) {
                    ListNode node = nodeMap.get(key);
                    node.val = value;
                    counter(node);
                    return;
                }

                if (nodeMap.size() == capacity) {
                    ListNode toRemove = listMap.get(lfuCount).popLeft();
                    nodeMap.remove(toRemove.key);
                }

                ListNode node = new ListNode(key, value);
                nodeMap.put(key, node);
                listMap.putIfAbsent(1, new DoublyLinkedList());
                listMap.get(1).pushRight(node);
                lfuCount = 1;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * An LFU (Least Frequently Used) cache evicts the element that has been accessed the fewest times. When there's a tie in frequency, we evict the least recently used among them. The simplest approach stores each key's value, frequency, and a timestamp. On eviction, we scan all entries to find the one with the minimum frequency (and earliest timestamp for ties).
     * 时间: 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lfu-cache.md
     */
    public static class Method3 {
        public static class Node {
            int value, freq, timestamp;

            Node(int value, int freq, int timestamp) {
                this.value = value;
                this.freq = freq;
                this.timestamp = timestamp;
            }
        }

        public static class LFUCache {

            private int capacity, timestamp;
            private Map<Integer, Node> cache;

            public LFUCache(int capacity) {
                this.capacity = capacity;
                this.timestamp = 0;
                this.cache = new HashMap<>();
            }

            public int get(int key) {
                if (!cache.containsKey(key)) return -1;

                Node node = cache.get(key);
                node.freq++;
                node.timestamp = ++timestamp;
                return node.value;
            }

            public void put(int key, int value) {
                if (capacity <= 0) return;

                // 1. 样例 1 中，观察本行执行后 timestamp 的变化（节选）  1 → 2 → 4 → 6。
                timestamp++;
                if (cache.containsKey(key)) {
                    Node node = cache.get(key);
                    node.value = value;
                    node.freq++;
                    node.timestamp = timestamp;
                    return;
                }

                // 2. 边界自测  令 cache.size() 恰好等于 capacity，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (cache.size() >= capacity) {
                    int minFreq = Integer.MAX_VALUE, minTimestamp = Integer.MAX_VALUE, lfuKey = -1;

                    for (Map.Entry<Integer, Node> entry : cache.entrySet()) {
                        Node node = entry.getValue();
                        if (node.freq < minFreq || (node.freq == minFreq && node.timestamp < minTimestamp)) {
                            minFreq = node.freq;
                            minTimestamp = node.timestamp;
                            lfuKey = entry.getKey();
                        }
                    }

                    cache.remove(lfuKey);
                }

                cache.put(key, new Node(value, 1, timestamp));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(460, new Class<?>[]{Method1.LFUCache.class, Method2.LFUCache.class, Method3.LFUCache.class}, CASES);
    }

    private static final String CASES = "{\"id\":460,\"name\":\"LFUCache\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"LFUCache\",\"put\",\"put\",\"get\",\"put\",\"get\",\"get\",\"put\",\"get\",\"get\",\"get\"],[[2],[1,1],[2,2],[1],[3,3],[2],[3],[4,4],[1],[3],[4]]],\"expected\":[null,null,null,1,null,-1,3,null,-1,3,4]}]}";
}
