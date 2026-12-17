package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;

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
 * LeetCode 1943 · 描述绘画结果 / Describe the Painting · Medium
 * 配套笔记  ../LT_1943_前后缀与差分_描述绘画结果.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,4,5],[4,7,7],[1,7,9]]] → [[1,4,14],[4,7,16]]
 * 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
 * 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1569
 * https://leetcode.cn/problems/describe-the-painting/
 * 差分数组、有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1943.Describe%20the%20Painting/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1943.%20Describe%20the%20Painting
 */
public class LT1943DescribeThePainting {
    public List<List<Long>> splitPainting(int[][] segments) {
        return new Method1.Solution().splitPainting(segments);
    }

    public List<List<Long>> splitPaintingV2(int[][] segments) {
        return new Method2.Solution().splitPainting(segments);
    }

    /**
     * 解法 1 · 差分数组
     * 重叠区间混色，输出每种颜色连续且非空的段。按段切分再扫描重叠为 $O(n^2)$。 端点处颜色增减可用差分：左端加色、右端减色。将端点排序后做前缀和，相邻端点之间若和不为零即为一段混色。 哈希记录差分，排序后线性扫一遍即可。
     * 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1943.Describe%20the%20Painting/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Long>> splitPainting(int[][] segments) {
                TreeMap<Integer, Long> d = new TreeMap<>();
                for (int[] e : segments) {
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 4 → 1。
                    int l = e[0], r = e[1], c = e[2];
                    d.put(l, d.getOrDefault(l, 0L) + c);
                    d.put(r, d.getOrDefault(r, 0L) - c);
                }
                List<List<Long>> ans = new ArrayList<>();
                long i = 0, j = 0;
                long cur = 0;
                for (Map.Entry<Integer, Long> e : d.entrySet()) {
                    if (Objects.equals(e.getKey(), d.firstKey())) {
                        i = e.getKey();
                    } else {
                        j = e.getKey();
                        if (cur > 0) {
                            ans.add(Arrays.asList(i, j, cur));
                        }
                        i = j;
                    }
                    // 2. 本轮对 cur 的贡献是 e.getValue()。手推时保留累加前后的两个值，检查是否多算了一次。
                    cur += e.getValue();
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 有序集合
     * 时间 O(sort + nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1943.%20Describe%20the%20Painting
     */
    public static class Method2 {
        public static class Solution {
          public List<List<Long>> splitPainting(int[][] segments) {
            List<List<Long>> ans = new ArrayList<>();
            int prevIndex = 0;
            long runningMix = 0;
            TreeMap<Integer, Long> line = new TreeMap<>();

            for (int[] segment : segments) {
              final int start = segment[0];
              final int end = segment[1];
              final int color = segment[2];
              // 1. 样例 1 中，观察本行执行后 line 的变化（节选）  {1:5} → {1:5,4:2} → {1:14,4:2,7:-7}。
              line.merge(start, (long) color, Long::sum);
              line.merge(end, (long) -color, Long::sum);
            }

            for (Map.Entry<Integer, Long> entry : line.entrySet()) {
              final int i = entry.getKey();
              final long mix = entry.getValue();
              // 2. 边界自测  令 runningMix 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (runningMix > 0)
                ans.add(List.of((long) prevIndex, (long) i, runningMix));
              runningMix += mix;
              prevIndex = i;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1943, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1943,\"name\":\"splitPainting\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,4,5],[4,7,7],[1,7,9]]],\"expected\":[[1,4,14],[4,7,16]]},{\"inputs\":[[[1,7,9],[6,8,15],[8,10,7]]],\"expected\":[[1,6,9],[6,7,24],[7,8,15],[8,10,7]]},{\"inputs\":[[[1,4,5],[1,4,7],[4,7,1],[4,7,11]]],\"expected\":[[1,4,12],[4,7,12]]}]}";
}
