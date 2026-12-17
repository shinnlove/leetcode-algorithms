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
 * LeetCode 2001 · 可互换矩形的组数 / Number of Pairs of Interchangeable Rectangles · Medium
 * 配套笔记  ../LT_2001_数组与哈希_可互换矩形的组数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[4,8],[3,6],[10,20],[15,30]]] → 6
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1778
 * https://leetcode.cn/problems/number-of-pairs-of-interchangeable-rectangles/
 * 数学 + 哈希表、哈希表 (两次扫描)、哈希表 (单次扫描)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2001.Number%20of%20Pairs%20of%20Interchangeable%20Rectangles/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-pairs-of-interchangeable-rectangles.md
 */
public class LT2001NumberOfPairsOfInterchangeableRectangles {
    public long interchangeableRectangles(int[][] rectangles) {
        return new Method1.Solution().interchangeableRectangles(rectangles);
    }

    public long interchangeableRectanglesV2(int[][] rectangles) {
        return new Method2.Solution().interchangeableRectangles(rectangles);
    }

    public long interchangeableRectanglesV3(int[][] rectangles) {
        return new Method3.Solution().interchangeableRectangles(rectangles);
    }

    /**
     * 解法 1 · 数学 + 哈希表
     * 可互换当且仅当宽高比相同。 $n ≤ 10^5$，两两比较比值会达到平方级，难以接受。 浮点除法存在精度误差，不能直接用 $w/h$ 作为键。将 $(w,h)$ 除以 $\gcd(w,h)$ 后，同一最简分数对应同一对整数。 为此用哈希表统计每个最简对出现次数；每读入一个矩形，先累加已有同比例个数，再写入计数，避免组合数的二次扫描。
     * 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 和 M 分别是矩形的数量和矩形的最大边长。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2001.Number%20of%20Pairs%20of%20Interchangeable%20Rectangles/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long interchangeableRectangles(int[][] rectangles) {
                long ans = 0;
                Map<Long, Integer> cnt = new HashMap<>();
                for (var e : rectangles) {
                    // 1. 样例 1 中，观察本行执行后 w 的变化（节选）  4 → 3 → 10 → 15。
                    int w = e[0], h = e[1];
                    int g = gcd(w, h);
                    w /= g;
                    h /= g;
                    long x = (long) w * 100001 + h;
                    // 2. 查 cnt 时，键 x 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    ans += cnt.getOrDefault(x, 0);
                    cnt.merge(x, 1, Integer::sum);
                }
                return ans;
            }

            private int gcd(int a, int b) {
                return b == 0 ? a : gcd(b, a % b);
            }
        }
    }

    /**
     * 解法 2 · 哈希表 (两次扫描)
     * Instead of comparing every pair, we can group rectangles by their aspect ratio. Rectangles with the same ratio form a group, and any two rectangles in the same group are interchangeable. If a group has `c` rectangles, the number of pairs is `c * (c-1) / 2` (choosing 2 from `c`). We use a hash map to count how many rectangles share each ratio.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-pairs-of-interchangeable-rectangles.md
     */
    public static class Method2 {
        public static class Solution {
            public long interchangeableRectangles(int[][] rectangles) {
                HashMap<Double, Integer> count = new HashMap<>();
                for (int[] rect : rectangles) {
                    double ratio = (double) rect[0] / rect[1];
                    // 查 count 时，键 ratio 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    count.put(ratio, count.getOrDefault(ratio, 0) + 1);
                }

                long res = 0;
                for (int c : count.values()) {
                    if (c > 1) {
                        res += (c * 1L * (c - 1)) / 2;
                    }
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 哈希表 (单次扫描)
     * We can optimize the two-pass approach into a single pass. As we process each rectangle, we check how many rectangles with the same ratio we have seen before. Each previously seen rectangle with the same ratio forms a new interchangeable pair with the current rectangle. This way, we count pairs incrementally as we go.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-pairs-of-interchangeable-rectangles.md
     */
    public static class Method3 {
        public static class Solution {
            public long interchangeableRectangles(int[][] rectangles) {
                HashMap<Double, Integer> count = new HashMap<>();
                long res = 0;
                for (int[] rect : rectangles) {
                    double ratio = (double) rect[0] / rect[1];
                    // 查 count 时，键 ratio 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    res += count.getOrDefault(ratio, 0);
                    count.put(ratio, count.getOrDefault(ratio, 0) + 1);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2001, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2001,\"name\":\"interchangeableRectangles\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[4,8],[3,6],[10,20],[15,30]]],\"expected\":6},{\"inputs\":[[[4,5],[7,8]]],\"expected\":0}]}";
}
