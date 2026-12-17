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
 * LeetCode 981 · 基于时间的键值存储 / Time Based Key-Value Store · Medium
 * 配套笔记  ../LT_0981_数据结构设计_基于时间的键值存储.md
 * 每个键保存按时间排序的历史，查找最后一个不晚于查询的值。
 * 自测  连续访问同一个键，再覆盖旧值，核对条目数量、访问顺序或历史版本是否仍符合接口约定。
 * 14_数据结构设计 / 01_缓存与版本索引 · 全局 #184
 * https://leetcode.cn/problems/time-based-key-value-store/
 * 哈希表 + 有序集合（或二分查找）、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0981.Time%20Based%20Key-Value%20Store/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-based-key-value-store.md
 */
public class LT0981TimeBasedKeyValueStore {
    /**
     * 解法 1 · 哈希表 + 有序集合（或二分查找）
     * $set$ 的时间戳严格递增，同一 key 的历史天然有序。 $get$ 要不超过给定时间戳的最近一次值，线性扫描在 $2× 10^5$ 次调用下偏慢。按 key 存 $(timestamp,value)$ 列表，查询时二分上界即可。 我们可以用哈希表 $kvt$ 记录键值对，其中键为字符串 $key$，值为一个有序集合，集合中的每个元素为一个二元组 $(timestamp, value)$，表示键 $key$ 在时间戳 $timestamp$ 时对应的值为 $value$。 当我们需要查询键 $key$ 在时间戳 $timestamp$ 时对应的值时，我们可以通过有序集合的方法找到最大的时间戳 $timestamp'$，使得 $timestamp' ≤ timestamp$，然后返回对应的值即可。
     * 时间复杂度方面，对于 set 操作，由于哈希表的插入操作的时间复杂度为 O(1)，因此时间复杂度为 O(1)。对于 get 操作，由于哈希表的查找操作的时间复杂度为 O(1)，而有序集合的查找操作的时间复杂度为 O(log n)，因此时间复杂度为 O(log n)。空间复杂度为 O(n)，其中 n 为 set 操作的次数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0981.Time%20Based%20Key-Value%20Store/README.md
     */
    public static class Method1 {
        public static class TimeMap {
            private Map<String, TreeMap<Integer, String>> ktv = new HashMap<>();

            public TimeMap() {
            }

            public void set(String key, String value, int timestamp) {
                // set 的时间戳严格递增，同一 key 的历史天然有序。 get 要不超过给定时间戳的最近一次值，线性扫描在 2\times 10^5 次调用下偏慢。按 key 存 (timestamp,value) 列表，查询时二分上界即可。
                ktv.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
            }

            public String get(String key, int timestamp) {
                if (!ktv.containsKey(key)) {
                    return "";
                }
                TreeMap<Integer, String> tv = ktv.get(key);
                Integer t = tv.floorKey(timestamp);
                return t == null ? "" : tv.get(t);
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * We want to store values for a key along with timestamps, and when someone asks for a value at a given time, we must return the latest value set at or before that timestamp. The brute-force idea is: store everything as-is, and while retrieving, look through all timestamps for that key and pick the best match. It's easy to implement, but slow because we scan all timestamps every time we call `get()`.
     * 时间: O(1) for set() and O(n) for get(). 空间: O(m * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/time-based-key-value-store.md
     */
    public static class Method2 {
        public static class TimeMap {
            private Map<String, Map<Integer, List<String>>> keyStore;

            public TimeMap() {
                keyStore = new HashMap<>();
            }

            public void set(String key, String value, int timestamp) {
                if (!keyStore.containsKey(key)) {
                    keyStore.put(key, new HashMap<>());
                }
                if (!keyStore.get(key).containsKey(timestamp)) {
                    keyStore.get(key).put(timestamp, new ArrayList<>());
                }
                keyStore.get(key).get(timestamp).add(value);
            }

            public String get(String key, int timestamp) {
                if (!keyStore.containsKey(key)) {
                    return "";
                }
                int seen = -1;

                for (int time : keyStore.get(key).keySet()) {
                    if (time <= timestamp) {
                        // seen 是滚动维护的历史最大值。新候选 time 不能改进时保留原值。
                        seen = Math.max(seen, time);
                    }
                }
                if (seen == -1) return "";
                int back = keyStore.get(key).get(seen).size() - 1;
                return keyStore.get(key).get(seen).get(back);
            }
        }
    }


    /**
     * 解法 3 · 哈希计数、哈希集合
     * 时间 Constructor: O(1) set(key: str, value: str, timestamp: int): O(1) get(key: str, timestamp: int): O(log n), 其中 n = ／map[key]／，空间 O(／set()／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/981.%20Time%20Based%20Key-Value%20Store
     */
    public static class Method3 {
        public static class T {
          public String value;
          public int timestamp;
          public T(String value, int timestamp) {
            this.value = value;
            this.timestamp = timestamp;
          }
        }

        public static class TimeMap {
          public void set(String key, String value, int timestamp) {
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(new T(value, timestamp));
          }

          public String get(String key, int timestamp) {
            List<T> A = map.get(key);
            if (A == null)
              return "";

            int l = 0;
            // 1. 样例 1 中，观察本行执行后 r 的变化（节选）  1 → 1 → 2 → 2。
            int r = A.size();

            // 2. 当 l 和 r 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
            while (l < r) {
              final int m = (l + r) / 2;
              if (A.get(m).timestamp > timestamp)
                r = m;
              else
                l = m + 1;
            }

            return l == 0 ? "" : A.get(l - 1).value;
          }

          private Map<String, List<T>> map = new HashMap<>();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(981, new Class<?>[]{Method1.TimeMap.class, Method2.TimeMap.class, Method3.TimeMap.class}, CASES);
    }

    private static final String CASES = "{\"id\":981,\"name\":\"TimeMap\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"TimeMap\",\"set\",\"get\",\"get\",\"set\",\"get\",\"get\"],[[],[\"foo\",\"bar\",1],[\"foo\",1],[\"foo\",3],[\"foo\",\"bar2\",4],[\"foo\",4],[\"foo\",5]]],\"expected\":[null,null,\"bar\",\"bar\",null,\"bar2\",\"bar2\"]}]}";
}
