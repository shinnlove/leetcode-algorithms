package com.shinnlove.springall.algorithm.leetcode.backtracking_10.combinations;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 22 · 括号生成 / Generate Parentheses · Medium
 * 配套笔记  ../LT_0022_回溯_括号生成.md
 * 手算样例 1（参数列表 → 参考结果）  [3] → ["((()))","(()())","(())()","()(())","()()()"]
 * 自测  前缀 )( 即使再补括号也不可能合法。只要右括号数超过左括号数，当前分支就已失败。
 * 10_回溯 / 01_排列组合与子集 · 全局 #12
 * https://leetcode.cn/problems/generate-parentheses/
 * DFS + 剪枝、枚举括号串并检验前缀平衡、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0022.Generate%20Parentheses/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/generate-parentheses.md
 */
public class LT0022GenerateParentheses {
    public List<String> generateParenthesis(int n) {
        return new Method1.Solution().generateParenthesis(n);
    }

    public List<String> generateParenthesisV2(int n) {
        return new Method2.Solution().generateParenthesis(n);
    }

    public List<String> generateParenthesisV3(int n) {
        return new Method3.Solution().generateParenthesis(n);
    }

    /**
     * 解法 1 · DFS + 剪枝
     * 合法括号串的长度固定为 $2n$。若先枚举所有由左、右括号组成的串再筛出合法者，方案数为 $2^{2n}$。 $n ≤ 8$ 时可以接受，但绝大多数前缀已经不可能构成合法序列。 一旦某前缀中右括号多于左括号，或某一侧的个数超过 $n$，则无论后续如何补全都无法得到合法串。因此只需维护已放入的左、右括号个数 $l$、 $r$，并始终保证 $l ≥ r$ 且二者均不超过 $n$；当 $l = r = n$ 时收入答案。 为此我们用 DFS 依次尝试追加左括号或右括号，以上述不等式剪枝。搜索空间远小于全枚举，额外空间仅为当前串的 $O(n)$。 题目中 $n$ 的范围为 $[1, 8]$，因此我们直接通过“暴力搜索 + 剪枝”的方式通过本题。 我们设计一个函数 $dfs(l, r, t)$，其中 $l$ 和 $r$ 分别表示左括号和右括号的数量，而 $t$ 表示当前的括号序列。那么我们可以得到如下的递归结构：
     * 时间复杂度 O(n 2^{2n})，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0022.Generate%20Parentheses/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<String> ans = new ArrayList<>();
            private int n;

            public List<String> generateParenthesis(int n) {
                // 合法括号串的长度固定为 2n。若先枚举所有由左、右括号组成的串再筛出合法者，方案数为 2^{2n}。 n \le 8 时可以接受，但绝大多数前缀已经不可能构成合法序列。 一旦某前缀中右括号多于左括号，或某一侧的个数超过 n，则无论后续如何补全都无法得到合法串。因此只需维护已放入的左、右括号个数 l、 r，并始终保证 l \ge r 且二者均不超过 n；当 l = r = n 时收入答案。 为此我们用 DFS 依次尝试追加左括号或右括号，以上述不等式剪枝。搜索空间远小于全枚举，额外空间仅为当前串的 O(n)。
                this.n = n;
                dfs(0, 0, "");
                return ans;
            }

            private void dfs(int l, int r, String t) {
                // 1. 右括号已经多于左括号，无论后面如何补全都救不回这个前缀。
                if (l > n || r > n || l < r) {
                    return;
                }
                if (l == n && r == n) {
                    ans.add(t);
                    return;
                }
                // 2. 两个方向分别尝试追加左、右括号，无效前缀交给递归入口拦下。
                dfs(l + 1, r, t + "(");
                dfs(l, r + 1, t + ")");
            }
        }
    }

    /**
     * 解法 2 · 枚举括号串并检验前缀平衡
     * 以 dfs(s + ') 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * Generate all strings of length `2n` using only `'('` and `')'`. Most will be invalid, so for each completed string we validate it: - Keep a `balance` (opens count). - `'('` increases `balance`, `')'` decreases it. - If `balance` ever becomes negative, there are too many `)` early, which is invalid. - At the end, `balance` must be `0`, meaning all opens are closed.
     * 时间: O(2 ^ {2n} * n) 空间: O(2 ^ {2n} * n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/generate-parentheses.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean valid(String s) {
                int open = 0;
                for (char c : s.toCharArray()) {
                    // 样例 1 中，观察本行执行后 open 的变化（节选）  1 → 2 → 3 → 4。
                    open += c == '(' ? 1 : -1;
                    if (open < 0) return false;
                }
                return open == 0;
            }

            void dfs(String s, List<String> res, int n) {
                if (n * 2 == s.length()) {
                    if (valid(s)) res.add(s);
                    return;
                }
                dfs(s + '(', res, n);
                dfs(s + ')', res, n);
            }

            public List<String> generateParenthesis(int n) {
                List<String> res = new ArrayList<>();
                dfs("", res, n);
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划
     * A valid parentheses string can be built from smaller valid strings. Think of this pattern: `( left ) right` - `left` is a valid parentheses string with `i` pairs. - `right` is a valid parentheses string with `k - i - 1` pairs. - Wrapping `left` with `()` guarantees balance. - Appending `right` keeps the string valid. So, every valid result for `k` pairs is formed by combining smaller answers.
     * 时间: O(\frac{4^n}{√{n}}) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/generate-parentheses.md
     */
    public static class Method3 {
        public static class Solution {
            public List<String> generateParenthesis(int n) {
                List<List<String>> res = new ArrayList<>();
                for (int i = 0; i <= n; i++) {
                    // 样例 1 中，观察本行执行后 res 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    res.add(new ArrayList<>());
                }
                res.get(0).add("");

                for (int k = 0; k <= n; k++) {
                    for (int i = 0; i < k; i++) {
                        for (String left : res.get(i)) {
                            for (String right : res.get(k - i - 1)) {
                                res.get(k).add("(" + left + ")" + right);
                            }
                        }
                    }
                }

                return res.get(n);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(22, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":22,\"name\":\"generateParenthesis\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":[\"((()))\",\"(()())\",\"(())()\",\"()(())\",\"()()()\"]},{\"inputs\":[1],\"expected\":[\"()\"]}]}";
}
