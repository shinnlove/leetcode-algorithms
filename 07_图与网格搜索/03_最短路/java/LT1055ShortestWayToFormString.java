package com.shinnlove.springall.algorithm.leetcode.graph_07.shortestpath;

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
 * LeetCode 1055 · 形成字符串的最短路径 / Shortest Way to Form String · Medium
 * 配套笔记  ../LT_1055_图与网格搜索_形成字符串的最短路径.md
 * 手算样例 1（参数列表 → 参考结果）  ["abc","abcbc"] → 2
 * 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
 * 07_图与网格搜索 / 03_最短路 · 全局 #1784
 * https://leetcode.cn/problems/shortest-way-to-form-string/
 * 双指针、Concatenate until Subsequence、Inverted Index and 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1055.Shortest%20Way%20to%20Form%20String/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-way-to-form-string.md
 */
public class LT1055ShortestWayToFormString {
    public int shortestWay(String source, String target) {
        return new Method1.Solution().shortestWay(source, target);
    }

    public int shortestWayV2(String source, String target) {
        return new Method2.Solution().shortestWay(source, target);
    }

    public int shortestWayV3(String source, String target) {
        return new Method3.Solution().shortestWay(source, target);
    }

    /**
     * 解法 1 · 双指针
     * 把 $target$ 拆成最少段，每段都是 $source$ 的子序列。 $m,n≤ 1000$，可对每一段在 $source$ 上走一遍双指针。 从 $target$ 的当前位置 $j$ 出发，在 $source$ 上尽量多匹配；若一轮结束后 $j$ 没有前进，则 $source$ 缺少某个字符，无解。否则段数加一，继续。 直到 $j$ 走到 $n$。
     * 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为字符串 source 和 target 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1055.Shortest%20Way%20to%20Form%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int shortestWay(String source, String target) {
                int m = source.length(), n = target.length();
                int ans = 0, j = 0;
                // 边界自测  令 j 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (j < n) {
                    int i = 0;
                    boolean ok = false;
                    while (i < m && j < n) {
                        if (source.charAt(i) == target.charAt(j)) {
                            ok = true;
                            ++j;
                        }
                        ++i;
                    }
                    if (!ok) {
                        return -1;
                    }
                    ++ans;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Concatenate until Subsequence
     * The most straightforward approach is to literally concatenate copies of `source` until `target` becomes a subsequence of the concatenated string. We first check if all characters in `target` exist in `source`; if not, it is impossible. Then we keep appending `source` to itself and check after each concatenation whether `target` is now a subsequence. The number of concatenations gives us our answer.
     * 时间: O(T^2 · S) 空间: O(TS)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-way-to-form-string.md
     */
    public static class Method2 {
        public static class Solution {
            public int shortestWay(String source, String target) {

                // Boolean array to mark all characters of source
                boolean[] sourceChars = new boolean[26];
                for (char c : source.toCharArray()) {
                    sourceChars[c - 'a'] = true;
                }

                // Check if all characters of the target are present in the source
                // If any character is not present, return -1
                for (char c : target.toCharArray()) {
                    if (!sourceChars[c - 'a']) {
                        return -1;
                    }
                }

                // Concatenate source until the target is a subsequence of the concatenated string
                String concatenatedSource = source;
                int count = 1;
                while (!isSubsequence(target, concatenatedSource)) {
                    concatenatedSource += source;
                    count++;
                }

                // Number of concatenations done
                return count;
            }

            // To check if toCheck is a subsequence of the inString
            public boolean isSubsequence(String toCheck, String inString) {
                int i = 0, j = 0;
                while (i < toCheck.length() && j < inString.length()) {
                    if (toCheck.charAt(i) == inString.charAt(j)) {
                        i++;
                    }
                    j++;
                }

                return i == toCheck.length();
            }
        }
    }

    /**
     * 解法 3 · Inverted Index and 二分查找
     * The two-pointer approach scans through `source` linearly for each character in `target`, which can be slow. We can speed this up by precomputing the positions of each character in `source`. For any character we need to find, we use binary search to quickly locate the next occurrence at or after our current position. If no such occurrence exists, we wrap to the beginning of `source` and start a new subsequence.
     * 时间: O(S + T log(S)) 空间: O(S)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-way-to-form-string.md
     */
    public static class Method3 {
        public static class Solution {
            public int shortestWay(String source, String target) {

                // List of indices for all characters in source
                ArrayList<Integer>[] charToIndices = new ArrayList[26];
                for (int i = 0; i < source.length(); i++) {
                    char c = source.charAt(i);
                    if (charToIndices[c - 'a'] == null) {
                        charToIndices[c - 'a'] = new ArrayList<>();
                    }
                    charToIndices[c - 'a'].add(i);
                }

                // Pointer for source
                int sourceIterator = 0;

                // Number of times we need to iterate through source
                int count = 1;

                // Find all characters of target in source
                for (char c : target.toCharArray()) {

                    // If the character is not in the source, return -1
                    if (charToIndices[c - 'a'] == null) {
                        return -1;
                    }

                    // Binary search to find the index of the character in source
                    // next to the source iterator
                    ArrayList<Integer> indices = charToIndices[c - 'a'];
                    // 1. 样例 1 中，观察本行执行后 index 的变化（节选）  0 → 0 → 0 → -2。
                    int index = Collections.binarySearch(indices, sourceIterator);

                    // If the index is negative, we need to find the next index
                    // that is greater than the source iterator
                    // 2. 边界自测  令 index 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (index < 0) {
                        index = -index - 1;
                    }

                    // If we have reached the end of the list, we need to iterate
                    // through source again, hence first index of character in source.
                    if (index == indices.size()) {
                        count++;
                        sourceIterator = indices.get(0) + 1;
                    } else {
                        sourceIterator = indices.get(index) + 1;
                    }
                }

                // Return the number of times we need to iterate through source
                return count;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1055, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1055,\"name\":\"shortestWay\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abc\",\"abcbc\"],\"expected\":2},{\"inputs\":[\"abc\",\"acdbc\"],\"expected\":-1},{\"inputs\":[\"xyz\",\"xzyxz\"],\"expected\":3}]}";
}
