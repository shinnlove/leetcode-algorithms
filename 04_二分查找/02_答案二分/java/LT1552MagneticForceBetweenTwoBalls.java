package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 1552 · 两球之间的磁力 / Magnetic Force Between Two Balls · Medium
 * 配套笔记  ../LT_1552_二分查找_两球之间的磁力.md
 * 间距越大越难放满，求最大可行间距。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,7],3] → 3
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #498
 * https://leetcode.cn/problems/magnetic-force-between-two-balls/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1552.Magnetic%20Force%20Between%20Two%20Balls/README.md
 */
public class LT1552MagneticForceBetweenTwoBalls {
    public int maxDistance(int[] position, int m) {
        return new Method1.Solution().maxDistance(position, m);
    }

    /**
     * 解法 1 · 二分查找
     * 在篮子上放 $m$ 个球，最大化任意两球间距的最小值。位置坐标达 $10^9$，不能按间距枚举所有放法； $n≤ 10^5$，需要更快的判定。 间距越大能放下的球越少，存在单调性。排序后二分间距 $f$，从左到右贪心：与上一球距离至少为 $f$ 才放入。用「无法放下 $m$ 个」作为二分键，第一个失败的 $f$ 的前驱即为最大可行间距。 我们注意到，任意两球间的最小磁力越大，能够放入的球的数量就越少，这存在着单调性。我们可以使用二分查找，找到最大的最小磁力，使得能够放入的球的数量不小于 $m$。 我们首先对篮子的位置进行排序，然后使用二分查找的方法，定义二分查找的左边界 $l = 1$，右边界 $r = position[n - 1]$，其中 $n$ 为篮子的数量。在每次二分查找的过程中，我们计算取中值 $m = (l + r + 1) / 2$，然后判断是否存在一种放置球的方法，使得能够放入的球的数量不小于 $m$。
     * 时间复杂度 O(n log n + n log M)，空间复杂度 O(log n)。其中 n 和 M 分别为篮子的数量和篮子的位置的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1552.Magnetic%20Force%20Between%20Two%20Balls/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] position;

            public int maxDistance(int[] position, int m) {
                // 在篮子上放 m 个球，最大化任意两球间距的最小值。位置坐标达 10^9，不能按间距枚举所有放法； n\le 10^5，需要更快的判定。 间距越大能放下的球越少，存在单调性。排序后二分间距 f，从左到右贪心：与上一球距离至少为 f 才放入。用「无法放下 m 个」作为二分键，第一个失败的 f 的前驱即为最大可行间距。
                // 1. 先使 position 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(position);
                this.position = position;
                int l = 1, r = position[position.length - 1];
                while (l < r) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r + 1) >> 1;
                    if (count(mid) >= m) {
                        l = mid;
                    } else {
                        r = mid - 1;
                    }
                }
                return l;
            }

            private int count(int f) {
                int prev = position[0];
                int cnt = 1;
                for (int curr : position) {
                    if (curr - prev >= f) {
                        ++cnt;
                        // 3. 样例 1 中，观察本行执行后 prev 的变化（节选）  7 → 3 → 7 → 4。
                        prev = curr;
                    }
                }
                return cnt;
            }
        }
    }


    /**
     * 解法 2 · 二分查找、排序、双指针
     * 与首解相比，省去二分定位。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。
     * 时间 O(sort + nlog (max - min))，空间 O(sort)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1552.%20Magnetic%20Force%20Between%20Two%20Balls
     */
    public static class Method2 {
        public static class Solution {
          public int maxDistance(int[] position, int m) {
            // 1. 先把 position 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
            Arrays.sort(position);

            int l = 1;
            int r = position[position.length - 1] - position[0];

            while (l < r) {
              // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
              final int mid = r - (r - l) / 2;
              if (numBalls(position, mid) >= m) // There're too many balls.
                l = mid;
              else // There're too few balls.
                r = mid - 1;
            }

            return l;
          }

          private int numBalls(int[] position, int force) {
            int balls = 0;
            // 3. 样例 1 中，观察本行执行后 prevPosition 的变化（节选）  -4 → -2 → -3。
            int prevPosition = -force;
            for (final int pos : position)
              if (pos - prevPosition >= force) {
                balls++;
                prevPosition = pos;
              }
            return balls;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1552, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1552,\"name\":\"maxDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,7],3],\"expected\":3},{\"inputs\":[[5,4,3,2,1,1000000000],2],\"expected\":999999999}]}";
}
