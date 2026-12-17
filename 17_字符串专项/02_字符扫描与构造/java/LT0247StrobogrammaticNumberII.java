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
 * LeetCode 247 · 中心对称数 II / Strobogrammatic Number II · Medium
 * 配套笔记  ../LT_0247_字符串专项_中心对称数_II.md
 * 手算样例 1（参数列表 → 参考结果）  [2] → ["11","69","88","96"]
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1067
 * https://leetcode.cn/problems/strobogrammatic-number-ii/
 * 递归、Iteration (Level Order Traversal)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0247.Strobogrammatic%20Number%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number-ii.md
 */
public class LT0247StrobogrammaticNumberII {
    public List<String> findStrobogrammatic(int n) {
        return new Method1.Solution().findStrobogrammatic(n);
    }

    public List<String> findStrobogrammaticV2(int n) {
        return new Method2.Solution().findStrobogrammatic(n);
    }

    /**
     * 解法 1 · 递归
     * 以 dfs(n) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 长度为 $n$ 的中心对称数由更短的合法串左右加配对数字得到。长度为 $1$ 只有 $0,1,8$，长度为 $0$ 为空串。 $dfs(u)$ 在 $dfs(u-2)$ 两侧加 $11,88,69,96$；仅当 $u\neq n$ 时才允许加 $00$，以免出现前导零。 若长度为 $1$，则中心对称数只有 $0, 1, 8$；若长度为 $2$，则中心对称数只有 $11, 69, 88, 96$。 我们设计递归函数 $dfs(u)$，其返回长度为 $u$ 的中心对称数。答案为 $dfs(n)$。 若 $u$ 为 $0$，返回包含一个空串的列表，即 `[""]`；若 $u$ 为 $1$，返回列表 `["0", "1", "8"]`。 若 $u$ 大于 $1$，我们对长度为 $u - 2$ 的所有中心对称数进行遍历，对于每个中心对称数 $v$，在其左右两侧分别添加 $1, 8, 6, 9$，即可得到长度为 `u` 的中心对称数。
     * 时间复杂度 O(2^{n+2})。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0247.Strobogrammatic%20Number%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private static final int[][] PAIRS = {{1, 1}, {8, 8}, {6, 9}, {9, 6}};
            private int n;

            public List<String> findStrobogrammatic(int n) {
                // 长度为 n 的中心对称数由更短的合法串左右加配对数字得到。长度为 1 只有 0,1,8，长度为 0 为空串。 dfs(u) 在 dfs(u-2) 两侧加 11,88,69,96；仅当 u\neq n 时才允许加 00，以免出现前导零。
                this.n = n;
                return dfs(n);
            }

            private List<String> dfs(int u) {
                if (u == 0) {
                    return Collections.singletonList("");
                }
                if (u == 1) {
                    return Arrays.asList("0", "1", "8");
                }
                List<String> ans = new ArrayList<>();
                for (String v : dfs(u - 2)) {
                    for (int[] p : PAIRS) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  ["11"] → ["11","88"] → ["11","88","69"] → ["11","88","69","96"]。
                        ans.add(p[0] + v + p[1]);
                    }
                    if (u != n) {
                        ans.add(0 + v + 0);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 迭代推进 (Level Order Traversal)
     * Instead of recursion, we can build strobogrammatic numbers iteratively using a BFS-like approach. Start from the center and expand outward level by level. For odd-length numbers, begin with single digits (0, 1, 8). For even-length numbers, begin with an empty string. Each iteration adds two digits to the current strings, growing them symmetrically until we reach the target length.
     * 时间: O(N · 5^{⌊ N/2 ⌋ + 1}) 空间: O(N · 5^{⌊ N/2 ⌋})
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/strobogrammatic-number-ii.md
     */
    public static class Method2 {
        public static class Solution {

            public char[][] reversiblePairs = {
                {'0', '0'}, {'1', '1'},
                {'6', '9'}, {'8', '8'}, {'9', '6'}
            };

            public List<String> findStrobogrammatic(int n) {
                Queue<String> q = new LinkedList<>();
                int currStringsLength;

                // When n is even, it means when decreasing by 2 we will go till 0.
                if (n % 2 == 0) {
                    // We will start with 0-digit strobogrammatic numbers.
                    currStringsLength = 0;
                    q.add("");
                } else {
                    // We will start with 1-digit strobogrammatic numbers.
                    currStringsLength = 1;
                    q.add("0");
                    q.add("1");
                    q.add("8");
                }

                // 1. 边界自测  令 currStringsLength 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (currStringsLength < n) {
                    currStringsLength += 2;
                    for (int i = q.size(); i > 0; --i) {
                        String number = q.poll();

                        for (char[] pair : reversiblePairs) {
                            if (currStringsLength != n || pair[0] != '0') {
                                // 2. 样例 1 中，观察本行执行后 q 的变化（节选）  ["11"] → ["11","69"] → ["11","69","88"] → ["11","69","88","96"]。
                                q.add(pair[0] + number + pair[1]);
                            }
                        }
                    }
                }

                List<String> stroboNums = new ArrayList<>();
                while (!q.isEmpty()) {
                    stroboNums.add(q.poll());
                }

                return stroboNums;
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(5^n)，空间 O(／ans／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/247.%20Strobogrammatic%20Number%20II
     */
    public static class Method3 {
        public static class Solution {
          public List<String> findStrobogrammatic(int n) {
            return helper(n, n);
          }

          private List<String> helper(int n, int k) {
            if (n == 0)
              return List.of("");
            if (n == 1)
              return List.of("0", "1", "8");

            List<String> ans = new ArrayList<>();

            for (final String inner : helper(n - 2, k)) {
              // 边界自测  令 n 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (n < k)
                ans.add("0" + inner + "0");
              ans.add("1" + inner + "1");
              ans.add("6" + inner + "9");
              ans.add("8" + inner + "8");
              ans.add("9" + inner + "6");
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(247, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":247,\"name\":\"findStrobogrammatic\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2],\"expected\":[\"11\",\"69\",\"88\",\"96\"]},{\"inputs\":[1],\"expected\":[\"0\",\"1\",\"8\"]}]}";
}
