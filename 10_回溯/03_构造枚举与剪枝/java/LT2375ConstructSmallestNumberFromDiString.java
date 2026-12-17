package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 2375 · 根据模式串构造最小数字 / Construct Smallest Number From DI String · Medium
 * 配套笔记  ../LT_2375_回溯_根据模式串构造最小数字.md
 * 手算样例 1（参数列表 → 参考结果）  ["IIIDIDDD"] → "123549876"
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1165
 * https://leetcode.cn/problems/construct-smallest-number-from-di-string/
 * DFS、栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2375.Construct%20Smallest%20Number%20From%20DI%20String/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2375.%20Construct%20Smallest%20Number%20From%20DI%20String
 */
public class LT2375ConstructSmallestNumberFromDiString {
    public String smallestNumber(String pattern) {
        return new Method1.Solution().smallestNumber(pattern);
    }

    public String smallestNumberV2(String pattern) {
        return new Method2.Solution().smallestNumber(pattern);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 要用 $1..9$ 各至多一次排出满足 $I/D$ 的最短数字串，且字典序最小。 $pattern$ 长至多 $8$，全排列不超过 $9!$，按从小到大搜索即可。 DFS 按位尝试未用数字：已有前缀时用上一个模式约束升降。先试小数字，第一次填满的串即最小解，随即停止。
     * 时间复杂度 O(n!)，空间复杂度 O(n)。其中 n 表示字符串 pattern 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2375.Construct%20Smallest%20Number%20From%20DI%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            private boolean[] vis = new boolean[10];
            private StringBuilder t = new StringBuilder();
            private String p;
            private String ans;

            public String smallestNumber(String pattern) {
                p = pattern;
                dfs(0);
                return ans;
            }

            private void dfs(int u) {
                if (ans != null) {
                    return;
                }
                if (u == p.length() + 1) {
                    ans = t.toString();
                    return;
                }
                for (int i = 1; i < 10; ++i) {
                    if (!vis[i]) {
                        if (u > 0 && p.charAt(u - 1) == 'I' && t.charAt(u - 1) - '0' >= i) {
                            continue;
                        }
                        if (u > 0 && p.charAt(u - 1) == 'D' && t.charAt(u - 1) - '0' <= i) {
                            continue;
                        }
                        // 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[i] = true;
                        t.append(i);
                        dfs(u + 1);
                        t.deleteCharAt(t.length() - 1);
                        vis[i] = false;
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 栈
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2375.%20Construct%20Smallest%20Number%20From%20DI%20String
     */
    public static class Method2 {
        public static class Solution {
          public String smallestNumber(String pattern) {
            StringBuilder sb = new StringBuilder();
            Deque<Character> stack = new ArrayDeque<>(List.of('1'));

            for (final char c : pattern.toCharArray()) {
              // 样例 1 中，观察本行执行后 maxSorFar 的变化（节选）  1 → 2 → 3 → 4。
              char maxSorFar = stack.peek();
              if (c == 'I')
                while (!stack.isEmpty()) {
                  maxSorFar = (char) Math.max(maxSorFar, stack.peek());
                  sb.append(stack.pop());
                }
              stack.push((char) (maxSorFar + 1));
            }

            while (!stack.isEmpty())
              sb.append(stack.pop());

            return sb.toString();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2375, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2375,\"name\":\"smallestNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"IIIDIDDD\"],\"expected\":\"123549876\"},{\"inputs\":[\"DDD\"],\"expected\":\"4321\"}]}";
}
