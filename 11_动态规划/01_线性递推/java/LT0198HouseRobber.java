package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 198 · 打家劫舍 / House Robber · Medium
 * 配套笔记  ../LT_0198_动态规划_打家劫舍.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1]] → 4
 * 自测  [2,1,1,2] 中选择首尾得到 4。跳过当前房子只前进一步，选择它则必须跳过紧邻的下一间。
 * 11_动态规划 / 01_线性递推 · 全局 #22
 * https://leetcode.cn/problems/house-robber/
 * 记忆化搜索、动态规划、动态规划（空间优化）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0198.House%20Robber/README.md
 */
public class LT0198HouseRobber {
    public int rob(int[] nums) {
        return new Method1.Solution().rob(nums);
    }

    public int robV2(int[] nums) {
        return new Method2.Solution().rob(nums);
    }

    public int robV3(int[] nums) {
        return new Method3.Solution().rob(nums);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 相邻房屋不能都偷，求最大金额。枚举子集要检查相邻约束，房屋数虽不大，重叠子问题很多。从第 $i$ 间出发：偷则跳到 $i+2$，不偷则到 $i+1$，取较大者。记忆化后每个下标只算一次。 我们设计一个函数 $dfs(i)$，表示从第 $i$ 间房屋开始偷窃能够得到的最高金额。那么答案即为 $dfs(0)$。 函数 $dfs(i)$ 的执行过程如下： - 如果 $i ≥ len(nums)$，表示所有房屋都被考虑过了，直接返回 $0$； - 否则，考虑偷窃第 $i$ 间房屋，那么 $dfs(i) = nums[i] + dfs(i+2)$；不偷窃第 $i$ 间房屋，那么 $dfs(i) = dfs(i+1)$。 - 返回 $max(nums[i] + dfs(i+2), dfs(i+1))$。 为了避免重复计算，我们使用记忆化搜索的方法，将 $dfs(i)$ 的结果保存在一个数组或哈希表中，每次计算前先查询是否已经计算过，如果计算过直接返回结果。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0198.House%20Robber/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Integer[] f;
            private int[] nums;

            public int rob(int[] nums) {
                // 相邻房屋不能都偷，求最大金额。枚举子集要检查相邻约束，房屋数虽不大，重叠子问题很多。从第 i 间出发：偷则跳到 i+2，不偷则到 i+1，取较大者。记忆化后每个下标只算一次。
                this.nums = nums;
                f = new Integer[nums.length];
                return dfs(0);
            }

            private int dfs(int i) {
                if (i >= nums.length) {
                    return 0;
                }
                if (f[i] == null) {
                    // 选当前房屋后必须跳过相邻的一间。若放弃它，下一间仍可选择。
                    f[i] = Math.max(nums[i] + dfs(i + 2), dfs(i + 1));
                }
                return f[i];
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 方法一是递归。 $f[i]$ 表示前 $i$ 间的最大金额，转移只看「偷第 $i$ 间则加 $f[i-2]$，否则继承 $f[i-1]$」，自底向上填表。 我们定义 $f[i]$ 表示前 $i$ 间房屋能偷窃到的最高总金额，初始时 $f[0]=0$, $f[1]=nums[0]$。 考虑 $i \gt 1$ 的情况，第 $i$ 间房屋有两个选项： - 不偷窃第 $i$ 间房屋，偷窃总金额为 $f[i-1]$； - 偷窃第 $i$ 间房屋，偷窃总金额为 $f[i-2]+nums[i-1]$； 因此，我们可以得到状态转移方程： $$ f[i]= \begin{cases} 0, & i=0 \\ nums[0], & i=1 \\ max(f[i-1],f[i-2]+nums[i-1]), & i \gt 1 \end{cases} $$ 最终的答案即为 $f[n]$，其中 $n$ 是数组的长度。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0198.House%20Robber/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int rob(int[] nums) {
                // 方法一是递归。 f[i] 表示前 i 间的最大金额，转移只看「偷第 i 间则加 f[i-2]，否则继承 f[i-1]」，自底向上填表。
                int n = nums.length;
                int[] f = new int[n + 1];
                f[1] = nums[0];
                for (int i = 2; i <= n; ++i) {
                    // 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    f[i] = Math.max(f[i - 1], f[i - 2] + nums[i - 1]);
                }
                // 2. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n];
            }
        }
    }

