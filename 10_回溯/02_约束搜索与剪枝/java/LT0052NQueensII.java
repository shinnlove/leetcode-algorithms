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
 * LeetCode 52 · N 皇后 II / N-Queens II · Hard
 * 配套笔记  ../LT_0052_回溯_N_皇后_II.md
 * 只返回方案数，可不保存棋盘。
 * 手算样例 1（参数列表 → 参考结果）  [4] → 2
 * 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
 * 10_回溯 / 02_约束搜索与剪枝 · 全局 #251
 * https://leetcode.cn/problems/n-queens-ii/
 * 回溯、回溯 (哈希集合)、回溯 (Bit Mask)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0052.N-Queens%20II/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-queens-ii.md
 */
public class LT0052NQueensII {
    public int totalNQueens(int n) {
        return new Method1.Solution().totalNQueens(n);
    }

    public int totalNQueensV2(int n) {
        return new Method2.Solution().totalNQueens(n);
    }

    public int totalNQueensV3(int n) {
        return new Method3.Solution().totalNQueens(n);
    }

    /**
     * 解法 1 · 回溯
     * 以 dfs(0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 本题只要求方案数，不必输出棋盘。若先构造全部解再计数， $n ≤ 9$ 可以完成，但字符串与棋盘拷贝都是多余开销。 约束与 N 皇后相同：每行恰好一个皇后，列与两条对角线互不冲突，仍可用数组 $O(1)$ 标记占用。 因此同样按行回溯，到达第 $n$ 行时将计数加一即可，无需维护棋盘。 我们设计一个函数 $dfs(i)$，表示从第 $i$ 行开始搜索，搜索到的结果累加到答案中。 在第 $i$ 行，我们枚举第 $i$ 行的每一列，如果当前列不与前面已经放置的皇后发生冲突，那么我们就可以放置一个皇后，然后继续搜索下一行，即调用 $dfs(i + 1)$。 如果发生冲突，那么我们就跳过当前列，继续枚举下一列。 判断是否发生冲突，我们需要用三个数组分别记录每一列、每一条正对角线、每一条反对角线是否已经放置了皇后。
     * 时间复杂度 O(n!)，空间复杂度 O(n)。其中 n 是皇后的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0052.N-Queens%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int ans;
            private boolean[] cols = new boolean[10];
            private boolean[] dg = new boolean[20];
            private boolean[] udg = new boolean[20];

            public int totalNQueens(int n) {
                // 本题只要求方案数，不必输出棋盘。若先构造全部解再计数， n \le 9 可以完成，但字符串与棋盘拷贝都是多余开销。 约束与 N 皇后相同：每行恰好一个皇后，列与两条对角线互不冲突，仍可用数组 O(1) 标记占用。 因此同样按行回溯，到达第 n 行时将计数加一即可，无需维护棋盘。
                this.n = n;
                dfs(0);
                return ans;
            }

            private void dfs(int i) {
                if (i == n) {
                    ++ans;
                    return;
                }
                for (int j = 0; j < n; ++j) {
                    int a = i + j, b = i - j + n;
                    if (cols[j] || dg[a] || udg[b]) {
                        continue;
                    }
                    cols[j] = true;
                    dg[a] = true;
                    udg[b] = true;
                    dfs(i + 1);
                    cols[j] = false;
                    dg[a] = false;
                    udg[b] = false;
                }
            }
        }
    }

    /**
     * 解法 2 · 回溯 (哈希集合)
     * Instead of scanning the board to check for conflicts, we can track which columns and diagonals are already occupied using hash sets. Each column has a unique index. For diagonals, cells on the same positive diagonal (bottom-left to top-right) share the same value of `row + col`, while cells on the same negative diagonal (top-left to bottom-right) share the same value of `row - col`. By checking set membership, we determine …
     * 时间: O(n!) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-queens-ii.md
     */
    public static class Method2 {
        public static class Solution {
            Set<Integer> col = new HashSet<>();
            Set<Integer> posDiag = new HashSet<>();
            Set<Integer> negDiag = new HashSet<>();
            int res;

            public int totalNQueens(int n) {
                res = 0;
                backtrack(0, n);
                return res;
            }

            private void backtrack(int r, int n) {
                if (r == n) {
                    res++;
                    return;
                }

                for (int c = 0; c < n; c++) {
                    if (col.contains(c) || posDiag.contains(r + c) || negDiag.contains(r - c)) {
                        continue;
                    }

                    // 样例 1 中，观察本行执行后 col 的变化（节选）  [0] → [0,2] → [0,3] → [0,1,3]。
                    col.add(c);
                    posDiag.add(r + c);
                    negDiag.add(r - c);

                    backtrack(r + 1, n);

                    col.remove(c);
                    posDiag.remove(r + c);
                    negDiag.remove(r - c);
                }
            }
        }
    }

    /**
     * 解法 3 · 回溯 (Bit Mask)
     * Bit manipulation offers the most compact representation for tracking occupied columns and diagonals. We use three integers as bitmasks: each bit in `col` represents whether that column is occupied, and similarly for the two diagonal masks. Checking if a position is attacked becomes a single bitwise AND operation. Setting and unsetting bits is done with XOR. This approach is both space-efficient and cache-friendly.
     * 时间: O(n!) 空间: O(n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-queens-ii.md
     */
    public static class Method3 {
        public static class Solution {
            private int col = 0, posDiag = 0, negDiag = 0, res = 0;

            public int totalNQueens(int n) {
                res = 0;
                backtrack(0, n);
                return res;
            }

            private void backtrack(int r, int n) {
                if (r == n) {
                    res++;
                    return;
                }
                for (int c = 0; c < n; c++) {
                    if ((col & (1 << c)) > 0 || (posDiag & (1 << (r + c))) > 0 ||
                        (negDiag & (1 << (r - c + n))) > 0) {
                        continue;
                    }
                    // 样例 1 中，观察本行执行后 col 的变化（节选）  1 → 5 → 9 → 11。
                    col ^= (1 << c);
                    posDiag ^= (1 << (r + c));
                    negDiag ^= (1 << (r - c + n));

                    backtrack(r + 1, n);

                    col ^= (1 << c);
                    posDiag ^= (1 << (r + c));
                    negDiag ^= (1 << (r - c + n));
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(52, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":52,\"name\":\"totalNQueens\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4],\"expected\":2},{\"inputs\":[1],\"expected\":1}]}";
}
