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
 * LeetCode 507 · 完美数 / Perfect Number · Easy
 * 配套笔记  ../LT_0507_数学与数论_完美数.md
 * 手算样例 1（参数列表 → 参考结果）  [28] → true
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #630
 * https://leetcode.cn/problems/perfect-number/
 * 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0507.Perfect%20Number/README.md
 */
public class LT0507PerfectNumber {
    public boolean checkPerfectNumber(int num) {
        return new Method1.Solution().checkPerfectNumber(num);
    }

    /**
     * 解法 1 · 枚举
     * 完美数要求真因子之和等于自身。枚举 $1$ 到 $num-1$ 的因子在 $num ≤ 10^8$ 时过慢。 因子成对出现：若 $i$ 整除 $num$，则 $num/i$ 也是因子，枚举上界可收到 $\sqrt{num}$。 $1$ 的真因子之和为 $0$，需单独排除。累加全部真因子后与 $num$ 比较即可。
     * 时间复杂度 O(√{n})，空间复杂度 O(1)。其中 n 为 num 的大小。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0507.Perfect%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkPerfectNumber(int num) {
                if (num == 1) {
                    return false;
                }
                int s = 1;
                for (int i = 2; i <= num / i; ++i) {
                    if (num % i == 0) {
                        // 1. 本轮对 s 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += i;
                        if (i != num / i) {
                            // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  17 → 28。
                            s += num / i;
                        }
                    }
                }
                return s == num;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(507, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":507,\"name\":\"checkPerfectNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[28],\"expected\":true},{\"inputs\":[7],\"expected\":false}]}";
}
