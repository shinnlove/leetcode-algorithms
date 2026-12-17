package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 1921 · 消灭怪物的最大数量 / Eliminate Maximum Number of Monsters · Medium
 * 配套笔记  ../LT_1921_贪心_消灭怪物的最大数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,4],[1,1,1]] → 3
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1437
 * https://leetcode.cn/problems/eliminate-maximum-number-of-monsters/
 * 排序 + 贪心、Min-堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1921.Eliminate%20Maximum%20Number%20of%20Monsters/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/eliminate-maximum-number-of-monsters.md
 */
public class LT1921EliminateMaximumNumberOfMonsters {
    public int eliminateMaximum(int[] dist, int[] speed) {
        return new Method1.Solution().eliminateMaximum(dist, speed);
    }

    public int eliminateMaximumV2(int[] dist, int[] speed) {
        return new Method2.Solution().eliminateMaximum(dist, speed);
    }

    /**
     * 解法 1 · 排序 + 贪心
     * 武器每分钟只能消灭一只，若按到达时间任意穿插，需要比较的顺序很多。每只怪物的最晚击杀时刻由距离与速度唯一确定。 第 $i$ 分钟开始时已用掉 $i$ 次射击，因此应按最晚可击杀时间升序消灭：若排序后第 $i$ 只的时限小于 $i$，则无法再多杀。 $⌊(d-1)/s⌋$ 给出「到达前最后一分钟」，排序后扫描即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1921.Eliminate%20Maximum%20Number%20of%20Monsters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int eliminateMaximum(int[] dist, int[] speed) {
                int n = dist.length;
                int[] times = new int[n];
                for (int i = 0; i < n; ++i) {
                    times[i] = (dist[i] - 1) / speed[i];
                }
                // 先确定 times 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(times);
                for (int i = 0; i < n; ++i) {
                    if (times[i] < i) {
                        return i;
                    }
                }
                return n;
            }
        }
    }

    /**
     * 解法 2 · Min-堆
     * Instead of sorting all arrival times upfront, we can use a min-heap to extract the minimum arrival time on demand. This still achieves the same goal of processing monsters in order of how soon they reach the city. We pop from the heap one at a time and check if the monster arrives before the current minute.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/eliminate-maximum-number-of-monsters.md
     */
    public static class Method2 {
        public static class Solution {
            public int eliminateMaximum(int[] dist, int[] speed) {
                PriorityQueue<Double> minHeap = new PriorityQueue<>();
                for (int i = 0; i < dist.length; i++) {
                    // 样例 1 中，观察本行执行后 minHeap 的变化（节选）  [1.0] → [1.0,3.0] → [1.0,3.0,4.0]。
                    minHeap.add((double) dist[i] / speed[i]);
                }

                int res = 0;
                while (!minHeap.isEmpty()) {
                    if (res >= minHeap.poll()) {
                        return res;
                    }
                    res++;
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1921, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1921,\"name\":\"eliminateMaximum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,4],[1,1,1]],\"expected\":3},{\"inputs\":[[1,1,2,3],[1,1,1,1]],\"expected\":1},{\"inputs\":[[3,2,4],[5,3,2]],\"expected\":1}]}";
}
