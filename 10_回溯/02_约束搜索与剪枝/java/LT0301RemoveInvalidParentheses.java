package com.shinnlove.springall.algorithm.leetcode.backtracking_10.constraints;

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
 * LeetCode 301 · 删除无效的括号 / Remove Invalid Parentheses · Hard
 * 配套笔记  ../LT_0301_回溯_删除无效的括号.md
 * 要求最少删除且返回所有结果，需去重与剪枝。
 * 手算样例 1（参数列表 → 参考结果）  ["()())()"] → ["(())()","()()()"]
 * 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
 * 10_回溯 / 02_约束搜索与剪枝 · 全局 #368
 * https://leetcode.cn/problems/remove-invalid-parentheses/
 * DFS + 剪枝、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0301.Remove%20Invalid%20Parentheses/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/301.md
 */
public class LT0301RemoveInvalidParentheses {
    public List<String> removeInvalidParentheses(String s) {
        return new Method1.Solution().removeInvalidParentheses(s);
    }

    public List<String> removeInvalidParenthesesV2(String s) {
        return new Method2.Solution().removeInvalidParentheses(s);
    }

    /**
     * 解法 1 · DFS + 剪枝
     * 以 dfs(0, l, r, 0, 0, "") 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 合法串须删除最少括号且枚举全部最优结果。若对每个括号独立选择删或不删，长度为 $n$ 时分支过多，且多数路径删除次数并不最小。 先扫描得到必须删除的左、右括号下界 $l$、 $r$。搜索时维护剩余删除额度与当前左右括号计数：剩余字符不足以删完、或右括号已多于左括号，则剪枝。每个位置优先尝试删除（额度允许时），再选择保留，并用集合去重。因此只展开删除次数恰好为最小的路径。 我们首先处理得到字符串 $s$ 待删除的左、右括号的最小数量，分别记为 $l$ 和 $r$。 然后我们设计一个递归函数 `dfs(i, l, r, lcnt, rcnt, t)`，其中： - `i` 表示当前处理到字符串 $s$ 的第 $i$ 个字符； - `l` 和 `r` 分别表示剩余待删除的左、右括号的数量； - `t` 表示当前得到的字符串； - `lcnt` 和 `rcnt` 分别表示当前得到的字符串中左、右括号的数量。 递归函数的逻辑如下：
     * 时间复杂度 O(n 2^n)，空间复杂度 O(n)。长度为 n 的字符串有 2^n 种可能的删除方式，每种删除方式需要 O(n) 的时间复制字符串。因此总时间复杂度为 O(n 2^n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0301.Remove%20Invalid%20Parentheses/README.md
     */
    public static class Method1 {
        public static class Solution {
            private String s;
            private int n;
            private Set<String> ans = new HashSet<>();

            public List<String> removeInvalidParentheses(String s) {
                // 合法串须删除最少括号且枚举全部最优结果。若对每个括号独立选择删或不删，长度为 n 时分支过多，且多数路径删除次数并不最小。 先扫描得到必须删除的左、右括号下界 l、 r。搜索时维护剩余删除额度与当前左右括号计数：剩余字符不足以删完、或右括号已多于左括号，则剪枝。每个位置优先尝试删除（额度允许时），再选择保留，并用集合去重。因此只展开删除次数恰好为最小的路径。
                this.s = s;
                this.n = s.length();
                int l = 0, r = 0;
                for (char c : s.toCharArray()) {
                    if (c == '(') {
                        ++l;
                    } else if (c == ')') {
                        if (l > 0) {
                            --l;
                        } else {
                            ++r;
                        }
                    }
                }
                dfs(0, l, r, 0, 0, "");
                return new ArrayList<>(ans);
            }

