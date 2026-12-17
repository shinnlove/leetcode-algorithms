package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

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
 * LeetCode 3318 · 计算子数组的 x-sum I / Find X-Sum of All K-Long Subarrays I · Easy
 * 配套笔记  ../LT_3318_滑动窗口_计算子数组的_x-sum_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,2,2,3,4,2,3],6,2] → [6,10,12]
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #815
 * https://leetcode.cn/problems/find-x-sum-of-all-k-long-subarrays-i/
 * 哈希表 + 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3318.Find%20X-Sum%20of%20All%20K-Long%20Subarrays%20I/README.md
 */
public class LT3318FindXSumOfAllKLongSubarraysI {
    public int[] findXSum(int[] nums, int k, int x) {
        return new Method1.Solution().findXSum(nums, k, x);
    }

    /**
     * 解法 1 · 哈希表 + 有序集合
     * $n ≤ 50$，每个窗口重算频率再取前 $x$ 也可；为与更大规模的 II 共用结构，这里用有序集合维护「当前 top-$x$」与其余元素。 窗口滑动时，频率变化会使同一数值在两个集合之间移动。先按旧频率删除、更新计数、再按新频率插入，才能保持集合有序。 变量 $s$ 同步 top-$x$ 的加权和，避免每次从集合重算。当 $|l| \ne x$ 时从另一侧补进或弹出，即可得到该窗口的 $x$-sum。 我们用一个哈希表 $cnt$ 统计窗口中每个元素的出现次数，用一个有序集合 $l$ 存储窗口中出现次数最多的 $x$ 个元素，用另一个有序集合 $r$ 存储剩余的元素。 我们维护一个变量 $s$ 表示 $l$ 中元素的和。初始时，我们将前 $k$ 个元素加入到窗口中，并且更新有序集合 $l$ 和 $r$，并且计算 $s$ 的值。
     * 时间复杂度 O(n log k)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3318.Find%20X-Sum%20of%20All%20K-Long%20Subarrays%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            private TreeSet<int[]> l = new TreeSet<>((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
            private TreeSet<int[]> r = new TreeSet<>(l.comparator());
            private Map<Integer, Integer> cnt = new HashMap<>();
            private int s;

            public int[] findXSum(int[] nums, int k, int x) {
                int n = nums.length;
                int[] ans = new int[n - k + 1];
                for (int i = 0; i < n; ++i) {
                    int v = nums[i];
                    remove(v);
                    // 1. cnt 用 v 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(v, 1, Integer::sum);
                    add(v);
                    int j = i - k + 1;
                    if (j < 0) {
                        continue;
                    }
                    while (!r.isEmpty() && l.size() < x) {
                        int[] p = r.pollLast();
                        s += p[0] * p[1];
                        l.add(p);
                    }
                    while (l.size() > x) {
                        int[] p = l.pollFirst();
                        s -= p[0] * p[1];
                        r.add(p);
                    }
                    ans[j] = s;

                    remove(nums[j]);
                    cnt.merge(nums[j], -1, Integer::sum);
                    add(nums[j]);
                }
                return ans;
            }

            private void remove(int v) {
                if (!cnt.containsKey(v)) {
                    return;
                }
                int[] p = new int[] {cnt.get(v), v};
                if (l.contains(p)) {
                    l.remove(p);
                    s -= p[0] * p[1];
                } else {
                    r.remove(p);
                }
            }

            private void add(int v) {
                if (!cnt.containsKey(v)) {
                    return;
                }
                int[] p = new int[] {cnt.get(v), v};
                if (!l.isEmpty() && l.comparator().compare(l.first(), p) < 0) {
                    l.add(p);
                    s += p[0] * p[1];
                } else {
                    // 2. 样例 1 中，观察本行执行后 r 的变化（节选）  [[1,1]] → [[2,1]] → [[1,2],[2,1]] → [[2,1],[2,2]]。
                    r.add(p);
                }
            }
        }
    }


    /**
     * 解法 2 · 优先队列、哈希表、队列
     * 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3318_find_x_sum_of_all_k_long_subarrays_i/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static class Pair {
                int num;
                int freq;

                Pair(int num, int freq) {
                    this.num = num;
                    this.freq = freq;
                }
            }

            public int[] findXSum(int[] nums, int k, int x) {
                int n = nums.length;
                int[] ans = new int[n - k + 1];
                for (int i = 0; i < n - k + 1; i++) {
                    HashMap<Integer, Integer> map = new HashMap<>();
                    PriorityQueue<Pair> pq =
                            new PriorityQueue<>(
                                    (a, b) -> {
                                        if (a.freq == b.freq) {
                                            return Integer.compare(b.num, a.num);
                                        }
                                        return Integer.compare(b.freq, a.freq);
                                    });
                    for (int j = i; j < i + k; j++) {
                        // 1. 查 map 时，键 nums[j] 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);
                    }
                    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                        pq.add(new Pair(entry.getKey(), entry.getValue()));
                    }
                    int count = x;
                    int sum = 0;
                    while (!pq.isEmpty() && count > 0) {
                        Pair pair = pq.remove();
                        // 2. 样例 1 中，观察本行执行后 sum 的变化（节选）  4 → 6 → 6 → 10。
                        sum += pair.num * pair.freq;
                        count--;
                    }
                    ans[i] = sum;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3318, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3318,\"name\":\"findXSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,2,2,3,4,2,3],6,2],\"expected\":[6,10,12]},{\"inputs\":[[3,8,7,8,7,5],2,2],\"expected\":[11,15,15,15,12]}]}";
}
