package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;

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
 * LeetCode 1502 · 判断能否形成等差数列 / Can Make Arithmetic Progression From Sequence · Easy
 * 配套笔记  ../LT_1502_排序与分治_判断能否形成等差数列.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,1]] → true
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #459
 * https://leetcode.cn/problems/can-make-arithmetic-progression-from-sequence/
 * 排序 + 遍历、哈希表 + 数学、优化前
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1502.Can%20Make%20Arithmetic%20Progression%20From%20Sequence/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/196/a/1502.md
 */
public class LT1502CanMakeArithmeticProgressionFromSequence {
    public boolean canMakeArithmeticProgression(int[] arr) {
        return new Method1.Solution().canMakeArithmeticProgression(arr);
    }

    public boolean canMakeArithmeticProgressionV2(int[] arr) {
        return new Method2.Solution().canMakeArithmeticProgression(arr);
    }

    public boolean canMakeArithmeticProgressionV3(int[] arr) {
        return new Method3.Solution().canMakeArithmeticProgression(arr);
    }

    /**
     * 解法 1 · 排序 + 遍历
     * 判断数组能否重排成等差数列，一种直接做法是枚举所有排列再检查公差，排列数为 $n!$，即便 $n$ 只有一千也会过大。重排后相邻差必须相同，因此只需确定一种规范顺序。 将数组排序后，公差只能是相邻两项之差。从左到右核验每一对相邻差是否等于首项差即可。排序代价可接受，随后一次线性扫描便能判定。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1502.Can%20Make%20Arithmetic%20Progression%20From%20Sequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canMakeArithmeticProgression(int[] arr) {
                // 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(arr);
                int d = arr[1] - arr[0];
                for (int i = 2; i < arr.length; ++i) {
                    if (arr[i] - arr[i - 1] != d) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 哈希表 + 数学
     * 方法一依赖排序，时间为 $O(n log n)$。若等差数列存在，则公差由最小值 $a$ 与最大值 $b$ 唯一确定为 $d=(b-a)/(n-1)$，且须为整数。将元素放入哈希表后，只需检查 $a, a+d, \ldots, a+(n-1)d$ 是否均出现，从而在线性时间内完成判定。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1502.Can%20Make%20Arithmetic%20Progression%20From%20Sequence/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean canMakeArithmeticProgression(int[] arr) {
                int n = arr.length;
                int a = arr[0], b = arr[0];
                Set<Integer> s = new HashSet<>();
                for (int x : arr) {
                    // 1. a 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                    a = Math.min(a, x);
                    b = Math.max(b, x);
                    // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  [3] → [3,5] → [1,3,5]。
                    s.add(x);
                }
                if ((b - a) % (n - 1) != 0) {
                    return false;
                }
                int d = (b - a) / (n - 1);
                for (int i = 0; i < n; ++i) {
                    if (!s.contains(a + d * i)) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 3 · 优化前
     * 对于等差数列 $$ m, m+d,m+2d,\ldots,M $$ 每个数可以看成 $m + k· d$。 如果 $k = 0,1,2,\ldots,n-1$ 各恰好出现一次，那么 $arr$ 可以重排成等差数列。 遍历 $arr$，如果 $arr[i] = m + k· d$，那么 $$ k = \dfrac{arr[i] - m}{d} $$ 所以 $arr[i] - m$ 必须是 $d$ 的倍数。 用一个长为 $n$ 的布尔数组记录每个 $k$ 是否遇到过，从而判断是否有重复的 $k$。
     * 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/196/a/1502.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean canMakeArithmeticProgression(int[] arr) {
                // 1. 给 mn 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int mn = Integer.MAX_VALUE;
                int mx = Integer.MIN_VALUE;
                for (int x : arr) {
                    // 2. mn 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                    mn = Math.min(mn, x);
                    mx = Math.max(mx, x);
                }
                if (mn == mx) { // 特殊情况：公差为 0 的等差数列
                    return true;
                }

                int n = arr.length;
                if ((mx - mn) % (n - 1) > 0) { // 公差必须是整数
                    return false;
                }
                int d = (mx - mn) / (n - 1); // 公差

                boolean[] has = new boolean[n];
                for (int x : arr) {
                    int k = (x - mn) / d;
                    if ((x - mn) % d > 0 || has[k]) { // k 不是整数或者之前遇到过
                        return false;
                    }
                    has[k] = true;
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1502, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1502,\"name\":\"canMakeArithmeticProgression\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1]],\"expected\":true},{\"inputs\":[[1,2,4]],\"expected\":false}]}";
}
