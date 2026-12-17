package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 2615 · 等值距离和 / Sum of Distances · Medium
 * 配套笔记  ../LT_2615_前后缀与差分_等值距离和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,1,1,2]] → [5,0,3,4,0]
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1055
 * https://leetcode.cn/problems/sum-of-distances/
 * 哈希表 + 前缀和、相同元素分组+前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2615.Sum%20of%20Distances/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/340/b/README.md
 */
public class LT2615SumOfDistances {
    public long[] distance(int[] nums) {
        return new Method1.Solution().distance(nums);
    }

    public long[] distanceV2(int[] nums) {
        return new Method2.Solution().distance(nums);
    }

    /**
     * 解法 1 · 哈希表 + 前缀和
     * 对每个下标求它与所有同值下标的距离和。若对每个位置扫描全体同值下标， $n ≤ 10^5$ 时最坏平方。 同一值的下标已有序。相邻两项距离变化时，左侧贡献按左侧个数增加，右侧贡献按右侧个数减少，可用两个累加器线性扫过该组。 先按值收集下标列表，再对每组做这次前缀转移。 我们先用哈希表 $d$ 记录数组 $nums$ 中每个元素对应的下标列表，即 $d[x]$ 表示数组 $nums$ 中所有值为 $x$ 的下标列表。 对于哈希表 $d$ 中的每个值列表 $idx$，我们可以计算出 $idx$ 中每个下标 $i$ 对应的 $arr[i]$ 的值。对于第一个下标 $idx[0]$，右边所有下标距离 $idx[0]$ 的和 $right=\sum_{i=0}^{m-1} - idx[0] × m$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2615.Sum%20of%20Distances/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long[] distance(int[] nums) {
                // 对每个下标求它与所有同值下标的距离和。若对每个位置扫描全体同值下标， n \le 10^5 时最坏平方。 同一值的下标已有序。相邻两项距离变化时，左侧贡献按左侧个数增加，右侧贡献按右侧个数减少，可用两个累加器线性扫过该组。 先按值收集下标列表，再对每组做这次前缀转移。
                int n = nums.length;
                long[] ans = new long[n];
                Map<Integer, List<Integer>> d = new HashMap<>();
                for (int i = 0; i < n; ++i) {
                    d.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
                }
                for (List<Integer> idx : d.values()) {
                    int m = idx.size();
                    long left = 0;
                    // 样例 1 中，观察本行执行后 right 的变化（节选）  0 → -4 → -1。
                    long right = -1L * m * idx.get(0);
                    for (int i : idx) {
                        right += i;
                    }
                    for (int i = 0; i < m; ++i) {
                        ans[idx.get(i)] = left + right;
                        if (i + 1 < m) {
                            left += (idx.get(i + 1) - idx.get(i)) * (i + 1L);
                            right -= (idx.get(i + 1) - idx.get(i)) * (m - i - 1L);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 相同元素分组+前缀和
     * 见【周赛 340】。 按照相同元素分组后再计算。 这里的思路和 2602. 使数组元素全部相等的最少操作次数（题解）是一样的。由于目标位置就是数组中的下标，无需二分。
     * 按值将下标分组，分别计算前后贡献。期望 O(n) 时间及 O(n) 辅助空间。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/340/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long[] distance(int[] nums) {
                int n = nums.length;
                var groups = new HashMap<Integer, List<Integer>>();
                for (int i = 0; i < n; ++i) // 相同元素分到同一组，记录下标
                    groups.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);

                var ans = new long[n];
                var s = new long[n + 1];
                for (var a : groups.values()) {
                    int m = a.size();
                    for (int i = 0; i < m; ++i)
                        s[i + 1] = s[i] + a.get(i); // 前缀和
                    for (int i = 0; i < m; ++i) {
                        // 样例 1 中，观察本行执行后 target 的变化（节选）  0 → 2 → 3 → 4。
                        int target = a.get(i);
                        long left = (long) target * i - s[i]; // 蓝色面积
                        long right = s[m] - s[i] - (long) target * (m - i); // 绿色面积
                        ans[target] = left + right;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2615, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2615,\"name\":\"distance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,1,1,2]],\"expected\":[5,0,3,4,0]},{\"inputs\":[[0,5,3]],\"expected\":[0,0,0]}]}";
}
