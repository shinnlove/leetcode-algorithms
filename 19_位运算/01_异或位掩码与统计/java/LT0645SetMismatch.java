package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 645 · 错误的集合 / Set Mismatch · Easy
 * 配套笔记  ../LT_0645_位运算_错误的集合.md
 * 同时找重复值与缺失值。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,4]] → [2,3]
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #428
 * https://leetcode.cn/problems/set-mismatch/
 * 数学、哈希表、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0645.Set%20Mismatch/README.md
 */
public class LT0645SetMismatch {
    public int[] findErrorNums(int[] nums) {
        return new Method1.Solution().findErrorNums(nums);
    }

    public int[] findErrorNumsV2(int[] nums) {
        return new Method2.Solution().findErrorNums(nums);
    }

    public int[] findErrorNumsV3(int[] nums) {
        return new Method3.Solution().findErrorNums(nums);
    }

    /**
     * 解法 1 · 数学
     * $[1,n]$ 中一数重复、一数缺失。扫描标记即可，也可用和差一次求出。 记 $s$ 为数组和、 $s_2$ 为去重和、 $s_1$ 为 $1..n$ 之和。则重复为 $s-s_2$，缺失为 $s_1-s_2$。 我们用 $s_1$ 表示 $[1,..n]$ 所有数字的和，用 $s_2$ 表示数组 $nums$ 去重后的数字和，用 $s$ 表示数组 $nums$ 的数字和。 那么 $s - s_2$ 就是重复的数字，而 $s_1 - s_2$ 就是缺失的数字。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。需要额外的空间对数组去重。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0645.Set%20Mismatch/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] findErrorNums(int[] nums) {
                int n = nums.length;
                int s1 = (1 + n) * n / 2;
                int s2 = 0;
                Set<Integer> set = new HashSet<>();
                int s = 0;
                for (int x : nums) {
                    if (set.add(x)) {
                        // 1. 样例 1 中，观察本行执行后 s2 的变化（节选）  1 → 3 → 7。
                        s2 += x;
                    }
                    // 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                }
                return new int[] {s - s2, s1 - s2};
            }
        }
    }

    /**
     * 解法 2 · 哈希表
     * 数学法依赖去重集合。直接计每个值的出现次数，出现 $2$ 次与 $0$ 次的即答案，读写更直观。 我们也可以一种更加直观的方法，直接用哈希表 $cnt$ 统计数组 $nums$ 中每个数字出现的次数。 接下来遍历 $x \in [1, n]$，如果 $cnt[x] = 2$，那么 $x$ 就是重复的数字，如果 $cnt[x] = 0$，那么 $x$ 就是缺失的数字。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0645.Set%20Mismatch/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] findErrorNums(int[] nums) {
                int n = nums.length;
                Map<Integer, Integer> cnt = new HashMap<>(n);
                for (int x : nums) {
                    // 1. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(x, 1, Integer::sum);
                }
                int[] ans = new int[2];
                for (int x = 1; x <= n; ++x) {
                    // 2. 查 cnt 时，键 x 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    int t = cnt.getOrDefault(x, 0);
                    if (t == 2) {
                        ans[0] = x;
                    } else if (t == 0) {
                        ans[1] = x;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 位运算
     * 前两法都要线性额外空间。把 $nums$ 与 $1..n$ 全部异或得到 $a\oplus b$，再用 $lowbit$ 分组，两组分别异或出 $a,b$，看谁出现在数组里即知重复与缺失。 根据异或运算的性质，对于整数 $x$，有 $x \oplus x = 0$ 以及 $x \oplus 0 = x$，因此我们对数组 $nums$ 中的所有元素以及 $i \in [1, n]$ 的所有数字进行异或运算，可以消除出现两次的数字，最终只留下缺失的数字和重复的数字的异或结果，即 $xs = a \oplus b$。 由于这两个数字不相等，因此异或结果中至少存在一位为 $1$。我们通过 $lowbit$ 运算找到异或结果中最低位的 $1$，然后将数组 $nums$ 中所有数字以及 $i \in [1, n]$ 的所有数字按照该位是否为 $1$ 分为两组，这样两个数字就被分到了不同的组中。其中一组数字的异或结果为 $a$，另一组数字的异或结果为 $b$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0645.Set%20Mismatch/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] findErrorNums(int[] nums) {
                int n = nums.length;
                int xs = 0;
                for (int i = 1; i <= n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 xs 的变化（节选）  0 → 0 → 1 → 1。
                    xs ^= i ^ nums[i - 1];
                }
                int lb = xs & -xs;
                int a = 0;
                for (int i = 1; i <= n; ++i) {
                    if ((i & lb) > 0) {
                        // 2. 相同的比特异或得到 0，对同一个值异或两次会恢复原值。
                        a ^= i;
                    }
                    if ((nums[i - 1] & lb) > 0) {
                        a ^= nums[i - 1];
                    }
                }
                int b = xs ^ a;
                for (int i = 0; i < n; ++i) {
                    if (nums[i] == a) {
                        return new int[] {a, b};
                    }
                }
                return new int[] {b, a};
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(645, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":645,\"name\":\"findErrorNums\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,4]],\"expected\":[2,3]},{\"inputs\":[[1,1]],\"expected\":[1,2]}]}";
}
