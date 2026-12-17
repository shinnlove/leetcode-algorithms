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
 * LeetCode 455 · 分发饼干 / Assign Cookies · Easy
 * 配套笔记  ../LT_0455_贪心_分发饼干.md
 * 排序后用最小满足胃口的饼干。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[1,1]] → 1
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #349
 * https://leetcode.cn/problems/assign-cookies/
 * 排序 + 双指针、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0455.Assign%20Cookies/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/assign-cookies.md
 */
public class LT0455AssignCookies {
    public int findContentChildren(int[] g, int[] s) {
        return new Method1.Solution().findContentChildren(g, s);
    }

    public int findContentChildrenV2(int[] g, int[] s) {
        return new Method2.Solution().findContentChildren(g, s);
    }

    /**
     * 解法 1 · 排序 + 双指针
     * 一块饼干最多满足一个孩子，希望满足人数最多。应把小饼干留给胃口小的孩子，否则大饼干被小胃口浪费。 两数组排序后，指针扫饼干：太小就换下一块，够大则同时前进。饼干用尽则返回已满足人数。 排序后双指针保证每块饼干都尽量分给当前最容易满足的孩子。 根据题目描述，我们应该优先将饼干分配给胃口值小的孩子，这样可以尽可能满足更多的孩子。
     * 时间复杂度 O(m log m + n log n)，空间复杂度 O(log m + log n)。其中 m 和 n 分别为数组 g 和 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0455.Assign%20Cookies/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findContentChildren(int[] g, int[] s) {
                // 先把 g 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(g);
                Arrays.sort(s);
                int m = g.length;
                int n = s.length;
                for (int i = 0, j = 0; i < m; ++i) {
                    while (j < n && s[j] < g[i]) {
                        ++j;
                    }
                    if (j++ >= n) {
                        return i;
                    }
                }
                return m;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * For each child, we want to find the smallest cookie that can satisfy them. Using the smallest sufficient cookie for each child leaves larger cookies available for greedier children. We iterate through children, and for each one, scan all cookies to find the smallest one that works. Once a cookie is used, we mark it as unavailable.
     * 时间: O(n * m + m log m) 空间: O(1) or O(m) depending on the sorting algorithm.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/assign-cookies.md
     */
    public static class Method2 {
        public static class Solution {
            public int findContentChildren(int[] g, int[] s) {
                // 直接重排 s 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(s);
                int res = 0;

                for (int i : g) {
                    int minIdx = -1;
                    for (int j = 0; j < s.length; j++) {
                        if (s[j] < i) continue;

                        if (minIdx == -1 || s[minIdx] > s[j]) {
                            minIdx = j;
                        }
                    }

                    if (minIdx != -1) {
                        s[minIdx] = -1;
                        res++;
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(455, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":455,\"name\":\"findContentChildren\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],[1,1]],\"expected\":1},{\"inputs\":[[1,2],[1,2,3]],\"expected\":2}]}";
}
