package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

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
 * LeetCode 3327 · 判断 DFS 字符串是否是回文串 / Check if DFS Strings Are Palindromes · Hard
 * 配套笔记  ../LT_3327_二叉树与多叉树_判断_DFS_字符串是否是回文串.md
 * 手算样例 1（参数列表 → 参考结果）  [[-1,0,0,1,1,2],"aababa"] → [true,true,false,true,true,true]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1870
 * https://leetcode.cn/problems/check-if-dfs-strings-are-palindromes/
 * DFS + 字符串哈希、显式栈 + 字符串哈希、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3327.Check%20if%20DFS%20Strings%20Are%20Palindromes/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3327.%20Check%20if%20DFS%20Strings%20Are%20Palindromes
 */
public class LT3327CheckIfDfsStringsArePalindromes {
    public boolean[] findAnswer(int[] parent, String s) {
        return new Method1.Solution().findAnswer(parent, s);
    }

    public boolean[] findAnswerV2(int[] parent, String s) {
        return new Method2.Solution().findAnswer(parent, s);
    }

    public boolean[] findAnswerV3(int[] parent, String s) {
        return new Method3.Solution().findAnswer(parent, s);
    }

    /**
     * 解法 1 · DFS + 字符串哈希
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 每个子树的 $dfsStr$ 是一段连续区间，需判断其是否回文。 $n ≤ 10^5$，不能对每个节点再扫描一遍字符串。 一次 DFS 按遍历顺序写出整棵树的 $dfsStr$，并记下每个节点对应的 $[l, r]$。 对正串与反串分别建哈希后， $O(1)$ 比较区间前半与反串对应前半是否相等，即可判断回文。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3327.Check%20if%20DFS%20Strings%20Are%20Palindromes/README.md
     */
    public static class Method1 {
        public static class Hashing {
            private final long[] p;
            private final long[] h;
            private final long mod;

            public Hashing(String word, long base, int mod) {
                int n = word.length();
                p = new long[n + 1];
                h = new long[n + 1];
                p[0] = 1;
                this.mod = mod;
                for (int i = 1; i <= n; i++) {
                    p[i] = p[i - 1] * base % mod;
                    h[i] = (h[i - 1] * base + word.charAt(i - 1)) % mod;
                }
            }

            public long query(int l, int r) {
                return (h[r] - h[l - 1] * p[r - l + 1] % mod + mod) % mod;
            }
        }

        public static class Solution {
            private char[] s;
            private int[][] pos;
            private List<Integer>[] g;
            private StringBuilder dfsStr = new StringBuilder();

            public boolean[] findAnswer(int[] parent, String s) {
                this.s = s.toCharArray();
                int n = s.length();
                g = new List[n];
                pos = new int[n][0];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int i = 1; i < n; ++i) {
                    g[parent[i]].add(i);
                }
                dfs(0);
                final int base = 13331;
                final int mod = 998244353;
                Hashing h1 = new Hashing(dfsStr.toString(), base, mod);
                Hashing h2 = new Hashing(new StringBuilder(dfsStr).reverse().toString(), base, mod);
                boolean[] ans = new boolean[n];
                for (int i = 0; i < n; ++i) {
                    int l = pos[i][0], r = pos[i][1];
                    int k = r - l + 1;
                    long v1 = h1.query(l, l + k / 2 - 1);
                    long v2 = h2.query(n + 1 - r, n + 1 - r + k / 2 - 1);
                    ans[i] = v1 == v2;
                }
                return ans;
            }

