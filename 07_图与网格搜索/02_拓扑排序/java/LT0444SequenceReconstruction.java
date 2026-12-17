package com.shinnlove.springall.algorithm.leetcode.graph_07.topological;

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
 * LeetCode 444 · 序列重建 / Sequence Reconstruction · Medium
 * 配套笔记  ../LT_0444_图与网格搜索_序列重建.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[[1,2],[1,3]]] → false
 * 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
 * 07_图与网格搜索 / 02_拓扑排序 · 全局 #1479
 * https://leetcode.cn/problems/sequence-reconstruction/
 * 拓扑排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0444.Sequence%20Reconstruction/README.md
 */
public class LT0444SequenceReconstruction {
    public boolean sequenceReconstruction(int[] nums, List<List<Integer>> sequences) {
        return new Method1.Solution().sequenceReconstruction(nums, sequences);
    }

    /**
     * 解法 1 · 拓扑排序
     * 要判断 $nums$ 是否为所有序列的唯一最短超序列。多个拓扑序意味着超序列不唯一。 把每个 $seq$ 的相邻对建成有向边并统计入度。队列里始终只能有一个入度为 $0$ 的点，才能逐步确定唯一顺序；一旦同时出现两个，返回失败。 循环结束时队列为空则全部排出，顺序唯一。不必与 $nums$ 逐位比较：唯一拓扑序若存在，只能是 $nums$（题目保证 $nums$ 是 $[1,n]$ 的排列且覆盖）。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点的个数和边的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0444.Sequence%20Reconstruction/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean sequenceReconstruction(int[] nums, List<List<Integer>> sequences) {
                int n = nums.length;
                int[] indeg = new int[n];
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (var seq : sequences) {
                    for (int i = 1; i < seq.size(); ++i) {
                        int a = seq.get(i - 1) - 1, b = seq.get(i) - 1;
                        g[a].add(b);
                        ++indeg[b];
                    }
                }
                Deque<Integer> q = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    if (indeg[i] == 0) {
                        q.offer(i);
                    }
                }
                while (q.size() == 1) {
                    int i = q.poll();
                    for (int j : g[i]) {
                        // 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                        if (--indeg[j] == 0) {
                            q.offer(j);
                        }
                    }
                }
                return q.isEmpty();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(444, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":444,\"name\":\"sequenceReconstruction\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],[[1,2],[1,3]]],\"expected\":false},{\"inputs\":[[1,2,3],[[1,2]]],\"expected\":false},{\"inputs\":[[1,2,3],[[1,2],[1,3],[2,3]]],\"expected\":true}]}";
}
