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
 * LeetCode 3723 · 数位平方和的最大值 / Maximize Sum of Squares of Digits · Medium
 * 配套笔记  ../LT_3723_贪心_数位平方和的最大值.md
 * 手算样例 1（参数列表 → 参考结果）  [2,3] → "30"
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1511
 * https://leetcode.cn/problems/maximize-sum-of-squares-of-digits/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3723.Maximize%20Sum%20of%20Squares%20of%20Digits/README.md
 */
public class LT3723MaximizeSumOfSquaresOfDigits {
    public String maxSumOfSquares(int num, int sum) {
        return new Method1.Solution().maxSumOfSquares(num, sum);
    }

    /**
     * 解法 1 · 贪心
     * 直接枚举所有恰好 $num$ 位、数位和为 $sum$ 的整数并比较分数，在 $num$ 达到 $2× 10^5$ 时无法完成。候选规模随位数指数增长，而平方和仍与数字的分布有关，比较本身成为瓶颈。由于平方在非负整数上是凸函数，总和固定时数字越集中平方和越大，最优的数字多重集只能是尽可能多的 $9$ 再加上至多一个余数。我们把这些较大的数字从高位写起：平方和不变，同时在所有同分整数中取到数值最大者，因此答案可以按这一顺序直接拼成字符串。
     * 时间复杂度 O(num)，空间复杂度 O(num)。其中 num 是好整数的位数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3723.Maximize%20Sum%20of%20Squares%20of%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String maxSumOfSquares(int num, int sum) {
                if (num * 9 < sum) {
                    return "";
                }
                int k = sum / 9;
                sum %= 9;
                StringBuilder ans = new StringBuilder("9".repeat(k));
                // 边界自测  令 sum 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (sum > 0) {
                    ans.append(sum);
                }
                ans.append("0".repeat(num - ans.length()));
                return ans.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3723, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3723,\"name\":\"maxSumOfSquares\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,3],\"expected\":\"30\"},{\"inputs\":[2,17],\"expected\":\"98\"},{\"inputs\":[1,10],\"expected\":\"\"}]}";
}