    /**
     * 解法 3 · 动态规划（空间优化）
     * 方法二的 $f[i]$ 只依赖前两项，两个变量滚动即可，空间降为 $O(1)$。
     * 我们注意到，当 i \gt 2 时， f[i] 只和 f[i-1] 与 f[i-2] 有关，因此我们可以使用两个变量代替数组，将空间复杂度降到 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0198.House%20Robber/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int rob(int[] nums) {
                // 方法二的 f[i] 只依赖前两项，两个变量滚动即可，空间降为 O(1)。
                int f = 0, g = 0;
                for (int x : nums) {
                    // 样例 1 中，观察本行执行后 ff 的变化（节选）  0 → 1 → 2 → 4。
                    int ff = Math.max(f, g);
                    g = f + x;
                    f = ff;
                }
                return Math.max(f, g);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(198, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":198,\"name\":\"rob\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,1]],\"expected\":4},{\"inputs\":[[2,7,9,3,1]],\"expected\":12},{\"inputs\":[[3,8,8]],\"expected\":11},{\"inputs\":[[7,8,7]],\"expected\":14},{\"inputs\":[[6,1,5]],\"expected\":11},{\"inputs\":[[1,8,6,7]],\"expected\":15},{\"inputs\":[[7,4,3,1,3]],\"expected\":13},{\"inputs\":[[6,6,5,5,7,5]],\"expected\":18},{\"inputs\":[[5,6,3,7,2]],\"expected\":13},{\"inputs\":[[1]],\"expected\":1},{\"inputs\":[[1,6,7,5,8,2]],\"expected\":16},{\"inputs\":[[6,2,6,6,7,7,5,3,2]],\"expected\":26},{\"inputs\":[[1,7,3,5,4,1,5,8,5]],\"expected\":22},{\"inputs\":[[2,5,5,7,3,6,6]],\"expected\":18},{\"inputs\":[[5,2,2,5,2,3,5]],\"expected\":15},{\"inputs\":[[1,3,7,8,3,1,3]],\"expected\":14},{\"inputs\":[[3,8]],\"expected\":8},{\"inputs\":[[1,2,1,5,2,4]],\"expected\":11},{\"inputs\":[[2,8,1,7,2,5,5]],\"expected\":20},{\"inputs\":[[5,7,3,5]],\"expected\":12},{\"inputs\":[[6,8,5,1,4,3,6,2,6]],\"expected\":27},{\"inputs\":[[1,8,7,4,1,3]],\"expected\":15},{\"inputs\":[[4,5,6,1]],\"expected\":10},{\"inputs\":[[6,7,2,3,4,4,4,7,7]],\"expected\":23},{\"inputs\":[[2,6,2,5,4,8]],\"expected\":19},{\"inputs\":[[8,2,8,5,1,2,8]],\"expected\":25},{\"inputs\":[[7,6,8,6,2]],\"expected\":17},{\"inputs\":[[7,3,5,6,5]],\"expected\":17},{\"inputs\":[[6,5,8,4]],\"expected\":14},{\"inputs\":[[3,8]],\"expected\":8},{\"inputs\":[[4,3,1,4,8,7,8,5,6]],\"expected\":27},{\"inputs\":[[3,3,1,2,8,5]],\"expected\":12},{\"inputs\":[[5,4,4,3,8]],\"expected\":17},{\"inputs\":[[2,8,3,4,7,3,1]],\"expected\":16}]}";
}
