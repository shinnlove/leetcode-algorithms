package com.shinnlove.springall.algorithm.leetcode.dp_11.interval;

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
 * LeetCode 87 · 扰乱字符串 / Scramble String · Hard
 * 配套笔记  ../LT_0087_动态规划_扰乱字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["great","rgeat"] → true
 * 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
 * 11_动态规划 / 07_区间与树形DP · 全局 #701
 * https://leetcode.cn/problems/scramble-string/
 * 记忆化搜索、动态规划（区间 DP）、记忆化、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0087.Scramble%20String/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/87.%20Scramble%20String
 */
public class LT0087ScrambleString {
    public boolean isScramble(String s1, String s2) {
        return new Method1.Solution().isScramble(s1, s2);
    }

    public boolean isScrambleV2(String s1, String s2) {
        return new Method2.Solution().isScramble(s1, s2);
    }

    public boolean isScrambleV3(String s1, String s2) {
        return new Method3.Solution().isScramble(s1, s2);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 推演 f[i][j][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 按定义递归：枚举分割点，尝试交换或不交换后再递归两边，语义正确。同一对子串却会被反复询问。 $n ≤ 30$，若不记忆化，搜索树规模过大。 子问题重叠，状态只取决于「 $s_1$ 从 $i$ 起长 $k$ 的段，能否扰成 $s_2$ 从 $j$ 起长 $k$ 的段」。扰乱对应某次切分后选择交换或不交换：枚举切分长度 $h$，要么两段各自对应，要么交叉对应。 将 $dfs(i, j, k)$ 记忆化后，状态数为 $O(n^3)$，每层再枚举切分 $O(n)$，总时间 $O(n^4)$。 我们设计一个函数 $dfs(i, j, k)$，表示字符串 $s_1$ 从 $i$ 开始长度为 $k$ 的子串是否能变换为字符串 $s_2$ 从 $j$ 开始长度为 $k$ 的子串。如果能变换，返回 `true`，否则返回 `false`。那么答案就是 $dfs(0, 0, n)$，其中 $n$ 是字符串的长度。 函数 $dfs(i, j, k)$ 的计算方式如下：
     * 时间复杂度 O(n^4)，空间复杂度 O(n^3)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0087.Scramble%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Boolean[][][] f;
            private String s1;
            private String s2;

            public boolean isScramble(String s1, String s2) {
                // 按定义递归：枚举分割点，尝试交换或不交换后再递归两边，语义正确。同一对子串却会被反复询问。 n \le 30，若不记忆化，搜索树规模过大。 子问题重叠，状态只取决于「 s_1 从 i 起长 k 的段，能否扰成 s_2 从 j 起长 k 的段」。扰乱对应某次切分后选择交换或不交换：枚举切分长度 h，要么两段各自对应，要么交叉对应。 将 dfs(i, j, k) 记忆化后，状态数为 O(n^3)，每层再枚举切分 O(n)，总时间 O(n^4)。
                int n = s1.length();
                this.s1 = s1;
                this.s2 = s2;
                f = new Boolean[n][n][n + 1];
                return dfs(0, 0, n);
            }

            private boolean dfs(int i, int j, int k) {
                if (f[i][j][k] != null) {
                    // 需要交出的状态是 f[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j][k];
                }
                if (k == 1) {
                    return s1.charAt(i) == s2.charAt(j);
                }
                for (int h = 1; h < k; ++h) {
                    if (dfs(i, j, h) && dfs(i + h, j + h, k - h)) {
                        return f[i][j][k] = true;
                    }
                    if (dfs(i + h, j, k - h) && dfs(i, j + k - h, h)) {
                        return f[i][j][k] = true;
                    }
                }
                return f[i][j][k] = false;
            }
        }
    }

