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
 * LeetCode 1753 · 移除石子的最大得分 / Maximum Score From Removing Stones · Medium
 * 配套笔记  ../LT_1753_贪心_移除石子的最大得分.md
 * 手算样例 1（参数列表 → 参考结果）  [2,4,6] → 6
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1798
 * https://leetcode.cn/problems/maximum-score-from-removing-stones/
 * 贪心 + 模拟、贪心 + 数学、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1753.Maximum%20Score%20From%20Removing%20Stones/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/227/b/1753.md
 */
public class LT1753MaximumScoreFromRemovingStones {
    public int maximumScore(int a, int b, int c) {
        return new Method1.Solution().maximumScore(a, b, c);
    }

    public int maximumScoreV2(int a, int b, int c) {
        return new Method2.Solution().maximumScore(a, b, c);
    }

    public int maximumScoreV3(int a, int b, int c) {
        return new Method3.Solution().maximumScore(a, b, c);
    }

    /**
     * 解法 1 · 贪心 + 模拟
     * 每次从两堆非空堆各取一石。贪心总是削减当前最大的两堆，直到至少两堆为空。石子总数有限，模拟可行。 将三元组排序后反复减少后两堆并重新排序，计数即得分。
     * 时间复杂度 O(n)。其中 n 为石子总数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1753.Maximum%20Score%20From%20Removing%20Stones/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumScore(int a, int b, int c) {
                int[] s = new int[] {a, b, c};
                // 1. 先确定 s 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(s);
                int ans = 0;
                while (s[1] > 0) {
                    ++ans;
                    // 2. s 以 1 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    s[1]--;
                    s[2]--;
                    Arrays.sort(s);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 贪心 + 数学
     * 方法一按步模拟。设 $a≤ b≤ c$：若 $a+b≤ c$，较小两堆都会先被耗尽，得分为 $a+b$；否则最终得分是 $⌊(a+b+c)/2⌋$。 $O(1)$ 求出。
     * 时间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1753.Maximum%20Score%20From%20Removing%20Stones/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maximumScore(int a, int b, int c) {
                int[] s = new int[] {a, b, c};
                // 先确定 s 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(s);
                if (s[0] + s[1] < s[2]) {
                    return s[0] + s[1];
                }
                return (a + b + c) >> 1;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 设 $s = a+b+c$，$m = max(a,b,c)$。 定理：最大分数为 $min≤ft(≤ft⌊\dfrac{s}{2}\right⌋,s-m\right)$。 证明+具体操作方案
     * 时间复杂度：O(1)。 空间复杂度：O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/227/b/1753.md
     */
    public static class Method3 {
        public static class Solution {
            public int maximumScore(int a, int b, int c) {
                int s = a + b + c;
                int m = Math.max(Math.max(a, b), c);
                return Math.min(s / 2, s - m);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1753, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1753,\"name\":\"maximumScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,4,6],\"expected\":6},{\"inputs\":[4,4,6],\"expected\":7},{\"inputs\":[1,8,8],\"expected\":8}]}";
}