            private void dfs(int i, int l, int r, int lcnt, int rcnt, String t) {
                if (i == n) {
                    if (l == 0 && r == 0) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  ["(())()"] → ["()()()","(())()"] → ["()()()","(())()"]。
                        ans.add(t);
                    }
                    return;
                }
                if (n - i < l + r || lcnt < rcnt) {
                    return;
                }
                char c = s.charAt(i);
                if (c == '(' && l > 0) {
                    dfs(i + 1, l - 1, r, lcnt, rcnt, t);
                }
                if (c == ')' && r > 0) {
                    dfs(i + 1, l, r - 1, lcnt, rcnt, t);
                }
                int x = c == '(' ? 1 : 0;
                int y = c == ')' ? 1 : 0;
                dfs(i + 1, l, r, lcnt + x, rcnt + y, t + c);
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 对于字符串 $x$，设删除 $x$ 的一个括号后的字符串为 $y$，连一条从 $x$ 到 $y$ 的有向边，我们可以得到一张有向图。 问题等价于： - 在有向图中找到距离起点 $s$ 最近的所有有效括号字符串。 这可以用 BFS 解决。下面代码用双集合实现 BFS，原理请看【基础算法精讲 13】。 本题每走一步，字符串的长度就减少一（越来越短），所以有向图无环，无需 $vis$ 标记。
     * 长度 n 时最多 2ⁿ 个删除子集。对子串生成、哈希和校验计入 O(n) 成本，时间保守上界 O(n²·2ⁿ)，存储 O(n·2ⁿ)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/301.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> removeInvalidParentheses(String s) {
                ArrayList<String> ans = new ArrayList<>();
                HashSet<String> cur = new HashSet<>();
                cur.add(s); // 起点

                while (true) {
                    for (String t : cur) {
                        if (isValid(t)) {
                            ans.add(t);
                        }
                    }
                    if (!ans.isEmpty()) { // cur 中存在有效括号字符串
                        return ans;
                    }

                    HashSet<String> nxt = new HashSet<>();
                    for (String t : cur) {
                        // 枚举删除 t[i]
                        for (int i = 0; i < t.length(); i++) {
                            // 样例 1 中，观察本行执行后 ch 的变化（节选）  ( → ) → ( → )。
                            char ch = t.charAt(i);
                            if (ch == '(' || ch == ')') {
                                nxt.add(t.substring(0, i) + t.substring(i + 1));
                            }
                        }
                    }
                    cur = nxt;
                }
            }

            private boolean isValid(String s) {
                int left = 0; // 未配对的左括号的个数
                for (char ch : s.toCharArray()) {
                    if (ch == '(') {
                        left++;
                    } else if (ch == ')') {
                        if (left == 0) { // 右括号太多了
                            return false;
                        }
                        left--; // 左右括号配对
                    }
                }
                return left == 0; // 所有左括号都要有对应的右括号
            }
        }
    }


    /**
     * 解法 3 · 深度优先搜索
     * 时间 O(2^n)，空间 O(n + ／ans／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/301.%20Remove%20Invalid%20Parentheses
     */
    public static class Method3 {
        public static class Solution {
          public List<String> removeInvalidParentheses(String s) {
            List<String> ans = new ArrayList<>();
            final int[] counts = getLeftAndRightCounts(s);
            dfs(s, 0, counts[0], counts[1], ans);
            return ans;
          }

          // Similar to 921. Minimum Add to Make Parentheses Valid
          // Returns how many '(' and ')' need to be deleted.
          private int[] getLeftAndRightCounts(final String s) {
            int l = 0;
            int r = 0;

            for (final char c : s.toCharArray())
              if (c == '(')
                ++l;
              else if (c == ')') {
                if (l == 0)
                  ++r;
                else
                  --l;
              }

            return new int[] {l, r};
          }

          private void dfs(final String s, int start, int l, int r, List<String> ans) {
            if (l == 0 && r == 0 && isValid(s)) {
              // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  ["(())()"] → ["(())()","()()()"]。
              ans.add(s);
              return;
            }

            for (int i = start; i < s.length(); ++i) {
              if (i > start && s.charAt(i) == s.charAt(i - 1))
                continue;
              if (l > 0 && s.charAt(i) == '(') // Delete s[i].
                dfs(s.substring(0, i) + s.substring(i + 1), i, l - 1, r, ans);
              else if (r > 0 && s.charAt(i) == ')') // Delete s[i].
                dfs(s.substring(0, i) + s.substring(i + 1), i, l, r - 1, ans);
            }
          }

          private boolean isValid(final String s) {
            int opened = 0; // the number of '(' - # of ')'
            for (final char c : s.toCharArray()) {
              if (c == '(')
                ++opened;
              else if (c == ')')
                --opened;
              // 2. 边界自测  令 opened 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (opened < 0)
                return false;
            }
            return true; // opened == 0
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(301, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":301,\"name\":\"removeInvalidParentheses\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"()())()\"],\"expected\":[\"(())()\",\"()()()\"]},{\"inputs\":[\"(a)())()\"],\"expected\":[\"(a())()\",\"(a)()()\"]},{\"inputs\":[\")(\"],\"expected\":[\"\"]}]}";
}
