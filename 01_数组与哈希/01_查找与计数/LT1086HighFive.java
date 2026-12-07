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
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1506
 * https://leetcode.cn/problems/high-five/
 * 排序、Using 排序、Using Map and 大根堆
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
     * 解法 1 · 排序
     * 每名学生至少五门成绩，要最高五门的整数平均，并按编号升序输出。先按人收集分数再取最大的五门即可。 哈希表存各人的分数列表，扫到的最大编号为 $m$。从 $1$ 到 $m$ 依序对存在的列表用 `nlargest(5)` 求和整除 $5$。 空编号自然跳过，输出已按编号有序。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是学生的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1086.High%20Five/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] highFive(int[][] items) {
                int size = 0;
                PriorityQueue[] s = new PriorityQueue[101];
                int n = 5;
                for (int[] item : items) {
                    int i = item[0], score = item[1];
                    if (s[i] == null) {
                        ++size;
                        s[i] = new PriorityQueue<>(n);
                    }
                    s[i].offer(score);
                    if (s[i].size() > n) {
                        // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                        s[i].poll();
                    }
                }
                int[][] res = new int[size][2];
                int j = 0;
                for (int i = 0; i < 101; ++i) {
                    if (s[i] == null) {
                        continue;
                    }
                    int avg = sum(s[i]) / n;
                    res[j][0] = i;
                    res[j++][1] = avg;
                }
                return res;
            }

            private int sum(PriorityQueue<Integer> q) {
                int s = 0;
                while (!q.isEmpty()) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    s += q.poll();
                }
                return s;
            }
        }
    }

    /**
     * 解法 2 · Using 排序
     * We need to find each student's average of their top `5` scores. If we sort all items by student ID (ascending) and by score (descending), then for each student, their first `5` entries will be their highest scores. We can then group by student, sum their top `5` scores, and compute the average.
     * 时间: O(N log N) 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
     */
    public static class Method2 {
        public static class Solution {

            private int K;

            public int[][] highFive(int[][] items) {
                this.K = 5;

                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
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
                    int id = items[i][0];
                    int sum = 0;
                    // obtain total using the top 5 scores
                    for (int k = i; k < i + this.K; ++k)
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
     * 解法 3 · Using Map and 大根堆
     * Instead of sorting all items, we can use a map to group scores by student ID and a max heap for each student. The max heap naturally keeps the largest scores at the top, so extracting the top `5` is straightforward. Using a TreeMap (or sorted map) ensures students are processed in ID order.
     * 时间: O(N log N) 空间: O(N)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/high-five.md
     */
    public static class Method3 {
        public static class Solution {
            private int K;

            public int[][] highFive(int[][] items) {
                this.K = 5;
                TreeMap<Integer, Queue<Integer>> allScores = new TreeMap<>();
                for (int[] item : items) {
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
