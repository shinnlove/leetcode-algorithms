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
 * LeetCode 1710 · 卡车上的最大单元数 / Maximum Units on a Truck · Easy
 * 配套笔记  ../LT_1710_贪心_卡车上的最大单元数.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,3],[2,2],[3,1]],4] → 8
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #565
 * https://leetcode.cn/problems/maximum-units-on-a-truck/
 * 贪心 + 排序、计数排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1710.Maximum%20Units%20on%20a%20Truck/README.md
 */
public class LT1710MaximumUnitsOnATruck {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        return new Method1.Solution().maximumUnits(boxTypes, truckSize);
    }

    public int maximumUnitsV2(int[][] boxTypes, int truckSize) {
        return new Method2.Solution().maximumUnits(boxTypes, truckSize);
    }

    /**
     * 解法 1 · 贪心 + 排序
     * 卡车容量按箱计数，而目标是单元数最大。同类箱单元数相同，应优先装单元密度高的箱子。 按每箱单元数降序排序后，依次装入 $min(truckSize,\text{箱数})$ 个，更新剩余容量，容量耗尽即停。 根据题意，我们应该选择尽可能多的单元数，因此，我们先对 `boxTypes` 按照单元数从大到小的顺序排列。 然后从前往后遍历 `boxTypes`，选择最多 $truckSize$ 个箱子，累加单元数。
     * 时间复杂度 O(n log n)。其中 n 表示二维数组 boxTypes 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1710.Maximum%20Units%20on%20a%20Truck/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumUnits(int[][] boxTypes, int truckSize) {
                Arrays.sort(boxTypes, (a, b) -> b[1] - a[1]);
                int ans = 0;
                for (int[] e : boxTypes) {
                    int a = e[0], b = e[1];
                    // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  3 → 7 → 8。
                    ans += b * Math.min(truckSize, a);
                    truckSize -= a;
                    // 2. 边界自测  令 truckSize 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (truckSize <= 0) {
                        break;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 计数排序
     * 方法一的排序代价为 $O(n log n)$。每箱单元数不超过 $1000$，可用计数数组按值下标存放箱数。 从 $1000$ 扫到 $1$，按单元数从大到小装车，线性完成同一贪心。 我们还可以利用计数排序的思想，开一个长度为 $1001$ 的数组 $cnt$，其中 $cnt[b]$ 表示单元数为 $b$ 的箱子的数量。 然后从单元数最大的箱子开始，选择最多 `truckSize` 个箱子，累加单元数。
     * 时间复杂度 O(M)。其中 M 是单元数的最大值。本题中 M=1000。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1710.Maximum%20Units%20on%20a%20Truck/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maximumUnits(int[][] boxTypes, int truckSize) {
                int[] cnt = new int[1001];
                for (int[] e : boxTypes) {
                    int a = e[0], b = e[1];
                    cnt[b] += a;
                }
                int ans = 0;
                for (int b = 1000; b > 0 && truckSize > 0; --b) {
                    int a = cnt[b];
                    // 1. 边界自测  令 a 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (a > 0) {
                        ans += b * Math.min(truckSize, a);
                        // 2. 样例 1 中，观察本行执行后 truckSize 的变化（节选）  3 → 1 → -2。
                        truckSize -= a;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1710, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1710,\"name\":\"maximumUnits\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3],[2,2],[3,1]],4],\"expected\":8},{\"inputs\":[[[5,10],[2,5],[4,7],[3,9]],10],\"expected\":91}]}";
}
