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
 * LeetCode 319 · 灯泡开关 / Bulb Switcher · Medium
 * 配套笔记  ../LT_0319_数学与数论_灯泡开关.md
 * 只有完全平方数有奇数个因子。
 * 手算样例 1（参数列表 → 参考结果）  [3] → 1
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #433
 * https://leetcode.cn/problems/bulb-switcher/
 * 数学
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0319.Bulb%20Switcher/README.md
 */
public class LT0319BulbSwitcher {
    public int bulbSwitch(int n) {
        return new Method1.Solution().bulbSwitch(n);
    }

    /**
     * 解法 1 · 数学
     * 第 $i$ 盏灯被操作的次数等于 $i$ 的因子个数；奇数次则最终亮着。模拟 $n$ 轮开关为 $O(n log n)$，而 $n$ 可达 $10^9$。 因子成对出现，仅完全平方数有奇数个因子。 $1\ldots n$ 中平方数的个数为 $⌊\sqrt{n}⌋$，直接返回该值。 我们不妨将 $n$ 个灯泡编号为 $1, 2, 3, …, n$，那么对于第 $i$ 个灯泡，它会在第 $d$ 轮被操作，当且仅当 $d$ 是 $i$ 的因子。 对于一个数 $i$，它的因子个数是有限的，且因子个数为奇数时，最后的状态是开启的，否则是关闭的。 因此，我们只需要找到 $1$ 到 $n$ 中因子个数为奇数的数的个数即可。 对于一个数 $i$，如果它有因子 $d$，那么它一定有因子 $i/d$，因此因子个数为奇数的数一定是平方数。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0319.Bulb%20Switcher/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int bulbSwitch(int n) {
                // 第 i 盏灯被操作的次数等于 i 的因子个数；奇数次则最终亮着。模拟 n 轮开关为 O(n \log n)，而 n 可达 10^9。 因子成对出现，仅完全平方数有奇数个因子。 1\ldots n 中平方数的个数为 \lfloor\sqrt{n}\rfloor，直接返回该值。
                return (int) Math.sqrt(n);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(319, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":319,\"name\":\"bulbSwitch\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":1},{\"inputs\":[0],\"expected\":0},{\"inputs\":[1],\"expected\":1}]}";
}
