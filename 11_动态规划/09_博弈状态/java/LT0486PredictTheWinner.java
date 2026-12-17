package com.shinnlove.springall.algorithm.leetcode.dp_11.game;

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
 * LeetCode 486 · 预测赢家 / Predict the Winner · Medium
 * 配套笔记  ../LT_0486_动态规划_预测赢家.md
 * 用当前玩家相对对手的最大净得分建模。
 * 手算样例 1（参数列表 → 参考结果）  [[1,5,2]] → false
 * 自测  每走一步都要明确下一步由谁决策。若记录当前玩家的优势，轮到对手时视角也随之改变。
 * 11_动态规划 / 09_博弈状态 · 全局 #406
 * https://leetcode.cn/problems/predict-the-winner/
 * 记忆化搜索、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0486.Predict%20the%20Winner/README.md
 */
public class LT0486PredictTheWinner {
    public boolean predictTheWinner(int[] nums) {
        return new Method1.Solution().predictTheWinner(nums);
    }

    public boolean predictTheWinnerV2(int[] nums) {
        return new Method2.Solution().predictTheWinner(nums);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 两人轮流取两端，求先手得分是否不少于后手。枚举取法树会重复同一区间。 $dfs(i,j)$ 表示当前玩家在 $[i,j]$ 上相对对手的最大分差：取左得 $nums[i]-dfs(i+1,j)$，取右对称。先手获胜当且仅当 $dfs(0,n-1)≥ 0$。 区间状态 $O(n^2)$，记忆化后每人总是面对已经最优的残局。 我们设计一个函数 $dfs(i, j)$，表示从第 $i$ 个数到第 $j$ 个数，当前玩家与另一个玩家的得分之差的最大值。那么答案就是 $dfs(0, n - 1) ≥ 0$。 函数 $dfs(i, j)$ 的计算方法如下： - 如果 $i > j$，说明当前没有数字了，所以当前玩家没有分数可以拿，差值为 $0$，即 $dfs(i, j) = 0$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0486.Predict%20the%20Winner/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;
            private int[][] f;

            public boolean predictTheWinner(int[] nums) {
                // 两人轮流取两端，求先手得分是否不少于后手。枚举取法树会重复同一区间。 dfs(i,j) 表示当前玩家在 [i,j] 上相对对手的最大分差：取左得 nums[i]-dfs(i+1,j)，取右对称。先手获胜当且仅当 dfs(0,n-1)\ge 0。 区间状态 O(n^2)，记忆化后每人总是面对已经最优的残局。
                this.nums = nums;
                int n = nums.length;
                f = new int[n][n];
                return dfs(0, n - 1) >= 0;
            }

            private int dfs(int i, int j) {
                if (i > j) {
                    return 0;
                }
                if (f[i][j] != 0) {
                    // 1. 需要交出的状态是 f[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j];
                }
                // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                return f[i][j] = Math.max(nums[i] - dfs(i + 1, j), nums[j] - dfs(i, j - 1));
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 推演 f[i][i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 方法一的转移可改成表： $f[i][j]$ 同义，先填长度为 $1$ 的对角线，再按区间从小到大（ $i$ 降 $j$ 升）填。去掉递归栈，复杂度相同。 我们也可以使用动态规划的方法，定义 $f[i][j]$ 表示当前玩家在 $nums[i..j]$ 这些数字中能够获得的最大得分的差值。那么最后答案就是 $f[0][n - 1] ≥ 0$。 初始时 $f[i][i]=nums[i]$，因为只有一个数，所以当前玩家只能拿取这个数，得分差值为 $nums[i]$。 考虑 $f[i][j]$，其中 $i < j$，有两种情况： - 如果当前玩家拿走了 $nums[i]$，那么剩下的数字为 $nums[i + 1..j]$，此时轮到另一个玩家进行游戏，所以 $f[i][j] = nums[i] - f[i + 1][j]$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0486.Predict%20the%20Winner/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean predictTheWinner(int[] nums) {
                // 方法一的转移可改成表： f[i][j] 同义，先填长度为 1 的对角线，再按区间从小到大（ i 降 j 升）填。去掉递归栈，复杂度相同。
                int n = nums.length;
                int[][] f = new int[n][n];
                for (int i = 0; i < n; ++i) {
                    f[i][i] = nums[i];
                }
                for (int i = n - 2; i >= 0; --i) {
                    // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        f[i][j] = Math.max(nums[i] - f[i + 1][j], nums[j] - f[i][j - 1]);
                    }
                }
                return f[0][n - 1] >= 0;
            }
        }
    }


    /**
     * 解法 3 · 三、递归搜索 + 保存递归返回值 = 记忆化搜索
     * 设玩家 1 的最终得分为 $A$，玩家 2 的最终得分为 $B$。如果 $A≥ B$，那么玩家 1 获胜，否则玩家 2 获胜。 用得分之差的观点来看，为了获胜，玩家 1 需要最大化 $A-B$，玩家 2 需要最小化 $A-B$（或者说最大化 $B-A$）。 也就是说，每个玩家都需要最大化自己的得分减去对手的得分。 看示例 1，$nums = [1,5,2]$。枚举玩家 1 在第一回合移除的整数： - 移除最左边的整数 $nums[0]=1$，那么需要解决的问题是：剩余整数为 $nums' = [5,2]$，玩家 2（现在是先手）的得分减去玩家 1（现在是后手）的得分最大是多少。 - 移除最右边的整数 $nums[2]=2$，那么需要解决的问题是：剩余整数为 $nums' = [1,5]$，玩家 2（现在是先手）的得分减去玩家 1（现在是后手）的得分最大是多少。 这些问题都是和原问题相似的、规模更小的子问题，可以用递归解决。
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/486.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean predictTheWinner(int[] nums) {
                int n = nums.length;
                int[][] memo = new int[n][n];
                for (int[] row : memo) {
                    Arrays.fill(row, Integer.MIN_VALUE); // MIN_VALUE 表示该状态没有计算过
                }
                return dfs(0, n - 1, nums, memo) >= 0;
            }

            // 缓存装饰器，避免重复计算 dfs（一行代码实现记忆化）
            private int dfs(int i, int j, int[] nums, int[][] memo) {
                if (memo[i][j] != Integer.MIN_VALUE) { // 之前计算过
                    // 1. 需要交出的状态是 memo[i][j]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return memo[i][j];
                }
                if (i == j) {
                    return memo[i][j] = nums[i]; // 记忆化
                }
                // 2. 写入 memo[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                return memo[i][j] = Math.max(nums[i] - dfs(i + 1, j, nums, memo),
                                             nums[j] - dfs(i, j - 1, nums, memo));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(486, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":486,\"name\":\"predictTheWinner\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,5,2]],\"expected\":false},{\"inputs\":[[1,5,233,7]],\"expected\":true}]}";
}