            private void dfs(int i) {
                // 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 1 → 1 → 2。
                int l = dfsStr.length() + 1;
                for (int j : g[i]) {
                    dfs(j);
                }
                dfsStr.append(s[i]);
                int r = dfsStr.length();
                pos[i] = new int[] {l, r};
            }
        }
    }

    /**
     * 解法 2 · 显式栈 + 字符串哈希
     * 每个子树的 $dfsStr$ 是一段连续区间，要判断它是不是回文。 $n ≤ 10^5$，对每个节点再扫一遍字符串是 $O(n^2)$；从根递归写下遍历序，链上的调用深度就是 $n$，会超出递归栈。 后序离开节点时才把自己的字符接到串尾，所以一个节点的区间正好盖住它先写完的所有子孙。孩子必须按邻接表原来的顺序处理，区间的左右端点才和递归遍历一致。 显式栈按 $(\text{节点}, \text{状态})$ 做后序。进入时先压出栈标记，再逆序压孩子，这样孩子仍从左到右弹出。离开时记下 $[l, r]$。正串和反串各建一次哈希， $O(1)$ 比较区间前半与反串对应前半。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3327.Check%20if%20DFS%20Strings%20Are%20Palindromes/README.md
     */
    public static class Method2 {
        public static class Hashing {
            private final long[] p;
            private final long[] h;
            private final long mod;

            public Hashing(String word, long base, int mod) {
                int n = word.length();
                p = new long[n + 1];
                h = new long[n + 1];
                p[0] = 1;
                this.mod = mod;
                for (int i = 1; i <= n; i++) {
                    p[i] = p[i - 1] * base % mod;
                    h[i] = (h[i - 1] * base + word.charAt(i - 1)) % mod;
                }
            }

            public long query(int l, int r) {
                return (h[r] - h[l - 1] * p[r - l + 1] % mod + mod) % mod;
            }
        }

        public static class Solution {
            public boolean[] findAnswer(int[] parent, String s) {
                int n = s.length();
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int i = 1; i < n; ++i) {
                    g[parent[i]].add(i);
                }
                StringBuilder dfsStr = new StringBuilder();
                int[][] pos = new int[n][2];
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {0, 0});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int i = cur[0], state = cur[1];
                    if (state == 0) {
                        pos[i][0] = dfsStr.length() + 1;
                        stk.push(new int[] {i, 1});
                        for (int t = g[i].size() - 1; t >= 0; --t) {
                            stk.push(new int[] {g[i].get(t), 0});
                        }
                    } else {
                        dfsStr.append(s.charAt(i));
                        pos[i][1] = dfsStr.length();
                    }
                }
                final int base = 13331;
                final int mod = 998244353;
                Hashing h1 = new Hashing(dfsStr.toString(), base, mod);
                Hashing h2 = new Hashing(new StringBuilder(dfsStr).reverse().toString(), base, mod);
                boolean[] ans = new boolean[n];
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 1 → 4 → 1。
                    int l = pos[i][0], r = pos[i][1];
                    int k = r - l + 1;
                    long v1 = h1.query(l, l + k / 2 - 1);
                    long v2 = h2.query(n + 1 - r, n + 1 - r + k / 2 - 1);
                    ans[i] = v1 == v2;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · DFS
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3327.%20Check%20if%20DFS%20Strings%20Are%20Palindromes
     */
    public static class Method3 {
        public static class Solution {
          public boolean[] findAnswer(int[] parent, String s) {
            final int n = parent.length;
            boolean[] ans = new boolean[n];
            List<Integer>[] tree = new List[n];
            // start[i] := the start index of `dfsStr` of node i
            int[] start = new int[n];
            // end[i] := the end index of `dfsStr` of node i
            int[] end = new int[n];

            for (int i = 0; i < n; ++i)
              tree[i] = new ArrayList<>();

            StringBuilder dfsStr = new StringBuilder();

            for (int i = 1; i < n; ++i)
              tree[parent[i]].add(i);

            dfs(tree, 0, /*index=*/0, s, start, end, dfsStr);
            final String t = join('@' + dfsStr.toString() + '$', '#');
            final int[] p = manacher(t);

            for (int i = 0; i < n; ++i)
              ans[i] = isPalindrome(start[i], end[i], p);

            return ans;
          }

          // Returns the start index of the "DFS string" of u's next node.
          private int dfs(List<Integer>[] tree, int u, int index, final String s, int[] start, int[] end,
                          StringBuilder dfsStr) {
            start[u] = index;
            for (final int v : tree[u])
              index = dfs(tree, v, index, s, start, end, dfsStr);
            end[u] = index;
            dfsStr.append(s.charAt(u));
            return index + 1;
          }

          // Returns true if `dfsStr[s..e]` is a palindrome by using the precomputed
          // array `p` from the Manacher's algorithm.
          //
          // The precomputed array `p` is based on the string `t` with delimiters and
          // sentinels. Let `t = '#'.join('@' + dfsStr + '$')`. Then, the center of
          // `dfsStr` maps to `t[s + e + 2]` since `dfsStr[s]` maps to `t[2 * s + 2]`
          // and `dfsStr[e]` maps to `t[2 * e + 2]`. So, the center of `dfsStr` is
          // `t[(2 * s + 2 + 2 * e + 2) / 2] = t[s + e + 2]`.
          private boolean isPalindrome(int s, int e, int[] p) {
            final int length = e - s + 1;
            final int center = s + e + 2;
            return p[center] >= length;
          }

          // Returns an array `p` s.t. `p[i]` is the length of the longest palindrome
          // centered at `t[i]`, where `t` is a string with delimiters and sentinels.
          private int[] manacher(final String t) {
            int[] p = new int[t.length()];
            int center = 0;
            for (int i = 1; i < t.length() - 1; ++i) {
              // 1. 样例 1 中，观察本行执行后 rightBoundary 的变化（节选）  0 → 1 → 3 → 3。
              int rightBoundary = center + p[center];
              int mirrorIndex = center - (i - center);
              // 2. 边界自测  令 rightBoundary 恰好等于 i，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (rightBoundary > i)
                p[i] = Math.min(rightBoundary - i, p[mirrorIndex]);
              // Try to expand the palindrome centered at i.
              while (i + 1 + p[i] < t.length() && i - 1 - p[i] >= 0 &&
                     t.charAt(i + 1 + p[i]) == t.charAt(i - 1 - p[i]))
                ++p[i];
              // If a palindrome centered at i expands past `rightBoundary`, adjust
              // the center based on the expanded palindrome.
              if (i + p[i] > rightBoundary) {
                center = i;
              }
            }
            return p;
          }

          private String join(final String s, char delimiter) {
            StringBuilder joined = new StringBuilder();
            for (int i = 0; i < s.length() - 1; ++i) {
              joined.append(s.charAt(i));
              joined.append(delimiter);
            }
            joined.append(s.charAt(s.length() - 1));
            return joined.toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3327, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3327,\"name\":\"findAnswer\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-1,0,0,1,1,2],\"aababa\"],\"expected\":[true,true,false,true,true,true]},{\"inputs\":[[-1,0,0,0,0],\"aabcb\"],\"expected\":[true,true,true,true,true]}]}";
}
