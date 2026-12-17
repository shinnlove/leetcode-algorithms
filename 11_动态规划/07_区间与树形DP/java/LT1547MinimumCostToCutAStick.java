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
 * LeetCode 1547 · 切棍子的最小成本 / Minimum Cost to Cut a Stick · Hard
 * 配套笔记  ../LT_1547_动态规划_切棍子的最小成本.md
 * 手算样例 1（参数列表 → 参考结果）  [7,[1,3,4,5]] → 16
 * 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
 * 11_动态规划 / 07_区间与树形DP · 全局 #733
 * https://leetcode.cn/problems/minimum-cost-to-cut-a-stick/
 * 动态规划（区间 DP）、动态规划（另一种枚举方式）、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1547.Minimum%20Cost%20to%20Cut%20a%20Stick/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-cost-to-cut-a-stick.md
 */
public class LT1547MinimumCostToCutAStick {
    public int minCost(int n, int[] cuts) {
        return new Method1.Solution().minCost(n, cuts);
    }

    public int minCostV2(int n, int[] cuts) {
        return new Method2.Solution().minCost(n, cuts);
    }

    public int minCostV3(int n, int[] cuts) {
        return new Method3.Solution().minCost(n, cuts);
    }

    /**
     * 解法 1 · 动态规划（区间 DP）
     * 在长度为 $n$ 的木棍上按给定切点切割，每次代价等于当前这段的长度，求最小总代价。 $n$ 可达 $10^6$，但切点至多 $100$，应在切点上 DP 而不是在木棍坐标上。 把 $0$ 与 $n$ 并入切点并排序。 $f[i][j]$ 表示切完开区间 $(cuts[i],cuts[j])$ 内全部点的最小代价，最后一刀落在 $cuts[k]$ 时转移为 $f[i][k]+f[k][j]+cuts[j]-cuts[i]$。按区间长度递增填表，保证子区间先算完。 我们可以往切割点数组 $cuts$ 中添加两个元素，分别是 $0$ 和 $n$，表示棍子的两端。然后我们对 $cuts$ 数组进行排序，这样我们就可以将整个棍子切割为若干个区间，每个区间都有两个切割点。不妨设此时 $cuts$ 数组的长度为 $m$。 接下来，我们定义 $f[i][j]$ 表示切割区间 $[cuts[i],..cuts[j]]$ 的最小成本。
     * 时间复杂度 O(m^3)，空间复杂度 O(m^2)。其中 m 为修改后的 cuts 数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1547.Minimum%20Cost%20to%20Cut%20a%20Stick/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minCost(int n, int[] cuts) {
                // 在长度为 n 的木棍上按给定切点切割，每次代价等于当前这段的长度，求最小总代价。 n 可达 10^6，但切点至多 100，应在切点上 DP 而不是在木棍坐标上。 把 0 与 n 并入切点并排序。 f[i][j] 表示切完开区间 (cuts[i],cuts[j]) 内全部点的最小代价，最后一刀落在 cuts[k] 时转移为 f[i][k]+f[k][j]+cuts[j]-cuts[i]。按区间长度递增填表，保证子区间先算完。
                List<Integer> nums = new ArrayList<>();
                for (int x : cuts) {
                    // 1. 样例 1 中，观察本行执行后 nums 的变化（节选）  [1] → [1,3] → [1,3,4] → [1,3,4,5]。
                    nums.add(x);
                }
                nums.add(0);
                nums.add(n);
                Collections.sort(nums);
                int m = nums.size();
                int[][] f = new int[m][m];
                for (int l = 2; l < m; ++l) {
                    for (int i = 0; i + l < m; ++i) {
                        int j = i + l;
                        f[i][j] = 1 << 30;
                        for (int k = i + 1; k < j; ++k) {
                            // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.min(f[i][j], f[i][k] + f[k][j] + nums.get(j) - nums.get(i));
                        }
                    }
                }
                // 3. 需要交出的状态是 f[0][m - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0][m - 1];
            }
        }
    }

    /**
     * 解法 2 · 动态规划（另一种枚举方式）
     * 方法一按长度分层枚举，只是为了满足「短区间先于长区间」。同一转移也可以先逆序枚举左端 $i$、再顺序枚举右端 $j$，同样保证 $i<k<j$ 的子状态已算出。渐近复杂度不变，仅枚举次序不同。 我们也可以从大到小枚举 $i$，从小到大枚举 $j$，这样可以保证在计算 $f[i][j]$ 时，状态 $f[i][k]$ 和 $f[k][j]$ 都已经被计算过了，其中 $i \lt k \lt j$。
     * 时间复杂度 O(m^3)，空间复杂度 O(m^2)。其中 m 为修改后的 cuts 数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1547.Minimum%20Cost%20to%20Cut%20a%20Stick/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minCost(int n, int[] cuts) {
                // 方法一按长度分层枚举，只是为了满足「短区间先于长区间」。同一转移也可以先逆序枚举左端 i、再顺序枚举右端 j，同样保证 i<k<j 的子状态已算出。渐近复杂度不变，仅枚举次序不同。
                List<Integer> nums = new ArrayList<>();
                for (int x : cuts) {
                    // 1. 样例 1 中，观察本行执行后 nums 的变化（节选）  [1] → [1,3] → [1,3,4] → [1,3,4,5]。
                    nums.add(x);
                }
                nums.add(0);
                nums.add(n);
                Collections.sort(nums);
                int m = nums.size();
                int[][] f = new int[m][m];
                for (int i = m - 1; i >= 0; --i) {
                    for (int j = i + 2; j < m; ++j) {
                        f[i][j] = 1 << 30;
                        for (int k = i + 1; k < j; ++k) {
                            // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i][j] = Math.min(f[i][j], f[i][k] + f[k][j] + nums.get(j) - nums.get(i));
                        }
                    }
                }
                // 3. 需要交出的状态是 f[0][m - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0][m - 1];
            }
        }
    }

    /**
     * 解法 3 · 递归
     * Each cut costs the length of the current stick segment. The order of cuts matters because earlier cuts determine the lengths of segments for later cuts. We need to try all possible orderings of cuts and find the one with minimum total cost. For a segment from position `l` to `r`, we try each valid cut point, pay the segment length, then recursively solve the resulting sub-segments.
     * 时间: O(m ^ N) 空间: O(N) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-cost-to-cut-a-stick.md
     */
    public static class Method3 {
        public static class Solution {
            public int minCost(int n, int[] cuts) {
                return dfs(0, n, cuts);
            }

            private int dfs(int l, int r, int[] cuts) {
                if (r - l == 1) {
                    return 0;
                }
                // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                for (int c : cuts) {
                    if (l < c && c < r) {
                        // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  3 → 7 → 2 → 6。
                        res = Math.min(res, (r - l) + dfs(l, c, cuts) + dfs(c, r, cuts));
                    }
                }
                return res == Integer.MAX_VALUE ? 0 : res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1547, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1547,\"name\":\"minCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[7,[1,3,4,5]],\"expected\":16},{\"inputs\":[9,[5,6,1,4,2]],\"expected\":22}]}";
}
