package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 1086 · 前五科的均分 / High Five · Easy
 * 配套笔记  ../LT_1086_数组与哈希_前五科的均分.md
 * 自测  同一学生有 6 科成绩，其中两科同为 100 分。如果先把分数去重，会漏掉哪一科？
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1506
 * https://leetcode.cn/problems/high-five/
 * 按学号维护大小为 5 的小根堆、学号升序与成绩降序排序、按学号分组建大根堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1086.High%20Five/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
 */
public class LT1086HighFive {
    public int[][] highFive(int[][] items) {
        return new Method1.Solution().highFive(items);
    }

    public int[][] highFiveV2(int[][] items) {
        return new Method2.Solution().highFive(items);
    }

    public int[][] highFiveV3(int[][] items) {
        return new Method3.Solution().highFive(items);
    }

    /**
     * 解法 1 · 按学号维护大小为 5 的小根堆
     * 给每名学生分配一个小根堆。读到新成绩时先入堆，若堆内已有六科，就删掉最小值。即使未来还会收到更高分，这条被删的成绩也不会再挤进前五。
     * 按学号递增遍历，跳过空位。每人至少五科，最后保留的五个数相加并整除 5 即得均分。
     * 时间 O(N + U)，辅助空间 O(U)。N 为成绩条数，U 为学号上限。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1086.High%20Five/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] highFive(int[][] items) {
                int size = 0;
                // 学号范围是 1 到 1000。下标 0 留空，分数上限 100 与数组容量无关。
                PriorityQueue[] s = new PriorityQueue[1001];
                int n = 5;
                for (int[] item : items) {
                    int i = item[0], score = item[1];
                    if (s[i] == null) {
                        ++size;
                        s[i] = new PriorityQueue<>(n);
                    }
                    // 构造器中的 n 只是初始容量。必须主动移除六科中的最低分。
                    s[i].offer(score);
                    if (s[i].size() > n) {
                        s[i].poll();
                    }
                }
                int[][] res = new int[size][2];
                int j = 0;
                for (int i = 1; i < s.length; ++i) {
                    if (s[i] == null) {
                        continue;
                    }
                    // 1. 样例 1 中，观察本行执行后 avg 的变化（节选）  87 → 88。
                    int avg = sum(s[i]) / n;
                    res[j][0] = i;
                    res[j++][1] = avg;
                }
                return res;
            }

            private int sum(PriorityQueue<Integer> q) {
                int s = 0;
                while (!q.isEmpty()) {
                    // 2. poll 会取出并删除当前最小值。求和后该学生的堆已清空。
                    s += q.poll();
                }
                return s;
            }
        }
    }

    /**
     * 解法 2 · 学号升序与成绩降序排序
     * 先按学号升序排，学号相同时按成绩降序排。每组开头的五条恰好是该学生最高的五科。
     * 算完均分后，指针要越过这名学生的整组记录。若只前进五格，剩余的低分会被误当作一名新学生的成绩。
     * 时间 O(N log N)，辅助空间 O(N)。N 为成绩条数。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
     */
    public static class Method2 {
        public static class Solution {

            private int K;

            public int[][] highFive(int[][] items) {
                this.K = 5;

                Arrays.sort(
                        items,
                        new Comparator<int[]>() {
                            @Override
                            public int compare(int[] a, int[] b) {
                                if (a[0] != b[0])
                                    // item with lower id goes first
                                    return a[0] - b[0];
                                // in case of tie for ids, item with higher score goes first
                                return b[1] - a[1];
                            }
                        });

                List<int[]> solution = new ArrayList<>();
                int n = items.length;
                int i = 0;
                while (i < n) {
                    // 1. 样例 1 中，观察本行执行后 id 的变化（节选）  1 → 2。
                    int id = items[i][0];
                    int sum = 0;
                    // obtain total using the top 5 scores
                    for (int k = i; k < i + this.K; ++k)
                        // 2. 本轮对 sum 的贡献是 items[k][1]。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += items[k][1];
                    // ignore all the other scores for the same id
                    while (i < n && items[i][0] == id)
                        i++;
                    solution.add(new int[] {id, sum / this.K});
                }

                int[][] solutionArray = new int[solution.size()][];
                return solution.toArray(solutionArray);
            }
        }
    }

    /**
     * 解法 3 · 按学号分组建大根堆
     * 将每人的全部成绩放入大根堆。按学号升序逐个处理学生，对每个堆连续弹出五次，再求整数平均分。
     * TreeMap 已按学号排列。用降序比较器构造 PriorityQueue，让最高分优先弹出。
     * 时间 O(N log N)，辅助空间 O(N)。N 为成绩条数。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
     */
    public static class Method3 {
        public static class Solution {
            private int K;

            public int[][] highFive(int[][] items) {
                this.K = 5;
                TreeMap<Integer, Queue<Integer>> allScores = new TreeMap<>();
                for (int[] item : items) {
                    // 1. 样例 1 中，观察本行执行后 id 的变化（节选）  1 → 1 → 2 → 2。
                    int id = item[0];
                    int score = item[1];
                    if (!allScores.containsKey(id))
                        // max heap
                        allScores.put(id, new PriorityQueue<>((a,b) -> b - a));
                    // Add score to the max heap
                    allScores.get(id).add(score);
                }

                List<int[]> solution = new ArrayList<>();

                for (int id : allScores.keySet()) {
                    int sum = 0;
                    // obtain the top k scores (k = 5)
                    for (int i = 0; i < this.K; ++i)
                        // 2. 本轮对 sum 的贡献是 allScores.get(id).poll()。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += allScores.get(id).poll();
                    solution.add(new int[] {id, sum / this.K});
                }
                int[][] solutionArray = new int[solution.size()][];
                return solution.toArray(solutionArray);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1086, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1086,\"name\":\"highFive\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,91],[1,92],[2,93],[2,97],[1,60],[2,77],[1,65],[1,87],[1,100],[2,100],[2,76]]],\"expected\":[[1,87],[2,88]]},{\"inputs\":[[[1,100],[7,100],[1,100],[7,100],[1,100],[7,100],[1,100],[7,100],[1,100],[7,100]]],\"expected\":[[1,100],[7,100]]}]}";
}
