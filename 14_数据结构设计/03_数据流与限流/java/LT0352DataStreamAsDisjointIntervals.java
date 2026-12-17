package com.shinnlove.springall.algorithm.leetcode.design_14.stream;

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
 * LeetCode 352 · 将数据流变为多个不相交区间 / Data Stream as Disjoint Intervals · Hard
 * 配套笔记  ../LT_0352_数据结构设计_将数据流变为多个不相交区间.md
 * 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
 * 14_数据结构设计 / 03_数据流与限流 · 全局 #1574
 * https://leetcode.cn/problems/data-stream-as-disjoint-intervals/
 * 题解实现、哈希集合 + 排序、Ordered Map
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0352.Data%20Stream%20as%20Disjoint%20Intervals/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/data-stream-as-disjoint-intervals.md
 */
public class LT0352DataStreamAsDisjointIntervals {
    /**
     * 解法 1 · 维护互不重叠的有序区间
     * 数据流中的整数要动态合并成不相交区间。每次全排序再合并偏慢。有序映射按左端点维护区间，插入只影响左右邻居。 用 `bisect` 找到后继与前驱：若正好填上两边空隙则合并三段；只贴一侧则扩展该段；否则新建单点。`getIntervals` 直接列出有序值。
     * 设 s 为不相交区间数。平衡树插入、查邻居和合并 O(log(s+1))，getIntervals 输出 O(s)，索引 O(s)。使用数组插入时移动可为 O(s)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0352.Data%20Stream%20as%20Disjoint%20Intervals/README.md
     */
    public static class Method1 {
        public static class SummaryRanges {
            private TreeMap<Integer, int[]> mp;

            public SummaryRanges() {
                mp = new TreeMap<>();
            }

            public void addNum(int val) {
                Integer l = mp.floorKey(val);
                Integer r = mp.ceilingKey(val);
                if (l != null && r != null && mp.get(l)[1] + 1 == val && mp.get(r)[0] - 1 == val) {
                    mp.get(l)[1] = mp.get(r)[1];
                    mp.remove(r);
                } else if (l != null && val <= mp.get(l)[1] + 1) {
                    mp.get(l)[1] = Math.max(val, mp.get(l)[1]);
                } else if (r != null && val >= mp.get(r)[0] - 1) {
                    mp.get(r)[0] = Math.min(val, mp.get(r)[0]);
                } else {
                    mp.put(val, new int[] {val, val});
                }
            }

            public int[][] getIntervals() {
                int[][] res = new int[mp.size()][2];
                int i = 0;
                for (int[] range : mp.values()) {
                    res[i++] = range;
                }
                return res;
            }
        }

        /**
         * Your SummaryRanges object will be instantiated and called as such:
         * SummaryRanges obj = new SummaryRanges();
         * obj.addNum(val);
         * int[][] param_2 = obj.getIntervals();
         */
    }

    /**
     * 解法 2 · 哈希集合 + 排序
     * The brute force approach stores duplicates, which wastes space and processing time during sorting. By using a hash set instead of a list, we automatically eliminate duplicates. This makes the interval computation cleaner since we only deal with unique values.
     * 时间: 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/data-stream-as-disjoint-intervals.md
     */
    public static class Method2 {
        public static class SummaryRanges {
            private Set<Integer> arr;

            public SummaryRanges() {
                arr = new TreeSet<>();
            }

            public void addNum(int value) {
                // 样例 1 中，观察本行执行后 arr 的变化（节选）  [1] → [1,3] → [1,3,7] → [1,2,3,7]。
                arr.add(value);
            }

            public int[][] getIntervals() {
                List<int[]> res = new ArrayList<>();
                if (arr.isEmpty()) return new int[0][];

                List<Integer> lst = new ArrayList<>(arr);
                int start = lst.get(0);
                for (int i = 1; i < lst.size(); i++) {
                    if (lst.get(i) - lst.get(i - 1) > 1) {
                        res.add(new int[]{start, lst.get(i - 1)});
                        start = lst.get(i);
                    }
                }
                res.add(new int[]{start, lst.get(lst.size() - 1)});
                return res.toArray(new int[0][]);
            }
        }
    }

    /**
     * 解法 3 · Ordered Map
     * Using an ordered map (like TreeMap or SortedDict), we can maintain elements in sorted order as they are inserted. This eliminates the need to sort during `getIntervals()`. We simply iterate through the keys in order and merge consecutive numbers into intervals on the fly.
     * 时间: 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/data-stream-as-disjoint-intervals.md
     */
    public static class Method3 {
        public static class SummaryRanges {
            private TreeMap<Integer, Boolean> treeMap;

            public SummaryRanges() {
                treeMap = new TreeMap<>();
            }

            public void addNum(int value) {
                treeMap.put(value, true);
            }

            public int[][] getIntervals() {
                List<int[]> res = new ArrayList<>();
                for (int n : treeMap.keySet()) {
                    if (!res.isEmpty() && res.get(res.size() - 1)[1] + 1 == n) {
                        res.get(res.size() - 1)[1] = n;
                    } else {
                        res.add(new int[]{n, n});
                    }
                }
                return res.toArray(new int[0][]);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(352, new Class<?>[]{Method1.SummaryRanges.class, Method2.SummaryRanges.class, Method3.SummaryRanges.class}, CASES);
    }

    private static final String CASES = "{\"id\":352,\"name\":\"SummaryRanges\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"SummaryRanges\",\"addNum\",\"getIntervals\",\"addNum\",\"getIntervals\",\"addNum\",\"getIntervals\",\"addNum\",\"getIntervals\",\"addNum\",\"getIntervals\"],[[],[1],[],[3],[],[7],[],[2],[],[6],[]]],\"expected\":[null,null,[[1,1]],null,[[1,1],[3,3]],null,[[1,1],[3,3],[7,7]],null,[[1,3],[7,7]],null,[[1,3],[6,7]]]}]}";
}