    /**
     * 解法 2 · 动态规划（区间 DP）
     * 推演 f[i][j][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法一的转移已经是 $O(n^4)$，但递归带调用栈，哈希缓存也有常数开销。 $n = 30$ 时深度与哈希都偏贵。 可以把同一套转移写成自底向上。 $f[i][j][k]$ 即 $dfs(i, j, k)$ 的表格：先填长度 $1$，再按长度递增填满。时间与空间同阶，实现更稳。 我们定义 $f[i][j][k]$ 表示字符串 $s_1$ 从 $i$ 开始长度为 $k$ 的子串是否能变换为字符串 $s_2$ 从 $j$ 开始长度为 $k$ 的子串。那么答案就是 $f[0][0][n]$，其中 $n$ 是字符串的长度。 对于长度为 $1$ 的子串，如果 $s_1[i] = s_2[j]$，那么 $f[i][j][1] = true$，否则 $f[i][j][1] = false$。
     * 时间复杂度 O(n^4)，空间复杂度 O(n^3)。其中 n 是字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0087.Scramble%20String/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean isScramble(String s1, String s2) {
                // 方法一的转移已经是 O(n^4)，但递归带调用栈，哈希缓存也有常数开销。 n = 30 时深度与哈希都偏贵。 可以把同一套转移写成自底向上。 f[i][j][k] 即 dfs(i, j, k) 的表格：先填长度 1，再按长度递增填满。时间与空间同阶，实现更稳。
                int n = s1.length();
                boolean[][][] f = new boolean[n][n][n + 1];
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < n; ++j) {
                        f[i][j][1] = s1.charAt(i) == s2.charAt(j);
                    }
                }
                for (int k = 2; k <= n; ++k) {
                    for (int i = 0; i <= n - k; ++i) {
                        for (int j = 0; j <= n - k; ++j) {
                            for (int h = 1; h < k; ++h) {
                                if (f[i][j][h] && f[i + h][j + h][k - h]) {
                                    f[i][j][k] = true;
                                    break;
                                }
                                if (f[i + h][j][k - h] && f[i][j + k - h][h]) {
                                    f[i][j][k] = true;
                                    break;
                                }
                            }
                        }
                    }
                }
                // 需要交出的状态是 f[0][0][n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0][0][n];
            }
        }
    }

    /**
     * 解法 3 · 记忆化、哈希计数
     * 时间 O(n^4)，空间 O(n^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/87.%20Scramble%20String
     */
    public static class Method3 {
        public static class Solution {
          public boolean isScramble(String s1, String s2) {
            if (s1.equals(s2))
              return true;
            final String hashKey = s1 + "+" + s2;
            if (mem.containsKey(hashKey))
              return mem.get(hashKey);

            int[] count = new int[128];

            for (int i = 0; i < s1.length(); ++i) {
              ++count[s1.charAt(i)];
              --count[s2.charAt(i)];
            }

            for (final int freq : count)
              if (freq != 0) {
                // 样例 1 中，观察本行执行后 mem 的变化（节选）  {"g+r":false} → {"g+t":false,"g+r":false}。
                mem.put(hashKey, false);
                return false;
              }

            for (int i = 1; i < s1.length(); ++i) {
              if (isScramble(s1.substring(0, i), s2.substring(0, i)) &&
                  isScramble(s1.substring(i), s2.substring(i))) {
                mem.put(hashKey, true);
                return true;
              }
              if (isScramble(s1.substring(0, i), s2.substring(s2.length() - i)) &&
                  isScramble(s1.substring(i), s2.substring(0, s2.length() - i))) {
                mem.put(hashKey, true);
                return true;
              }
            }

            mem.put(hashKey, false);
            return false;
          }

          private Map<String, Boolean> mem = new HashMap<>();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(87, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":87,\"name\":\"isScramble\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"great\",\"rgeat\"],\"expected\":true},{\"inputs\":[\"abcde\",\"caebd\"],\"expected\":false},{\"inputs\":[\"a\",\"a\"],\"expected\":true}]}";
}
