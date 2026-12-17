package com.shinnlove.springall.algorithm.leetcode.design_14.cache;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 146 · LRU 缓存 / LRU Cache · Medium
 * 配套笔记  ../LT_0146_数据结构设计_LRU_缓存.md
 * 自测  容量为 2 时，写入 1、2，读取 1，再写入 3。读取同样刷新次序，所以此时应淘汰 2。
 * 14_数据结构设计 / 01_缓存与版本索引 · 全局 #4
 * https://leetcode.cn/problems/lru-cache/
 * 哈希表 + 双向链表、线性维护最近访问顺序、有序时间戳索引淘汰最旧项
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0146.LRU%20Cache/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lru-cache.md
 * 本版依据题面条件独立编写
 */
public class LT0146LRUCache {
    /**
     * 解法 1 · 哈希表 + 双向链表
     * $get$ / $put$ 都要 $O(1)$，淘汰最久未使用的键。哈希表能 $O(1)$ 查找，但不能单独维护使用顺序；数组或单向链表移动节点是 $O(n)$。调用次数达 $2× 10^5$。 哈希表存键到节点，双向链表按「最近使用在头、最久在尾」排列。访问或更新时把节点摘下再插到头部；容量满时删掉尾部前驱。查找与调整指针都是 $O(1)$。 我们可以用“哈希表”和“双向链表”实现一个 LRU 缓存。 - 哈希表：用于存储 key 和对应的节点位置。 - 双向链表：用于存储节点数据，按照访问时间排序。 当访问一个节点时，如果节点存在，我们将其从原来的位置删除，并重新插入到链表头部。这样就能保证链表尾部存储的就是最近最久未使用的节点，当节点数量大于缓存最大空间时就淘汰链表尾部的节点。 当插入一个节点时，如果节点存在，我们将其从原来的位置删除，并重新插入到链表头部。
     * 时间复杂度 O(1)，空间复杂度 O(capacity)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0146.LRU%20Cache/README.md
     */
    public static class Method1 {
        public static class Node {
            int key, val;
            Node prev, next;

            Node() {
            }

            Node(int key, int val) {
                this.key = key;
                this.val = val;
            }
        }

        public static class LRUCache {
            private int size;
            private int capacity;
            private Node head = new Node();
            private Node tail = new Node();
            // 1. 表负责按键找到节点，双向链表负责把最近访问的节点移到表头。
            private Map<Integer, Node> cache = new HashMap<>();

            public LRUCache(int capacity) {
                this.capacity = capacity;
                head.next = tail;
                tail.prev = head;
            }

            public int get(int key) {
                // get / put 都要 O(1)，淘汰最久未使用的键。哈希表能 O(1) 查找，但不能单独维护使用顺序；数组或单向链表移动节点是 O(n)。调用次数达 2\times 10^5。 哈希表存键到节点，双向链表按「最近使用在头、最久在尾」排列。访问或更新时把节点摘下再插到头部；容量满时删掉尾部前驱。查找与调整指针都是 O(1)。
                if (!cache.containsKey(key)) {
                    return -1;
                }
                Node node = cache.get(key);
                // 2. 已有节点先脱链再放回头部，这次访问不新增键。
                removeNode(node);
                addToHead(node);
                return node.val;
            }

            public void put(int key, int value) {
                if (cache.containsKey(key)) {
                    Node node = cache.get(key);
                    removeNode(node);
                    node.val = value;
                    addToHead(node);
                } else {
                    Node node = new Node(key, value);
                    cache.put(key, node);
                    addToHead(node);
                    if (++size > capacity) {
                        // 3. 尾哨兵之前的真实节点最久没有被访问，淘汰时还要删掉哈希索引。
                        node = tail.prev;
                        cache.remove(node.key);
                        removeNode(node);
                        --size;
                    }
                }
            }

            private void removeNode(Node node) {
                node.prev.next = node.next;
                node.next.prev = node.prev;
            }

            private void addToHead(Node node) {
                node.next = head.next;
                node.prev = head;
                head.next = node;
                node.next.prev = node;
            }
        }
    }

    /**
     * 解法 2 · 线性维护最近访问顺序
     * We store all `(key, value)` pairs in a list. To follow LRU (Least Recently Used) behavior: - Whenever we access a key, we move it to the end of the list (most recently used). - When inserting a new key: - If the key already exists → update its value and move it to the end. - If the cache is full → remove the first element (least recently used). - Then add the new key at the end.
     * 时间: O(n) for each put() and get() operation. 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lru-cache.md
     */
    public static class Method2 {
        public static class LRUCache {

            private ArrayList<int[]> cache;
            private int capacity;

            public LRUCache(int capacity) {
                this.cache = new ArrayList<>();
                this.capacity = capacity;
            }

            public int get(int key) {
                for (int i = 0; i < cache.size(); i++) {
                    if (cache.get(i)[0] == key) {
                        int[] tmp = cache.remove(i);
                        // 样例 1 中，观察本行执行后 cache 的变化（节选）  [[2,2],[1,1]] → [[4,4],[3,3]] → [[3,3],[4,4]]。
                        cache.add(tmp);
                        return tmp[1];
                    }
                }
                return -1;
            }

            public void put(int key, int value) {
                for (int i = 0; i < cache.size(); i++) {
                    if (cache.get(i)[0] == key) {
                        int[] tmp = cache.remove(i);
                        tmp[1] = value;
                        cache.add(tmp);
                        return;
                    }
                }

                if (capacity == cache.size()) {
                    cache.remove(0);
                }

                cache.add(new int[]{key, value});
            }
        }
    }

    /**
     * 解法 3 · 有序时间戳索引淘汰最旧项
     * 每次命中或写入都给键盖上严格递增的时间戳。最早的有效时间戳对应淘汰对象。Python 允许同键留有旧堆项，超出容量常数倍时按活跃键重建。
     * 容量 C。Java/C++ 单次 O(log C)，空间 O(C)。Python 堆惰性删除并定期重建，均摊 O(log C)，空间 O(C)。
     * 本版依据题面条件独立编写
     */
    public static class Method3 {
        public static class LRUCache {
            private final int cap; private long tick;
            private final Map<Integer,Integer> values=new HashMap<>();
            private final Map<Integer,Long> stamp=new HashMap<>();private final TreeMap<Long,Integer> byAge=new TreeMap<>();
            public LRUCache(int capacity){cap=capacity;}
            private void touch(int k){Long old=stamp.put(k,++tick);if(old!=null)byAge.remove(old);byAge.put(tick,k);}
            public int get(int k){if(!values.containsKey(k))return -1;touch(k);return values.get(k);}
            public void put(int k,int v){values.put(k,v);touch(k);if(values.size()>cap){int obsolete=byAge.pollFirstEntry().getValue();values.remove(obsolete);stamp.remove(obsolete);}}
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(146, new Class<?>[]{Method1.LRUCache.class, Method2.LRUCache.class, Method3.LRUCache.class}, CASES);
    }

    private static final String CASES = "{\"id\":146,\"name\":\"LRUCache\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"LRUCache\",\"put\",\"put\",\"get\",\"put\",\"get\",\"put\",\"get\",\"get\",\"get\"],[[2],[1,1],[2,2],[1],[3,3],[2],[4,4],[1],[3],[4]]],\"expected\":[null,null,null,1,null,-1,null,-1,3,4]}]}";
}
