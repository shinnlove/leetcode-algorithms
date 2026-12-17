package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;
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
 * LeetCode 2014 · 重复 K 次的最长子序列 / Longest Subsequence Repeated k Times · Hard
 * 配套笔记  ../LT_2014_回溯_重复_K_次的最长子序列.md
 * 手算样例 1（参数列表 → 参考结果）  ["letsleetcode",2] → "let"
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1032
 * https://leetcode.cn/problems/longest-subsequence-repeated-k-times/
 * BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2014.Longest%20Subsequence%20Repeated%20k%20Times/README.md
 */
public class LT2014LongestSubsequenceRepeatedKTimes {
    public String longestSubsequenceRepeatedK(String s, int k) {
        return new Method1.Solution().longestSubsequenceRepeatedK(s, k);
    }

    /**
     * 解法 1 · BFS
     * 仅保留出现次数至少k的字符。按长度BFS扩展候选，对每个候选扫描原串判断能否重复k次作为子序列；升序扩展使同层最后成功者字典序最大。 我们可以先统计字符串中每个字符出现的次数，然后将出现次数大于等于 $k$ 的字符按从小到大的顺序存入一个列表 $cs$ 中。接下来，我们可以使用 BFS 来枚举所有可能的子序列。 我们定义一个队列 $q$，初始时将空字符串放入队列中。然后，我们从队列中取出一个字符串 $cur$，并尝试将每个字符 $c \in cs$ 添加到 $cur$ 的末尾，形成一个新的字符串 $nxt$。如果 $nxt$ 是一个重复 $k$ 次的子序列，我们就将其加入到答案中，并将 $nxt$ 放入队列中继续处理。 我们需要一个辅助函数 $check(t, k)$ 来判断字符串 $t$ 是否是字符串 $s$ 的一个重复 $k$ 次的子序列。
     * 设候选字符数a、最长答案L=floor(n/k)<8、实际尝试候选数C，时间O(n·C)，粗略C≤sum(a^i,i=1..L+1)；队列空间O(L·a^L)，另存原串字符数组O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2014.Longest%20Subsequence%20Repeated%20k%20Times/README.md
     */
    public static class Method1 {
        public static class Solution {
            private char[] s;

            public String longestSubsequenceRepeatedK(String s, int k) {
                // 仅保留出现次数至少k的字符。按长度BFS扩展候选，对每个候选扫描原串判断能否重复k次作为子序列；升序扩展使同层最后成功者字典序最大。
                this.s = s.toCharArray();
                int[] cnt = new int[26];
                for (char c : this.s) {
                    cnt[c - 'a']++;
                }

                List<Character> cs = new ArrayList<>();
                for (char c = 'a'; c <= 'z'; ++c) {
                    if (cnt[c - 'a'] >= k) {
                        // 样例 1 中，观察本行执行后 cs 的变化（节选）  [e] → [e,l] → [e,l,t]。
                        cs.add(c);
                    }
                }
                Deque<String> q = new ArrayDeque<>();
                q.offer("");
                String ans = "";
                while (!q.isEmpty()) {
                    String cur = q.poll();
                    for (char c : cs) {
                        String nxt = cur + c;
                        if (check(nxt, k)) {
                            ans = nxt;
                            q.offer(nxt);
                        }
                    }
                }
                return ans;
            }

            private boolean check(String t, int k) {
                int i = 0;
                for (char c : s) {
                    if (c == t.charAt(i)) {
                        i++;
                        if (i == t.length()) {
                            if (--k == 0) {
                                return true;
                            }
                            i = 0;
                        }
                    }
                }
                return false;
            }
        }
    }


    /**
     * 解法 2 · 计数表
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2001_2100/s2014_longest_subsequence_repeated_k_times/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            public String longestSubsequenceRepeatedK(String s, int k) {
                char[] ca = s.toCharArray();
                char[] freq = new char[26];
                for (char value : ca) {
                    ++freq[value - 'a'];
                }
                ArrayList<String>[] cand = new ArrayList[8];
                cand[1] = new ArrayList<>();
                String ans = "";
                for (int i = 0; i < 26; i++) {
                    // 1. 边界自测  令 freq[i] 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (freq[i] >= k) {
                        ans = "" + (char) ('a' + i);
                        cand[1].add(ans);
                    }
                }
                for (int i = 2; i < 8; i++) {
                    cand[i] = new ArrayList<>();
                    for (String prev : cand[i - 1]) {
                        for (String c : cand[1]) {
                            // 2. 样例 1 中，观察本行执行后 next 的变化（节选）  "ee" → "el" → "et" → "le"。
                            String next = prev + c;
                            if (isSubsequenceRepeatedK(ca, next, k)) {
                                ans = next;
                                cand[i].add(ans);
                            }
                        }
                    }
                }
                return ans;
            }

            private boolean isSubsequenceRepeatedK(char[] ca, String t, int k) {
                char[] ta = t.toCharArray();
                int n = ca.length;
                int m = ta.length;
                int i = 0;
                while (k-- > 0) {
                    int j = 0;
                    while (i < n && j < m) {
                        if (ca[i] == ta[j]) {
                            j++;
                        }
                        i++;
                    }
                    if (j != m) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2014, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2014,\"name\":\"longestSubsequenceRepeatedK\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"letsleetcode\",2],\"expected\":\"let\"},{\"inputs\":[\"bb\",2],\"expected\":\"b\"},{\"inputs\":[\"ab\",2],\"expected\":\"\"}]}";
}
