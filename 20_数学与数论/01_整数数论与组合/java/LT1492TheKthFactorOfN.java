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
 * LeetCode 1492 · n 的第 k 个因子 / The kth Factor of n · Medium
 * 配套笔记  ../LT_1492_数学与数论_n_的第_k_个因子.md
 * 暴力枚举：n\le 1000，从 1 扫到 n，每遇到因子把 k 减一，减到 0 即第 k 小因子；扫完则不存在。
 * 手算样例 1（参数列表 → 参考结果）  [12,3] → 3
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #527
 * https://leetcode.cn/problems/the-kth-factor-of-n/
 * 暴力枚举、枚举优化
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1492.The%20kth%20Factor%20of%20n/README.md
 */
public class LT1492TheKthFactorOfN {
    public int kthFactor(int n, int k) {
        return new Method1.Solution().kthFactor(n, k);
    }

    public int kthFactorV2(int n, int k) {
        return new Method2.Solution().kthFactor(n, k);
    }

    /**
     * 解法 1 · 暴力枚举
     * $n≤ 1000$，从 $1$ 扫到 $n$，每遇到因子把 $k$ 减一，减到 $0$ 即第 $k$ 小因子；扫完则不存在。 “因子”是指能整除某个数的数。因此，我们只需要从小到大枚举 $[1,2,..n]$，找到所有能整除 $n$ 的数，然后返回第 $k$ 个即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1492.The%20kth%20Factor%20of%20n/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int kthFactor(int n, int k) {
                // n\le 1000，从 1 扫到 n，每遇到因子把 k 减一，减到 0 即第 k 小因子；扫完则不存在。
                for (int i = 1; i <= n; ++i) {
                    if (n % i == 0 && (--k == 0)) {
                        return i;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 枚举优化
     * 方法一是 $O(n)$。因子成对出现，先枚举到 $⌊\sqrt{n}⌋$ 收集较小因子；若还不够，再倒序用 $n/i$ 取较大因子，降为 $O(\sqrt{n})$。 我们可以发现，如果 $n$ 有一个因子 $x$，那么 $n$ 一定也有一个因子 $n/x$。 因此，我们先需要枚举 $[1,2,...≤ft ⌊ \sqrt{n} \right ⌋]$，找到所有能整除 $n$ 的数，如果找到第 $k$ 个因子，那么直接返回即可。如果没有找到第 $k$ 个因子，那么我们再倒序枚举 $[≤ft ⌊ \sqrt{n} \right ⌋ ,..1]$，找到第 $k$ 个因子即可。
     * 时间复杂度 O(√{n})，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1492.The%20kth%20Factor%20of%20n/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int kthFactor(int n, int k) {
                // 方法一是 O(n)。因子成对出现，先枚举到 \lfloor\sqrt{n}\rfloor 收集较小因子；若还不够，再倒序用 n/i 取较大因子，降为 O(\sqrt{n})。
                int i = 1;
                for (; i < n / i; ++i) {
                    if (n % i == 0 && (--k == 0)) {
                        return i;
                    }
                }
                if (i * i != n) {
                    --i;
                }
                for (; i > 0; --i) {
                    if (n % (n / i) == 0 && (--k == 0)) {
                        return n / i;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1492, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1492,\"name\":\"kthFactor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[12,3],\"expected\":3},{\"inputs\":[7,2],\"expected\":7},{\"inputs\":[4,4],\"expected\":-1}]}";
}
