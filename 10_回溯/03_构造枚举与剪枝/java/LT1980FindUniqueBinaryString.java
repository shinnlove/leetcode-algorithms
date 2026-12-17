package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 1980 · 找出不同的二进制字符串 / Find Unique Binary String · Medium
 * 配套笔记  ../LT_1980_回溯_找出不同的二进制字符串.md
 * 手算样例 1（参数列表 → 参考结果）  [["01","10"]] → "11"
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1203
 * https://leetcode.cn/problems/find-unique-binary-string/
 * 计数 + 枚举、构造、回溯 (递归)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1980.Find%20Unique%20Binary%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-unique-binary-string.md
 */
public class LT1980FindUniqueBinaryString {
    public String findDifferentBinaryString(String[] nums) {
        return new Method1.Solution().findDifferentBinaryString(nums);
    }

    public String findDifferentBinaryStringV2(String[] nums) {
        return new Method2.Solution().findDifferentBinaryString(nums);
    }

    public String findDifferentBinaryStringV3(String[] nums) {
        return new Method3.Solution().findDifferentBinaryString(nums);
    }

    /**
     * 解法 1 · 计数 + 枚举
     * $n$ 个长为 $n$ 的串，全集有 $2^n$ 个，必存在未出现者。按 Hamming 重量分类： $0$ 到 $n$ 共 $n+1$ 种重量，而串只有 $n$ 个，必缺一种重量。 用掩码记下已出现的 $1$ 的个数，再构造该个数个 $1$ 后补 $0$。
     * 时间复杂度 O(L)，空间复杂度 O(1)。其中 L 为 nums 中字符串的总长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1980.Find%20Unique%20Binary%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String findDifferentBinaryString(String[] nums) {
                int mask = 0;
                for (var x : nums) {
                    int cnt = 0;
                    for (int i = 0; i < x.length(); ++i) {
                        if (x.charAt(i) == '1') {
                            ++cnt;
                        }
                    }
                    mask |= 1 << cnt;
                }
                for (int i = 0;; ++i) {
                    if ((mask >> i & 1) == 0) {
                        return "1".repeat(i) + "0".repeat(nums.length - i);
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 构造
     * 计数法需扫描全部比特。康托对角线更短：第 $i$ 位取与 $nums[i][i]$ 相反的值，所得串与每一个输入至少差一位。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是 nums 中字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1980.Find%20Unique%20Binary%20String/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String findDifferentBinaryString(String[] nums) {
                int n = nums.length;
                char[] ans = new char[n];
                for (int i = 0; i < n; i++) {
                    ans[i] = nums[i].charAt(i) == '0' ? '1' : '0';
                }
                return new String(ans);
            }
        }
    }

    /**
     * 解法 3 · 回溯 (递归)
     * We need to find any binary string of length `n` that is not in the given array. Since there are `2^n` possible strings but only `n` strings in the input, at least one must be missing. We can systematically try building strings character by character, checking at each complete string whether it exists in the set.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-unique-binary-string.md
     */
    public static class Method3 {
        public static class Solution {
            public String findDifferentBinaryString(String[] nums) {
                Set<String> strSet = new HashSet<>();
                for (String s : nums) {
                    // 样例 1 中，观察本行执行后 strSet 的变化（节选）  ["01"] → ["01","10"]。
                    strSet.add(s);
                }
                return backtrack(0, new char[nums.length], strSet, nums.length);
            }

            private String backtrack(int i, char[] cur, Set<String> strSet, int n) {
                if (i == n) {
                    String res = new String(cur);
                    return strSet.contains(res) ? null : res;
                }

                cur[i] = '0';
                String res = backtrack(i + 1, cur, strSet, n);
                if (res != null) return res;

                cur[i] = '1';
                return backtrack(i + 1, cur, strSet, n);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1980, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1980,\"name\":\"findDifferentBinaryString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"01\",\"10\"]],\"expected\":\"11\"},{\"inputs\":[[\"00\",\"01\"]],\"expected\":\"11\"},{\"inputs\":[[\"111\",\"011\",\"001\"]],\"expected\":\"101\"}]}";
}
