package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 3211 · 生成不含相邻零的二进制字符串 / Generate Binary Strings Without Adjacent Zeros · Medium
 * 配套笔记  ../LT_3211_回溯_生成不含相邻零的二进制字符串.md
 * 手算样例 1（参数列表 → 参考结果）  [3] → ["010","011","101","110","111"]
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1421
 * https://leetcode.cn/problems/generate-binary-strings-without-adjacent-zeros/
 * DFS、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3211.Generate%20Binary%20Strings%20Without%20Adjacent%20Zeros/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/405/b/README.md
 */
public class LT3211GenerateBinaryStringsWithoutAdjacentZeros {
    public List<String> validStrings(int n) {
        return new Method1.Solution().validStrings(n);
    }

    public List<String> validStringsV2(int n) {
        return new Method2.Solution().validStrings(n);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * $n≤ 18$，长度为 $n$ 的二进制串共 $2^n$ 个，先生成再过滤相邻 $00$ 可以接受，但大量非法前缀不必展开。 按位 DFS：在位置 $i$ 尝试填 $0$ 或 $1$，仅当填 $0$ 时要求 $i=0$ 或前一位为 $1$。走到长度 $n$ 即收入答案。剪枝后搜索树恰好对应全体合法串。
     * 时间复杂度 O(n 2^n)，空间复杂度 O(n)。其中 n 为字符串长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3211.Generate%20Binary%20Strings%20Without%20Adjacent%20Zeros/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<String> ans = new ArrayList<>();
            private StringBuilder t = new StringBuilder();
            private int n;

            public List<String> validStrings(int n) {
                this.n = n;
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (i >= n) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  ["010"] → ["010","011"] → ["010","011","101"] → ["010","011","101","110"]。
                    ans.add(t.toString());
                    return;
                }
                for (int j = 0; j < 2; ++j) {
                    if ((j == 0 && (i == 0 || t.charAt(i - 1) == '1')) || j == 1) {
                        t.append(j);
                        dfs(i + 1);
                        t.deleteCharAt(t.length() - 1);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 时间复杂度：O(2^n)。由方法一可知，生成所有字符串的时间复杂度，比枚举 i 的时间复杂度更低。所以瓶颈在枚举上，时间复杂度为 O(2^n)， 空间复杂度：O(1)。返回值不计入。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/405/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> validStrings(int n) {
                List<String> ans = new ArrayList<>();
                int mask = (1 << n) - 1;
                for (int x = 0; x < (1 << n); x++) {
                    if (((x >> 1) & x) == 0) {
                        int i = x ^ mask;
                        // 一种生成前导零的写法：在 i 前面插入 1<<n，转成字符串后再去掉插入的 1<<n
                        ans.add(Integer.toBinaryString((1 << n) | i).substring(1));
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 哈希集合、递归
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3211.java
     */
    public static class Method3 {
        public static class Solution {
        public List<String> validStrings(int n) {
            List<String> result = new ArrayList<>();
            for (int i = n / 2; i <= n; i++) {
                List<String> combinations = generateCombinations(i, n - i);
                for (String s : combinations) {
                    if (noAdjacentZeroes(s)) {
                        result.add(s);
                    }
                }
            }
            return result;
        }

        private boolean noAdjacentZeroes(String s) {
            for (int i = 0; i < s.length() - 1; i++) {
                if (s.charAt(i) == '0' && s.charAt(i + 1) == '0') {
                    return false;
                }
            }
            return true;
        }

        private List<String> generateCombinations(int ones, int zeroes) {
            int[] nums = new int[ones + zeroes];
            int i = 0;
            while (ones-- > 0) {
                nums[i++] = 1;
            }
            return permuteUnique(nums);
        }

        private List<String> permuteUnique(int[] nums) {
            Set<String> set = new HashSet<>();
            set.add("");
            set = recurse(nums, set, 0);
            List<String> list = new ArrayList<>();
            for (String s : set) {
                list.add(s);
            }
            return list;
        }

        private Set<String> recurse(int[] nums, Set<String> set, int pos) {
            if (pos == nums.length) {
                return set;
            }
            Set<String> newSet = new HashSet<>();
            for (String s : set) {
                for (int i = 0; i <= s.length(); i++) {
                    StringBuilder sb = new StringBuilder(s);
                    sb.insert(i, nums[pos]);
                    // 样例 1 中，观察本行执行后 newSet 的变化（节选）  ["1"] → ["01"] → ["01","10"] → ["001"]。
                    newSet.add(sb.toString());
                }
            }
            return recurse(nums, newSet, pos + 1);
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3211, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3211,\"name\":\"validStrings\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":[\"010\",\"011\",\"101\",\"110\",\"111\"]},{\"inputs\":[1],\"expected\":[\"0\",\"1\"]}]}";
}
