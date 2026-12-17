package com.shinnlove.springall.algorithm.leetcode.backtracking_10.constraints;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 1593 · 拆分字符串使唯一子字符串的数目最大 / Split a String Into the Max Number of Unique Substrings · Medium
 * 配套笔记  ../LT_1593_回溯_拆分字符串使唯一子字符串的数目最大.md
 * 手算样例 1（参数列表 → 参考结果）  ["ababccc"] → 5
 * 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
 * 10_回溯 / 02_约束搜索与剪枝 · 全局 #1214
 * https://leetcode.cn/problems/split-a-string-into-the-max-number-of-unique-substrings/
 * 回溯 + 剪枝
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1593.Split%20a%20String%20Into%20the%20Max%20Number%20of%20Unique%20Substrings/README.md
 */
public class LT1593SplitAStringIntoTheMaxNumberOfUniqueSubstrings {
    public int maxUniqueSplit(String s) {
        return new Method1.Solution().maxUniqueSplit(s);
    }

    /**
     * 解法 1 · 回溯 + 剪枝
     * 把字符串拆成尽量多段互不相同的子串。 $n≤ 16$，回溯全部拆法可行，但若当前段数加上剩余字符数已不超过已知答案，继续搜也不会更优。 从下标 $i$ 枚举下一段结束位置 $j$，仅当 $s[i:j]$ 尚未用过时纳入集合并递归。用集合判重，并用 $len(st)+n-i≤ ans$ 剪枝。
     * 时间复杂度 O(n^2 2^n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1593.Split%20a%20String%20Into%20the%20Max%20Number%20of%20Unique%20Substrings/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Set<String> st = new HashSet<>();
            private int ans;
            private String s;

            public int maxUniqueSplit(String s) {
                this.s = s;
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (st.size() + s.length() - i <= ans) {
                    return;
                }
                if (i >= s.length()) {
                    // 1. ans 是滚动维护的历史最大值。新候选 st.size() 不能改进时保留原值。
                    ans = Math.max(ans, st.size());
                    return;
                }
                // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j <= s.length(); ++j) {
                    String t = s.substring(i, j);
                    if (st.add(t)) {
                        dfs(j);
                        // 3. 样例 1 中，观察本行执行后 st 的变化（节选）  ["a","ab","b","c"] → ["a","ab","b"] → ["a","ab","b"] → ["a","ab","b"]。
                        st.remove(t);
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 二分查找、双指针、哈希集合
     * 按操作计，时间 O(L+B log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1501_1600/s1593_split_a_string_into_the_max_number_of_unique_substrings/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maxUniqueSplit(String s) {
                int lo = 1;
                int hi = s.length();
                // binary search
                // 1. 当 lo 和 hi 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while (lo < hi) {
                    int mid = (lo + hi + 1) >> 1;
                    if (ok(0, mid, 0, s, new HashSet<>())) {
                        lo = mid;
                    } else {
                        hi = mid - 1;
                    }
                }
                return lo;
            }

            private boolean ok(int depth, int end, int curLen, String s, Set<String> seen) {
                if (depth == end) {
                    return true;
                }
                for (int j = curLen; j < s.length(); j++) {
                    // not enough length remains to reach the end.
                    if (s.length() - j < end - depth) {
                        break;
                    }
                    // 2. 样例 1 中，观察本行执行后 cur 的变化（节选）  "a" → "b" → "a" → "ab"。
                    String cur = s.substring(curLen, j + 1);
                    if (seen.add(cur)) {
                        if (ok(depth + 1, end, j + 1, s, seen)) {
                            return true;
                        }
                        seen.remove(cur);
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1593, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1593,\"name\":\"maxUniqueSplit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"ababccc\"],\"expected\":5},{\"inputs\":[\"aba\"],\"expected\":2},{\"inputs\":[\"aa\"],\"expected\":1}]}";
}
