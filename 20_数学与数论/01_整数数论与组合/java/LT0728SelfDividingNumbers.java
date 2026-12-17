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
 * LeetCode 728 · 自除数 / Self Dividing Numbers · Easy
 * 配套笔记  ../LT_0728_数学与数论_自除数.md
 * 手算样例 1（参数列表 → 参考结果）  [1,22] → [1,2,3,4,5,6,7,8,9,11,12,15,22]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #951
 * https://leetcode.cn/problems/self-dividing-numbers/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0728.Self%20Dividing%20Numbers/README.md
 */
public class LT0728SelfDividingNumbers {
    public List<Integer> selfDividingNumbers(int left, int right) {
        return new Method1.Solution().selfDividingNumbers(left, right);
    }

    /**
     * 解法 1 · 模拟
     * 区间上界为 $10^4$，判断一个数是否能被自己的每一位整除只需拆位。线性枚举区间内每个数完全可行。 含 $0$ 的数无法整除对应位，应直接排除。其余位则检查 $x$ 能否被该位整除。 对每个 $x$ 用 $y$ 逐位取末位，遇 $0$ 或不能整除则否，全部通过则收入答案。
     * 时间复杂度 O(n log_{10} M)。其中 n 是区间 [left, right] 中的元素个数，而 M = right，表示区间中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0728.Self%20Dividing%20Numbers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> selfDividingNumbers(int left, int right) {
                List<Integer> ans = new ArrayList<>();
                for (int x = left; x <= right; ++x) {
                    if (check(x)) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,2] → [1,2,3] → [1,2,3,4]。
                        ans.add(x);
                    }
                }
                return ans;
            }

            private boolean check(int x) {
                for (int y = x; y > 0; y /= 10) {
                    if (y % 10 == 0 || x % (y % 10) != 0) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(728, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":728,\"name\":\"selfDividingNumbers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,22],\"expected\":[1,2,3,4,5,6,7,8,9,11,12,15,22]},{\"inputs\":[47,85],\"expected\":[48,55,66,77]}]}";
}
