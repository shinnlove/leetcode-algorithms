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
 * LeetCode 96 · 不同的二叉搜索树 / Unique Binary Search Trees · Medium
 * 配套笔记  ../LT_0096_动态规划_不同的二叉搜索树.md
 * 枚举根的左右子树规模，用卡特兰式计数。
 * 手算样例 1（参数列表 → 参考结果）  [3] → 5
 * 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
 * 11_动态规划 / 07_区间与树形DP · 全局 #322
 * https://leetcode.cn/problems/unique-binary-search-trees/
 * 动态规划、动态规划 (自顶向下)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0096.Unique%20Binary%20Search%20Trees/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-binary-search-trees.md
 */
public class LT0096UniqueBinarySearchTrees {
    public int numTrees(int n) {
        return new Method1.Solution().numTrees(n);
    }

    public int numTreesV2(int n) {
        return new Method2.Solution().numTrees(n);
    }

    /**
     * 解法 1 · 动态规划
     * 上一题要列出所有树，这一题只要个数。结构相同：选定根后，左右子树的形态数相乘，再对根求和。不同之处在于「树的形态」可以换成「节点个数」——任意 $i$ 个连续整数能构成的 BST 数量相同。 令 $f[i]$ 为 $i$ 个节点的方案数，空树 $f[0] = 1$，按节点数从小到大递推，避免对同一规模重复搜索。 我们定义 $f[i]$ 表示 $[1, i]$ 能产生的二叉搜索树的个数，初始时 $f[0] = 1$，答案为 $f[n]$。 我们可以枚举节点数 $i$，那么左子树节点数 $j \in [0, i - 1]$，右子树节点数 $k = i - j - 1$，左子树节点数和右子树节点数的组合数为 $f[j] × f[k]$，因此 $f[i] = \sum_{j = 0}^{i - 1} f[j] × f[i - j - 1]$。 最后返回 $f[n]$ 即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0096.Unique%20Binary%20Search%20Trees/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numTrees(int n) {
                // 上一题要列出所有树，这一题只要个数。结构相同：选定根后，左右子树的形态数相乘，再对根求和。不同之处在于「树的形态」可以换成「节点个数」——任意 i 个连续整数能构成的 BST 数量相同。 令 f[i] 为 i 个节点的方案数，空树 f[0] = 1，按节点数从小到大递推，避免对同一规模重复搜索。
                int[] f = new int[n + 1];
                f[0] = 1;
                for (int i = 1; i <= n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        f[i] += f[j] * f[i - j - 1];
                    }
                }
                // 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * The recursive solution recalculates the same values multiple times. For instance, `numTrees(3)` might be computed several times when calculating `numTrees(5)`. We can use memoization to cache results and avoid redundant work.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-binary-search-trees.md
     */
    public static class Method2 {
        public static class Solution {
            private Map<Integer, Integer> dp = new HashMap<>();

            public int numTrees(int n) {
                // 1. 边界自测  令 n 恰好等于 1，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (n <= 1) {
                    return 1;
                }
                if (dp.containsKey(n)) {
                    return dp.get(n);
                }

                int res = 0;
                for (int i = 1; i <= n; i++) {
                    // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2 → 2 → 3。
                    res += numTrees(i - 1) * numTrees(n - i);
                }

                dp.put(n, res);
                return res;
            }
        }
    }


    /**
     * 解法 3 · 记忆化、递归
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/13-Dynamic-Programming-1/13-2-Repetitive-Subproblem/0096-unique-binary-search-trees/src/Solution3.java
     */
    public static class Method3 {
        public static class Solution {

            // 方法二：记忆化递归

            private int[] memo;

            public int numTrees(int n) {
                if (n < 0) {
                    return 0;
                }
                if (n < 2) {
                    return 1;
                }
                memo = new int[n + 1];
                memo[0] = 1;
                memo[1] = 1;
                return dfs(n);
            }

            private int dfs(int n) {
                if (memo[n] != 0) {
                    // 1. 需要交出的状态是 memo[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[n];
                }
                int sum = 0;
                for (int i = 1; i <= n; i++) {
                    // 2. 样例 1 中，观察本行执行后 sum 的变化（节选）  1 → 2 → 2 → 3。
                    sum += dfs(i - 1) * dfs(n - i);
                }
                memo[n] = sum;
                return sum;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(96, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":96,\"name\":\"numTrees\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":5},{\"inputs\":[1],\"expected\":1}]}";
}
