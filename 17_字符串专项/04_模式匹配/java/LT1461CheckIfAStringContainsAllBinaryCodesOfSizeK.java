package com.shinnlove.springall.algorithm.leetcode.string_17.matching;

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
 * LeetCode 1461 · 检查一个字符串是否包含所有长度为 K 的二进制子串 / Check If a String Contains All Binary Codes of Size K · Medium
 * 配套笔记  ../LT_1461_字符串专项_检查一个字符串是否包含所有长度为_K_的二进制子串.md
 * 手算样例 1（参数列表 → 参考结果）  ["00110110",2] → true
 * 自测  试一组前后缀重合的模式。匹配失败时，有哪些已匹配的字符仍可复用？
 * 17_字符串专项 / 04_模式匹配 · 全局 #779
 * https://leetcode.cn/problems/check-if-a-string-contains-all-binary-codes-of-size-k/
 * 哈希表、滑动窗口、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1461.Check%20If%20a%20String%20Contains%20All%20Binary%20Codes%20of%20Size%20K/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-if-a-string-contains-all-binary-codes-of-size-k.md
 */
public class LT1461CheckIfAStringContainsAllBinaryCodesOfSizeK {
    public boolean hasAllCodes(String s, int k) {
        return new Method1.Solution().hasAllCodes(s, k);
    }

    public boolean hasAllCodesV2(String s, int k) {
        return new Method2.Solution().hasAllCodes(s, k);
    }

    public boolean hasAllCodesV3(String s, int k) {
        return new Method3.Solution().hasAllCodes(s, k);
    }

    /**
     * 解法 1 · 哈希表
     * 长度为 $k$ 的二进制串共 $2^k$ 种， $k≤ 20$。若 $s$ 的 $k$ 子串个数不足 $2^k$，直接失败；否则把所有子串放入集合，看是否凑满。 首先，对于一个长度为 $n$ 的字符串 $s$，长度为 $k$ 的子串的个数为 $n - k + 1$，如果 $n - k + 1 < 2^k$，则一定存在长度为 $k$ 的二进制串不是 $s$ 的子串，返回 `false`。 接下来，我们遍历字符串 $s$，将所有长度为 $k$ 的子串存入集合 $ss$，最后判断集合 $ss$ 的大小是否等于 $2^k$。
     * 时间复杂度 O(nk)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1461.Check%20If%20a%20String%20Contains%20All%20Binary%20Codes%20of%20Size%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean hasAllCodes(String s, int k) {
                // 长度为 k 的二进制串共 2^k 种， k\le 20。若 s 的 k 子串个数不足 2^k，直接失败；否则把所有子串放入集合，看是否凑满。
                int n = s.length();
                int m = 1 << k;
                if (n - k + 1 < m) {
                    return false;
                }
                Set<String> ss = new HashSet<>();
                for (int i = 0; i < n - k + 1; ++i) {
                    // 样例 1 中，观察本行执行后 ss 的变化（节选）  ["00"] → ["00","01"] → ["00","11","01"] → ["00","11","01","10"]。
                    ss.add(s.substring(i, i + k));
                }
                return ss.size() == m;
            }
        }
    }

    /**
     * 解法 2 · 滑动窗口
     * 方法一每个窗口复制 $k$ 个字符。把窗口看成整数，滑入新位、滑出最高位，插入集合的代价降为 $O(1)$。 方法一中，我们存储了所有长度为 $k$ 的不同子串，子串的处理需要 $O(k)$ 的时间，我们可以改用滑动窗口，每次添加最新字符时，删除窗口最左边的字符。此过程中用一个整型数字 $x$ 来存放子串。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1461.Check%20If%20a%20String%20Contains%20All%20Binary%20Codes%20of%20Size%20K/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean hasAllCodes(String s, int k) {
                // 方法一每个窗口复制 k 个字符。把窗口看成整数，滑入新位、滑出最高位，插入集合的代价降为 O(1)。
                int n = s.length();
                int m = 1 << k;
                if (n - k + 1 < m) {
                    return false;
                }
                boolean[] ss = new boolean[m];
                int x = Integer.parseInt(s.substring(0, k), 2);
                ss[x] = true;
                for (int i = k; i < n; ++i) {
                    int a = (s.charAt(i - k) - '0') << (k - 1);
                    int b = s.charAt(i) - '0';
                    x = (x - a) << 1 | b;
                    ss[x] = true;
                }
                for (boolean v : ss) {
                    if (!v) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 3 · 哈希集合
     * Instead of checking each possible binary code one by one, we can flip the approach: extract all substrings of length `k` from `s` and store them in a set. If the set contains exactly $2^k$ unique substrings, then all binary codes are present. This is more efficient because we process each substring only once.
     * 时间: O(n * k) 空间: O(2 ^ k)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/check-if-a-string-contains-all-binary-codes-of-size-k.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean hasAllCodes(String s, int k) {
                if (s.length() < (1 << k)) {
                    return false;
                }

                HashSet<String> codeSet = new HashSet<>();
                for (int i = 0; i <= s.length() - k; i++) {
                    // 样例 1 中，观察本行执行后 codeSet 的变化（节选）  ["00"] → ["00","01"] → ["00","11","01"] → ["00","11","01","10"]。
                    codeSet.add(s.substring(i, i + k));
                }

                return codeSet.size() == (1 << k);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1461, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1461,\"name\":\"hasAllCodes\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"00110110\",2],\"expected\":true},{\"inputs\":[\"0110\",1],\"expected\":true},{\"inputs\":[\"0110\",2],\"expected\":false}]}";
}
