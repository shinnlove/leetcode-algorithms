package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 1528 · 重新排列字符串 / Shuffle String · Easy
 * 配套笔记  ../LT_1528_字符串专项_重新排列字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["codeleet",[4,5,6,7,0,2,1,3]] → "leetcode"
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1917
 * https://leetcode.cn/problems/shuffle-string/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1528.Shuffle%20String/README.md
 */
public class LT1528ShuffleString {
    public String restoreString(String s, int[] indices) {
        return new Method1.Solution().restoreString(s, indices);
    }

    /**
     * 解法 1 · 模拟
     * 字符 $s[i]$ 应放到下标 $indices[i]$。就地交换需要处理置换环，实现更绕，而 $n$ 不大，允许另开数组。 预分配与 $s$ 等长的结果数组，按 $indices$ 一次写入每个字符，再拼接。每个位置恰被赋值一次，顺序无关。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1528.Shuffle%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String restoreString(String s, int[] indices) {
                int n = s.length();
                char[] ans = new char[n];
                for (int i = 0; i < n; ++i) {
                    ans[indices[i]] = s.charAt(i);
                }
                return new String(ans);
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1501_1600/s1528_shuffle_string/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public String restoreString(String s, int[] indices) {
                char[] c = new char[s.length()];
                for (int i = 0; i < s.length(); i++) {
                    // 样例 1 中，观察本行执行后 index 的变化（节选）  4 → 6 → 5 → 7。
                    int index = findIndex(indices, i);
                    c[i] = s.charAt(index);
                }
                return new String(c);
            }

            private static int findIndex(int[] indices, int i) {
                for (int j = 0; j < indices.length; j++) {
                    if (indices[j] == i) {
                        return j;
                    }
                }
                return 0;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1528, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1528,\"name\":\"restoreString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"codeleet\",[4,5,6,7,0,2,1,3]],\"expected\":\"leetcode\"},{\"inputs\":[\"abc\",[0,1,2]],\"expected\":\"abc\"}]}";
}
