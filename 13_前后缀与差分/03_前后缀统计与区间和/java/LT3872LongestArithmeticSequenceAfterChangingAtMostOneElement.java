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
 * LeetCode 3872 · 替换最多一个元素后的最长等差子数组 / Longest Arithmetic Sequence After Changing At Most One Element · Medium
 * 配套笔记  ../LT_3872_前后缀与差分_替换最多一个元素后的最长等差子数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[9,7,5,10,1]] → 5
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1757
 * https://leetcode.cn/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
 * 前后缀分解 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3872.Longest%20Arithmetic%20Sequence%20After%20Changing%20At%20Most%20One%20Element/README.md
 */
public class LT3872LongestArithmeticSequenceAfterChangingAtMostOneElement {
    public int longestArithmetic(int[] nums) {
        return new Method1.Solution().longestArithmetic(nums);
    }

    /**
     * 解法 1 · 前后缀分解 + 枚举
     * 至多改一个元素后，求最长连续等差子数组。 $n ≤ 10^5$，枚举修改位置再扩展过慢。 不修改时的最长等差由相邻差相等的游程给出。修改 $i$ 可延长左侧游程、右侧游程，或把两侧接到同一公差。 预处理以 $i$ 结尾、以 $i$ 开头的等差长度 $f,g$，再枚举修改点按三种方式更新。 连接两侧时要求 $nums[i+1]-nums[i-1]$ 为偶数，且公差与左右游程一致才把额外长度加上。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3872.Longest%20Arithmetic%20Sequence%20After%20Changing%20At%20Most%20One%20Element/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int longestArithmetic(int[] nums) {
                int n = nums.length;
                int[] d = new int[n];
                for (int i = 1; i < n; i++) {
                    d[i] = nums[i] - nums[i - 1];
                }

                int[] f = new int[n];
                int[] g = new int[n];
                Arrays.fill(f, 2);
                Arrays.fill(g, 2);
                f[0] = 1;
                g[n - 1] = 1;

                for (int i = 2; i < n; i++) {
                    if (d[i] == d[i - 1]) {
                        f[i] = f[i - 1] + 1;
                    }
                }

                for (int i = n - 3; i >= 0; i--) {
                    if (d[i + 1] == d[i + 2]) {
                        g[i] = g[i + 1] + 1;
                    }
                }

                int ans = 3;
                for (int i = 0; i < n; i++) {
                    // 1. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, Math.max(f[i], g[i]));
                    if (i > 0) {
                        ans = Math.max(ans, f[i - 1] + 1);
                    }
                    if (i + 1 < n) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  3 → 3 → 3 → 4。
                        ans = Math.max(ans, g[i + 1] + 1);
                    }
                    if (i > 0 && i < n - 1) {
                        int diff = nums[i + 1] - nums[i - 1];
                        if (diff % 2 == 0) {
                            diff /= 2;
                            int k = 3;
                            if (i > 1 && diff == d[i - 1]) {
                                k += f[i - 1] - 1;
                            }
                            if (i < n - 2 && diff == d[i + 2]) {
                                k += g[i + 1] - 1;
                            }
                            ans = Math.max(ans, k);
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 前后缀分解
     * 推荐先完成本题的简单版本：3738. 替换至多一个元素后最长非递减子数组。 为方便描述，下文把 $nums$ 简称为 $a$。 假设修改的是 $a[i]$，我们需要知道什么？ - 以 $i-1$ 结尾的最长等差子数组的长度，记作 $pre[i-1]$。 - 以 $i+1$ 开头的最长等差子数组的长度，记作 $suf[i+1]$。 这可以递推算出。以 $pre$ 为例： - $pre[0] = 1$。 - 如果 $i = 1$ 或者 $a[i] - a[i-1] \ne a[i-1] - a[i-2]$，那么 $pre[i]$ 只能是 $2$，也就是把 $a[i-1]$ 和 $a[i]$ 组成长为 $2$ 等差子数组。 - 否则可以把 $a[i]$ 拼接在以 $i-1$ 结尾的最长等差子数组的后面，即 $pre[i] = pre[i-1] + 1$。 然后来计算答案。 枚举修改的元素是 $a[i]$。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/493/c/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int longestArithmetic(int[] nums) {
                int[] pre = calc(nums);
                int ans = 0;
                for (int x : pre) {
                    // 1. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, x);
                }
                ans++;

                int n = nums.length;
                if (ans >= n) { // 整个数组是等差的，或者修改端点元素后是等差的
                    return n;
                }

                reverse(nums);
                int[] suf = calc(nums);
                reverse(suf);
                reverse(nums);
                // 注意 max(pre) == max(suf)，无需重复计算

                for (int i = 1; i < n - 1; i++) {
                    // 把 nums[i] 改成 d2 / 2
                    int d2 = nums[i + 1] - nums[i - 1];
                    if (d2 % 2 != 0) { // d2 / 2 必须是整数
                        continue;
                    }

                    // 2. 样例 1 中，观察本行执行后 okLeft 的变化（节选）  false → true。
                    boolean okLeft = i > 1 && nums[i - 1] - nums[i - 2] == d2 / 2;
                    boolean okRight = i + 2 < n && nums[i + 2] - nums[i + 1] == d2 / 2;

                    if (okLeft && okRight) {
                        ans = Math.max(ans, pre[i - 1] + 1 + suf[i + 1]);
                    } else if (okLeft) {
                        ans = Math.max(ans, pre[i - 1] + 2);
                    } else if (okRight) {
                        ans = Math.max(ans, suf[i + 1] + 2);
                    }
                }

                return ans;
            }

            private int[] calc(int[] nums) {
                int n = nums.length;
                int[] pre = new int[n];
                pre[0] = 1;
                pre[1] = 2;
                for (int i = 2; i < n; i++) {
                    if (nums[i - 2] + nums[i] == nums[i - 1] * 2) { // 三个数等差
                        pre[i] = pre[i - 1] + 1;
                    } else {
                        pre[i] = 2;
                    }
                }
                return pre;
            }

            private void reverse(int[] a) {
                for (int i = 0, j = a.length - 1; i < j; i++, j--) {
                    int tmp = a[i];
                    a[i] = a[j];
                    a[j] = tmp;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3872, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3872,\"name\":\"longestArithmetic\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[9,7,5,10,1]],\"expected\":5},{\"inputs\":[[1,2,6,7]],\"expected\":3}]}";
}
