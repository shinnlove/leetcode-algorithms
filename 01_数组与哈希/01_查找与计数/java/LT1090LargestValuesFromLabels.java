package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashMap;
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
 * LeetCode 1090 · 受标签影响的最大值 / Largest Values From Labels · Medium
 * 配套笔记  ../LT_1090_数组与哈希_受标签影响的最大值.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,3,2,1],[1,1,2,2,3],3,1] → 9
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1787
 * https://leetcode.cn/problems/largest-values-from-labels/
 * 贪心 + 排序 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1090.Largest%20Values%20From%20Labels/README.md
 */
public class LT1090LargestValuesFromLabels {
    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        return new Method1.Solution().largestValsFromLabels(values, labels, numWanted, useLimit);
    }

    /**
     * 解法 1 · 贪心 + 排序 + 哈希表
     * 子集大小不超过 $numWanted$，同一标签至多 $useLimit$ 次，要值和最大。应优先取数值大的项，并用计数卡住标签配额。 $n≤ 2× 10^4$，排序后线性挑选即可。 把 $(value,label)$ 按值降序，扫描时若该标签未达上限则选入，直到选满 $numWanted$。 哈希表 $cnt$ 记录各标签已用次数。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是集合中的元素个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1090.Largest%20Values%20From%20Labels/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
                int n = values.length;
                int[][] pairs = new int[n][2];
                for (int i = 0; i < n; ++i) {
                    pairs[i] = new int[] {values[i], labels[i]};
                }
                Arrays.sort(pairs, (a, b) -> b[0] - a[0]);
                Map<Integer, Integer> cnt = new HashMap<>();
                int ans = 0, num = 0;
                for (int i = 0; i < n && num < numWanted; ++i) {
                    int v = pairs[i][0], l = pairs[i][1];
                    // 1. 查 cnt 时，键 l 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    if (cnt.getOrDefault(l, 0) < useLimit) {
                        cnt.merge(l, 1, Integer::sum);
                        num += 1;
                        // 2. 本轮对 ans 的贡献是 v。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += v;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、哈希表、队列
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1001_1100/s1090_largest_values_from_labels/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private static class Node {
                int val;
                int label;

                Node(int val, int label) {
                    this.val = val;
                    this.label = label;
                }
            }

            public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
                PriorityQueue<Node> maxHeap =
                        new PriorityQueue<>((a, b) -> b.val != a.val ? b.val - a.val : a.label - b.label);
                int n = values.length;
                for (int i = 0; i < n; i++) {
                    maxHeap.offer(new Node(values[i], labels[i]));
                }
                int ans = 0;
                HashMap<Integer, Integer> labelAddedCount = new HashMap<>();
                while (!maxHeap.isEmpty() && numWanted > 0) {
                    Node cur = maxHeap.poll();
                    if (labelAddedCount.containsKey(cur.label)
                            && labelAddedCount.get(cur.label) >= useLimit) {
                        continue;
                    }
                    if (cur.val > 0) {
                        // 1. 本轮对 ans 的贡献是 cur.val。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += cur.val;
                        labelAddedCount.put(cur.label, labelAddedCount.getOrDefault(cur.label, 0) + 1);
                        // 2. 样例 1 中，观察本行执行后 numWanted 的变化（节选）  2 → 1 → 0。
                        numWanted--;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1090, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1090,\"name\":\"largestValsFromLabels\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,3,2,1],[1,1,2,2,3],3,1],\"expected\":9},{\"inputs\":[[5,4,3,2,1],[1,3,3,3,2],3,2],\"expected\":12},{\"inputs\":[[9,8,8,7,6],[0,0,0,1,1],3,1],\"expected\":16}]}";
}
