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
 * LeetCode 484 · 寻找排列 / Find Permutation · Medium
 * 配套笔记  ../LT_0484_贪心_寻找排列.md
 * 手算样例 1（参数列表 → 参考结果）  ["I"] → [1,2]
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1782
 * https://leetcode.cn/problems/find-permutation/
 * 贪心、Using 栈、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0484.Find%20Permutation/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-permutation.md
 */
public class LT0484FindPermutation {
    public int[] findPermutation(String s) {
        return new Method1.Solution().findPermutation(s);
    }

    public int[] findPermutationV2(String s) {
        return new Method2.Solution().findPermutation(s);
    }

    public int[] findPermutationV3(String s) {
        return new Method3.Solution().findPermutation(s);
    }

    /**
     * 解法 1 · 贪心
     * 由 $I/D$ 串构造最小的 $1..n+1$ 排列。字典序最小应尽量保持升序，只在必须下降的地方调整。 先写成 $1,2,\ldots,n+1$，再把每一段连续 $D$ 对应的区间翻转。 $I$ 处保持原相对顺序。 翻转一段 $D$ 恰好把该区间变成递减，且不增大未涉及的前缀，因此得到最小排列。
     * 时间复杂度 O(n)。其中 n 表示字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0484.Find%20Permutation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] findPermutation(String s) {
                int n = s.length();
                int[] ans = new int[n + 1];
                for (int i = 0; i < n + 1; ++i) {
                    ans[i] = i + 1;
                }
                int i = 0;
                // 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (i < n) {
                    int j = i;
                    while (j < n && s.charAt(j) == 'D') {
                        ++j;
                    }
                    reverse(ans, i, j);
                    i = Math.max(i + 1, j);
                }
                return ans;
            }

            private void reverse(int[] arr, int i, int j) {
                for (; i < j; ++i, --j) {
                    int t = arr[i];
                    arr[i] = arr[j];
                    arr[j] = t;
                }
            }
        }
    }

    /**
     * 解法 2 · Using 栈
     * To produce the lexicographically smallest permutation, we want to place smaller numbers as early as possible. The string tells us the relationship between consecutive elements: 'I' means increasing, 'D' means decreasing. When we encounter a sequence of 'D's, we need to reverse the order of those numbers. A stack naturally handles this: push numbers onto the stack during 'D' sequences, then pop them all when we hit an 'I' (o…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-permutation.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] findPermutation(String s) {
                int[] res = new int[s.length() + 1];
                Stack<Integer> stack = new Stack<>();
                int j = 0;

                for (int i = 1; i <= s.length(); i++) {
                    if (s.charAt(i - 1) == 'I') {
                        stack.push(i);
                        while (!stack.isEmpty()) {
                            res[j++] = stack.pop();
                        }
                    } else {
                        stack.push(i);
                    }
                }

                stack.push(s.length() + 1);
                while (!stack.isEmpty()) {
                    res[j++] = stack.pop();
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 双指针
     * We can build the result directly without explicitly reversing subarrays. For 'I' characters, we simply place the next available number. For 'D' sequences, we need to place a decreasing run of numbers. When we find a sequence of `k` consecutive 'D's, we fill those `k+1` positions with decreasing values starting from the highest value in that range. This is done by identifying the 'D' segment boundaries and filling values in …
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-permutation.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] findPermutation(String s) {
                int[] res = new int[s.length() + 1];
                res[0] = 1;
                int i = 1;

                // 边界自测  令 i 恰好等于 s.length()，仍会进入循环体。若改变比较符号，最小反例是什么？
                while (i <= s.length()) {
                    res[i] = i + 1;
                    int j = i;

                    if (s.charAt(i - 1) == 'D') {
                        while (i <= s.length() && s.charAt(i - 1) == 'D') {
                            i++;
                        }

                        for (int k = j - 1, c = i; k <= i - 1; k++, c--) {
                            res[k] = c;
                        }
                    } else {
                        i++;
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(484, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":484,\"name\":\"findPermutation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"I\"],\"expected\":[1,2]},{\"inputs\":[\"DI\"],\"expected\":[2,1,3]}]}";
}
