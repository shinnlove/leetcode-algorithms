package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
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
 * LeetCode 756 · 金字塔转换矩阵 / Pyramid Transition Matrix · Medium
 * 配套笔记  ../LT_0756_动态规划_金字塔转换矩阵.md
 * 手算样例 1（参数列表 → 参考结果）  ["BCD",["BCC","CDE","CEA","FFF"]] → true
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #1121
 * https://leetcode.cn/problems/pyramid-transition-matrix/
 * 记忆化搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0756.Pyramid%20Transition%20Matrix/README.md
 */
public class LT0756PyramidTransitionMatrix {
    public boolean pyramidTransition(String bottom, List<String> allowed) {
        return new Method1.Solution().pyramidTransition(bottom, allowed);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 以 dfs(s, t) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 底层长度不超过 $6$，允许的三元组有限。自底向上枚举每一层的所有合法顶，层短但分支仍会重复同一剩余串。 相邻两块决定上一层对应位置的候选字母，一层的全部候选做笛卡尔积，得到所有可能的上一层字符串。 记忆化 $dfs(s)$：长度为 $1$ 则成功；某对相邻无候选则失败；否则对 $product$ 出的每一层递归。
     * 底长 n，字母表 A。记忆化最多面对 Σ(A^k) 个不同行 k≤n，单行的上一层也可能有 A^(k−1) 个候选。保守时间 O(nA^(2n))，缓存 O(nA^n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0756.Pyramid%20Transition%20Matrix/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int[][] d = new int[7][7];
            private final Map<String, Boolean> f = new HashMap<>();

            public boolean pyramidTransition(String bottom, List<String> allowed) {
                for (String s : allowed) {
                    int a = s.charAt(0) - 'A', b = s.charAt(1) - 'A';
                    d[a][b] |= 1 << (s.charAt(2) - 'A');
                }
                return dfs(bottom, new StringBuilder());
            }

            private boolean dfs(String s, StringBuilder t) {
                if (s.length() == 1) {
                    return true;
                }
                if (t.length() + 1 == s.length()) {
                    return dfs(t.toString(), new StringBuilder());
                }
                String k = s + "." + t.toString();
                Boolean res = f.get(k);
                if (res != null) {
                    return res;
                }
                int a = s.charAt(t.length()) - 'A', b = s.charAt(t.length() + 1) - 'A';
                // 样例 1 中，观察本行执行后 cs 的变化（节选）  4 → 16 → 1。
                int cs = d[a][b];
                for (int i = 0; i < 7; ++i) {
                    if (((cs >> i) & 1) == 1) {
                        t.append((char) ('A' + i));
                        if (dfs(s, t)) {
                            f.put(k, true);
                            return true;
                        }
                        t.setLength(t.length() - 1);
                    }
                }
                f.put(k, false);
                return false;
            }
        }
    }


    /**
     * 解法 2 · 深度优先搜索、哈希计数
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/756.%20Pyramid%20Transition%20Matrix
     */
    public static class Method2 {
        public static class Solution {
          public boolean pyramidTransition(String bottom, List<String> allowed) {
            Map<String, List<Character>> prefixToBlocks = new HashMap<>();

            for (final String a : allowed) {
              final String lowerBlocks = a.substring(0, 2);
              prefixToBlocks.putIfAbsent(lowerBlocks, new LinkedList<>());
              prefixToBlocks.get(lowerBlocks).add(a.charAt(2));
            }

            return dfs(bottom, "", 0, prefixToBlocks);
          }

          private boolean dfs(final String row, final String nextRow, int i,
                              Map<String, List<Character>> prefixToBlocks) {
            if (row.length() == 1)
              return true;
            if (nextRow.length() + 1 == row.length())
              return dfs(nextRow, "", 0, prefixToBlocks);

            final String prefix = row.substring(i, i + 2);

            if (prefixToBlocks.containsKey(prefix))
              for (final char c : prefixToBlocks.get(prefix))
                if (dfs(row, nextRow + c, i + 1, prefixToBlocks))
                  return true;

            return false;
          }
        }
    }

    /**
     * 解法 3 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_756.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * credit: https://discuss.leetcode.com/topic/116042/java-solution-map-backtracking
         */
        public boolean pyramidTransition(String bottom, List<String> allowed) {
            Map<String, List<String>> map = new HashMap<>();
            for (String s : allowed) {
                // 样例 1 中，观察本行执行后 key 的变化（节选）  "BC" → "CD" → "CE" → "FF"。
                String key = s.substring(0, 2);
                if (!map.containsKey(key)) {
                    map.put(key, new ArrayList<>());
                }
                map.get(key).add(s.substring(2));
            }

            return helper(bottom, map);
        }

        private boolean helper(String bottom, Map<String, List<String>> map) {
            if (bottom.length() == 1) {
                return true;
            }
            for (int i = 0; i < bottom.length() - 1; i++) {
                if (!map.containsKey(bottom.substring(i, i + 2))) {
                    return false;
                }
            }
            List<String> ls = new ArrayList<>();
            getList(bottom, 0, new StringBuilder(), ls, map);
            for (String s : ls) {
                if (helper(s, map)) {
                    return true;
                }
            }
            return false;
        }

        private void getList(
                String bottom,
                int idx,
                StringBuilder sb,
                List<String> ls,
                Map<String, List<String>> map) {
            if (idx == bottom.length() - 1) {
                ls.add(sb.toString());
                return;
            }
            for (String s : map.get(bottom.substring(idx, idx + 2))) {
                sb.append(s);
                getList(bottom, idx + 1, sb, ls, map);
                sb.deleteCharAt(sb.length() - 1);
            }
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(756, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":756,\"name\":\"pyramidTransition\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"BCD\",[\"BCC\",\"CDE\",\"CEA\",\"FFF\"]],\"expected\":true},{\"inputs\":[\"AAAA\",[\"AAB\",\"AAC\",\"BCD\",\"BBE\",\"DEF\"]],\"expected\":false}]}";
}
