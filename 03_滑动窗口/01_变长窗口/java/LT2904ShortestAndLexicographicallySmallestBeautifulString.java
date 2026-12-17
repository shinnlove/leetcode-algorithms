package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 2904 · 最短且字典序最小的美丽子字符串 / Shortest and Lexicographically Smallest Beautiful String · Medium
 * 配套笔记  ../LT_2904_滑动窗口_最短且字典序最小的美丽子字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["100011001",3] → "11001"
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1532
 * https://leetcode.cn/problems/shortest-and-lexicographically-smallest-beautiful-string/
 * 枚举、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2904.Shortest%20and%20Lexicographically%20Smallest%20Beautiful%20String/README.md
 */
public class LT2904ShortestAndLexicographicallySmallestBeautifulString {
    public String shortestBeautifulSubstring(String s, int k) {
        return new Method1.Solution().shortestBeautifulSubstring(s, k);
    }

    public String shortestBeautifulSubstringV2(String s, int k) {
        return new Method2.Solution().shortestBeautifulSubstring(s, k);
    }

    /**
     * 解法 1 · 枚举
     * 美丽子串含恰好 $k$ 个 $1$。 $n ≤ 100$，枚举全部 $O(n^2)$ 个子串并统计 $1$ 的个数可行。对每个合法子串，按「更短优先，长度相同则字典序更小」更新答案即可。 实现中左端点 $i$ 固定后，右端点从 $i+k$ 起扫，因至少需要 $k$ 个字符才能放下 $k$ 个 $1$。
     * 时间复杂度 O(n^3)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2904.Shortest%20and%20Lexicographically%20Smallest%20Beautiful%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String shortestBeautifulSubstring(String s, int k) {
                int n = s.length();
                String ans = "";
                for (int i = 0; i < n; ++i) {
                    for (int j = i + k; j <= n; ++j) {
                        String t = s.substring(i, j);
                        int cnt = 0;
                        for (char c : t.toCharArray()) {
                            cnt += c - '0';
                        }
                        if (cnt == k
                            && ("".equals(ans) || j - i < ans.length()
                                || (j - i == ans.length() && t.compareTo(ans) < 0))) {
                            // 样例 1 中，观察本行执行后 ans 的变化（节选）  "100011" → "011001" → "11001"。
                            ans = t;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * 枚举在 $n=100$ 时尚可，但对每个子串调用 $count$ 会重复扫描同一区间。美丽子串对应窗口内 $1$ 的个数恰为 $k$，且去掉前导 $0$ 不会减少 $1$ 的个数，因而最短候选必无前导零。 用双指针维护窗口：右端纳入字符，当 $1$ 的个数超过 $k$ 或左端为 $0$ 时收缩左端。每当个数恰为 $k$，再与当前最优串比较长度与字典序。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2904.Shortest%20and%20Lexicographically%20Smallest%20Beautiful%20String/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String shortestBeautifulSubstring(String s, int k) {
                int i = 0, j = 0, cnt = 0;
                int n = s.length();
                String ans = "";
                // 1. 边界自测  令 j 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (j < n) {
                    cnt += s.charAt(j) - '0';
                    while (cnt > k || (i < j && s.charAt(i) == '0')) {
                        cnt -= s.charAt(i) - '0';
                        ++i;
                    }
                    ++j;
                    String t = s.substring(i, j);
                    if (cnt == k
                        && ("".equals(ans) || j - i < ans.length()
                            || (j - i == ans.length() && t.compareTo(ans) < 0))) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  "100011" → "11001"。
                        ans = t;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2904_shortest_and_lexicographically_smallest_beautiful_string/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private int n = 0;

            private int nextOne(String s, int i) {
                for (i++; i < n; i++) {
                    if (s.charAt(i) == '1') {
                        return i;
                    }
                }
                return -1;
            }

            public String shortestBeautifulSubstring(String s, int k) {
                n = s.length();
                int i = nextOne(s, -1);
                int j = i;
                int c = 1;
                while (c != k && j != -1) {
                    j = nextOne(s, j);
                    c++;
                }
                if (c != k || j == -1) {
                    return "";
                }
                int min = j - i + 1;
                String r = s.substring(i, i + min);
                i = nextOne(s, i);
                j = nextOne(s, j);
                while (j != -1) {
                    int temp = j - i + 1;
                    // 边界自测  令 temp 恰好等于 min，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (temp < min) {
                        min = j - i + 1;
                        r = s.substring(i, i + min);
                    } else if (temp == min) {
                        String r1 = s.substring(i, i + min);
                        if (r1.compareTo(r) < 0) {
                            r = r1;
                        }
                    }
                    i = nextOne(s, i);
                    j = nextOne(s, j);
                }
                return r;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2904, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2904,\"name\":\"shortestBeautifulSubstring\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"100011001\",3],\"expected\":\"11001\"},{\"inputs\":[\"1011\",2],\"expected\":\"11\"},{\"inputs\":[\"000\",1],\"expected\":\"\"}]}";
}
