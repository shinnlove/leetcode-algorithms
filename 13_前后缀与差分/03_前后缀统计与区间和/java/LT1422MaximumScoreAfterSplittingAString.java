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
 * LeetCode 1422 · 分割字符串的最大得分 / Maximum Score After Splitting a String · Easy
 * 配套笔记  ../LT_1422_前后缀与差分_分割字符串的最大得分.md
 * 手算样例 1（参数列表 → 参考结果）  ["011101"] → 5
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #673
 * https://leetcode.cn/problems/maximum-score-after-splitting-a-string/
 * 计数、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1422.Maximum%20Score%20After%20Splitting%20a%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-after-splitting-a-string.md
 */
public class LT1422MaximumScoreAfterSplittingAString {
    public int maxScore(String s) {
        return new Method1.Solution().maxScore(s);
    }

    public int maxScoreV2(String s) {
        return new Method2.Solution().maxScore(s);
    }

    /**
     * 解法 1 · 计数
     * $n≤ 500$，对每个切点分别数左右 $0$、 $1$ 可行，但会重复扫描。分数是左段 $0$ 的个数加右段 $1$ 的个数。 先统计全串的 $1$ 作为右段初值，再从左到右移动切点：遇 $0$ 则左计数加一，遇 $1$ 则右计数减一，维护 $l+r$ 的最大值。最后一位不能切开。 我们用两个变量 $l$ 和 $r$ 分别记录左子字符串中 $0$ 的数量和右子字符串中 $1$ 的数量。初始时 $l = 0$，而 $r$ 则等于字符串 $s$ 中 $1$ 的数量。 遍历字符串 $s$ 的前 $n - 1$ 个字符，对于每一个位置 $i$，如果 $s[i] = 0$，则 $l$ 自增 $1$，否则 $r$ 自减 $1$。然后我们更新答案为 $l + r$ 的最大值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1422.Maximum%20Score%20After%20Splitting%20a%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxScore(String s) {
                int l = 0, r = 0;
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) == '1') {
                        ++r;
                    }
                }
                int ans = 0;
                for (int i = 0; i < n - 1; ++i) {
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 1 → 1 → 1。
                    l += (s.charAt(i) - '0') ^ 1;
                    r -= s.charAt(i) - '0';
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, l + r);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * The score at any split point is the sum of zeros in the left substring plus the sum of ones in the right substring. The simplest approach is to try every valid split position and count directly. For each split, we scan the left portion to count zeros and the right portion to count ones, then track the maximum score found.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-after-splitting-a-string.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxScore(String s) {
                int n = s.length(), res = 0;
                for (int i = 1; i < n; i++) {
                    int leftZero = 0, rightOne = 0;
                    for (int j = 0; j < i; j++) {
                        if (s.charAt(j) == '0') {
                            // 1. 样例 1 中，观察本行执行后 leftZero 的变化（节选）  1 → 1 → 1 → 1。
                            leftZero++;
                        }
                    }
                    for (int j = i; j < n; j++) {
                        if (s.charAt(j) == '1') {
                            rightOne++;
                        }
                    }
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, leftZero + rightOne);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1422, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1422,\"name\":\"maxScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"011101\"],\"expected\":5},{\"inputs\":[\"00111\"],\"expected\":5},{\"inputs\":[\"1111\"],\"expected\":3}]}";
}
