package com.shinnlove.springall.algorithm.leetcode.heap_09.greedy;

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
 * LeetCode 3362 · 零数组变换 III / Zero Array Transformation III · Medium
 * 配套笔记  ../LT_3362_堆与TopK_零数组变换_III.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,0,2],[[0,2],[0,2],[1,1]]] → 1
 * 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
 * 09_堆与TopK / 04_堆辅助贪心 · 全局 #822
 * https://leetcode.cn/problems/zero-array-transformation-iii/
 * 贪心 + 差分数组 + 优先队列、BFS、排序、有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3362.Zero%20Array%20Transformation%20III/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3362.%20Zero%20Array%20Transformation%20III
 */
public class LT3362ZeroArrayTransformationIII {
    public int maxRemoval(int[] nums, int[][] queries) {
        return new Method1.Solution().maxRemoval(nums, queries);
    }

    public int maxRemovalV2(int[] nums, int[][] queries) {
        return new Method2.Solution().maxRemoval(nums, queries);
    }

    /**
     * 解法 1 · 贪心 + 差分数组 + 优先队列
     * 与前两题不同，询问可任选子集，目标是尽量少用（即多剩）。每位 $i$ 需要至少 $nums[i]$ 次覆盖，否则无解。 按左端排序后扫描 $i$：把已开始的区间右端丢进最大堆。仅当当前覆盖不足时，才取出仍覆盖 $i$ 的最晚结束区间。 最晚结束的区间对后续更有用，因此贪心保留它们到不得不取之时。差分数组在 $r+1$ 处回退覆盖。堆中剩余即为未使用的询问数。 我们希望尽可能多地「移除」区间查询，但又要保证对每个位置 $i$ 来说，被选中、覆盖到它的查询次数 $s(i)$ 至少达到原数组值 $nums[i]$，这样才能把该位置的值“减”到 0 或以下。如果对于某个位置 $i$ 无法满足 $s(i)≥nums[i]$，就说明再多选任何查询都不可能让该位置归零，返回 $-1$。
     * 时间复杂度 O(n + m log m)，空间复杂度 O(n + m)。其中 n 是数组的长度，而 m 是查询的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3362.Zero%20Array%20Transformation%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxRemoval(int[] nums, int[][] queries) {
                // 与前两题不同，询问可任选子集，目标是尽量少用（即多剩）。每位 i 需要至少 nums[i] 次覆盖，否则无解。 按左端排序后扫描 i：把已开始的区间右端丢进最大堆。仅当当前覆盖不足时，才取出仍覆盖 i 的最晚结束区间。 最晚结束的区间对后续更有用，因此贪心保留它们到不得不取之时。差分数组在 r+1 处回退覆盖。堆中剩余即为未使用的询问数。
                Arrays.sort(queries, (a, b) -> Integer.compare(a[0], b[0]));
                PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
                int n = nums.length;
                int[] d = new int[n + 1];
                int s = 0, j = 0;
                for (int i = 0; i < n; i++) {
                    // 1. 本轮对 s 的贡献是 d[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += d[i];
                    while (j < queries.length && queries[j][0] <= i) {
                        // 2. 样例 1 中，观察本行执行后 pq 的变化（节选）  [2] → [2,2] → [1]。
                        pq.offer(queries[j][1]);
                        j++;
                    }
                    while (s < nums[i] && !pq.isEmpty() && pq.peek() >= i) {
                        s++;
                        // 3. d 以 pq.poll() + 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        d[pq.poll() + 1]--;
                    }
                    if (s < nums[i]) {
                        return -1;
                    }
                }
                return pq.size();
            }
        }
    }

    /**
     * 解法 2 · BFS、排序、有序集合
     * 时间 O(n + qlog q)，空间 O(q)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3362.%20Zero%20Array%20Transformation%20III
     */
    public static class Method2 {
        public static class Solution {
          public int maxRemoval(int[] nums, int[][] queries) {
            int queryIndex = 0;
            Queue<Integer> available = new PriorityQueue<>(Collections.reverseOrder()); // available `r`s
            Queue<Integer> running = new PriorityQueue<>();                             // running `r`s

            Arrays.sort(queries, Comparator.comparingInt((int[] query) -> query[0]));

            for (int i = 0; i < nums.length; ++i) {
              while (queryIndex < queries.length && queries[queryIndex][0] <= i)
                available.offer(queries[queryIndex++][1]);
              while (!running.isEmpty() && running.peek() < i)
                running.poll();
              while (nums[i] > running.size()) {
                if (available.isEmpty() || available.peek() < i)
                  return -1;
                running.offer(available.poll());
              }
            }

            return available.size();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3362, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3362,\"name\":\"maxRemoval\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,0,2],[[0,2],[0,2],[1,1]]],\"expected\":1},{\"inputs\":[[1,1,1,1],[[1,3],[0,2],[1,3],[1,2]]],\"expected\":2},{\"inputs\":[[1,2,3,4],[[0,3]]],\"expected\":-1}]}";
}
