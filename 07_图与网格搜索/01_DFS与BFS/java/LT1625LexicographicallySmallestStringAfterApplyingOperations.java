package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.HashSet;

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
 * LeetCode 1625 · 执行操作后字典序最小的字符串 / Lexicographically Smallest String After Applying Operations · Medium
 * 配套笔记  ../LT_1625_图与网格搜索_执行操作后字典序最小的字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["5525",9,2] → "2050"
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1840
 * https://leetcode.cn/problems/lexicographically-smallest-string-after-applying-operations/
 * BFS、枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1625.Lexicographically%20Smallest%20String%20After%20Applying%20Operations/README.md
 */
public class LT1625LexicographicallySmallestStringAfterApplyingOperations {
    public String findLexSmallestString(String s, int a, int b) {
        return new Method1.Solution().findLexSmallestString(s, a, b);
    }

    public String findLexSmallestStringV2(String s, int a, int b) {
        return new Method2.Solution().findLexSmallestString(s, a, b);
    }

    /**
     * 解法 1 · BFS
     * 累加与轮转可反复施加，状态图的每个结点至多两条出边。字符串长度不超过 $100$ 且仅含数字，可达状态远小于 $10^{100}$，可用 BFS 穷尽。 从 $s$ 出发，对奇数位统一加 $a$（模 $10$）以及右旋 $b$ 位，用集合去重，遍历中维护字典序最小串。
     * 时间复杂度 O(10^2 n^2)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1625.Lexicographically%20Smallest%20String%20After%20Applying%20Operations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String findLexSmallestString(String s, int a, int b) {
                Deque<String> q = new ArrayDeque<>();
                q.offer(s);
                Set<String> vis = new HashSet<>();
                vis.add(s);
                String ans = s;
                int n = s.length();
                while (!q.isEmpty()) {
                    s = q.poll();
                    if (ans.compareTo(s) > 0) {
                        ans = s;
                    }
                    char[] cs = s.toCharArray();
                    for (int i = 1; i < n; i += 2) {
                        cs[i] = (char) (((cs[i] - '0' + a) % 10) + '0');
                    }
                    // 样例 1 中，观察本行执行后 t1 的变化（节选）  "5424" → "5323" → "2454" → "5222"。
                    String t1 = String.valueOf(cs);
                    String t2 = s.substring(n - b) + s.substring(0, n - b);
                    for (String t : List.of(t1, t2)) {
                        if (vis.add(t)) {
                            q.offer(t);
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举
     * 方法一按图搜索，队列与哈希有额外开销。累加周期为 $10$，轮转周期不超过 $n$，且 $b$ 为偶数时累加只影响奇数位。 因此先枚举至多 $n$ 次轮转，再对奇数位枚举 $10$ 次累加；若 $b$ 为奇数，偶数位也可累加，再套一层 $10$ 次枚举，直接取最小串。
     * 时间复杂度 O(10^2 n^2)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1625.Lexicographically%20Smallest%20String%20After%20Applying%20Operations/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String findLexSmallestString(String s, int a, int b) {
                int n = s.length();
                String ans = s;
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  "2555" → "5525" → "2555" → "5525"。
                    s = s.substring(b) + s.substring(0, b);
                    char[] cs = s.toCharArray();
                    for (int j = 0; j < 10; ++j) {
                        for (int k = 1; k < n; k += 2) {
                            cs[k] = (char) (((cs[k] - '0' + a) % 10) + '0');
                        }
                        if ((b & 1) == 1) {
                            for (int p = 0; p < 10; ++p) {
                                for (int k = 0; k < n; k += 2) {
                                    cs[k] = (char) (((cs[k] - '0' + a) % 10) + '0');
                                }
                                s = String.valueOf(cs);
                                if (ans.compareTo(s) > 0) {
                                    ans = s;
                                }
                            }
                        } else {
                            s = String.valueOf(cs);
                            if (ans.compareTo(s) > 0) {
                                ans = s;
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 哈希集合、递归
     * 以 dfs(one, a, b, set) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * S 为实际可达字符串个数，每个状态产生两种长度 n 的后继。时间与辅助空间 O(nS)，S 受旋转周期及十进制加法周期限制。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1601_1700/s1625_lexicographically_smallest_string_after_applying_operations/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private String ans = "z";

            private void dfs(String s, int a, int b, HashSet<String> set) {
                if (set.contains(s)) {
                    return;
                }
                set.add(s);
                String one = add(s, a);
                String two = rotate(s, b);

                dfs(one, a, b, set);
                dfs(two, a, b, set);
            }

            private String add(String s, int a) {
                char[] temp = s.toCharArray();
                for (int i = 1; i < temp.length; i = i + 2) {
                    // 样例 1 中，观察本行执行后 val 的变化（节选）  5 → 5 → 4 → 4。
                    int val = temp[i] - '0';
                    val = (val + a) % 10;
                    temp[i] = (char) (val + '0');
                }
                s = new String(temp);
                if (ans.compareTo(s) > 0) {
                    ans = s;
                }
                return s;
            }

            private String rotate(String s, int b) {
                if (b < 0) {
                    b = b + s.length();
                }
                b = b % s.length();
                b = s.length() - b;
                s = s.substring(b) + s.substring(0, b);
                if (ans.compareTo(s) > 0) {
                    ans = s;
                }
                return s;
            }

            public String findLexSmallestString(String s, int a, int b) {
                HashSet<String> set = new HashSet<>();
                dfs(s, a, b, set);
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1625, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1625,\"name\":\"findLexSmallestString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"5525\",9,2],\"expected\":\"2050\"},{\"inputs\":[\"74\",5,1],\"expected\":\"24\"},{\"inputs\":[\"0011\",4,2],\"expected\":\"0011\"}]}";
}
