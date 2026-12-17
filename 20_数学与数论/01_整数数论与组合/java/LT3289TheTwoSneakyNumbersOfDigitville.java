package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 3289 · 数字小镇中的捣蛋鬼 / The Two Sneaky Numbers of Digitville · Easy
 * 配套笔记  ../LT_3289_数学与数论_数字小镇中的捣蛋鬼.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,1,0]] → [0,1]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1070
 * https://leetcode.cn/problems/the-two-sneaky-numbers-of-digitville/
 * 计数、位运算、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3289.The%20Two%20Sneaky%20Numbers%20of%20Digitville/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/415/a/README.md
 */
public class LT3289TheTwoSneakyNumbersOfDigitville {
    public int[] getSneakyNumbers(int[] nums) {
        return new Method1.Solution().getSneakyNumbers(nums);
    }

    public int[] getSneakyNumbersV2(int[] nums) {
        return new Method2.Solution().getSneakyNumbers(nums);
    }

    public int[] getSneakyNumbersV3(int[] nums) {
        return new Method3.Solution().getSneakyNumbers(nums);
    }

    /**
     * 解法 1 · 计数
     * 数组含 $0\ldots n-1$ 各一次，另有两个数各多一次。 $n≤ 100$，计数后收集频数为 $2$ 的值即可。 哈希或长为 $n$ 的数组统计出现次数，等于 $2$ 的两个数就是答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3289.The%20Two%20Sneaky%20Numbers%20of%20Digitville/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] getSneakyNumbers(int[] nums) {
                int[] ans = new int[2];
                int[] cnt = new int[100];
                int k = 0;
                for (int x : nums) {
                    if (++cnt[x] == 2) {
                        ans[k++] = x;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 方法一用了线性额外空间。两个重复数的异或等于「数组全部异或再异或 $0\ldots n-1$」。取该异或值的最高不同位，按这一位把数分成两组分别异或，即可在 $O(1)$ 额外空间分离两个答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3289.The%20Two%20Sneaky%20Numbers%20of%20Digitville/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] getSneakyNumbers(int[] nums) {
                int n = nums.length - 2;
                int xx = nums[n] ^ nums[n + 1];
                for (int i = 0; i < n; ++i) {
                    xx ^= i ^ nums[i];
                }
                int k = Integer.numberOfTrailingZeros(xx);
                int[] ans = new int[2];
                for (int x : nums) {
                    ans[x >> k & 1] ^= x;
                }
                for (int i = 0; i < n; ++i) {
                    ans[i >> k & 1] ^= i;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * - 时间复杂度：$O(n)$，其中 $n$ 是 $nums$ 的长度。 - 空间复杂度：$O(1)$。 设多出的两个数分别为 $x$ 和 $y$。 也就是说，$nums = [0,1,2,…,n-1,x,y]$。 设 $nums$ 的元素和为 $s$，$nums$ 的元素平方之和为 $s_2$，那么有 $$ \begin{aligned} &x+y = s - (0 + 1 + 2 + … + n-1) = a \\ &x^2+y^2 = s_2 - (0^2 + 1^2 + 2^2 + … + (n-1)^2) = b \\ \end{aligned} $$ 解得 $$ \begin{cases} x = \dfrac{a-\sqrt{2b-a^2}}{2} \\ y = \dfrac{a+\sqrt{2b-a^2}}{2} \\ \end{cases} $$ 也可以先算出 $x$，然后算出 $y=a-x$。
     * 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/415/a/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] getSneakyNumbers(int[] nums) {
                int n = nums.length - 2;
                int a = -n * (n - 1) / 2;
                int b = -n * (n - 1) * (n * 2 - 1) / 6;
                for (int x : nums) {
                    a += x;
                    b += x * x;
                }
                int x = (a - (int) Math.sqrt(b * 2 - a * a)) / 2;
                return new int[]{x, a - x};
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3289, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3289,\"name\":\"getSneakyNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,1,0]],\"expected\":[0,1]},{\"inputs\":[[0,3,2,1,3,2]],\"expected\":[2,3]},{\"inputs\":[[7,1,5,4,3,4,6,0,9,5,8,2]],\"expected\":[4,5]}]}";
}
