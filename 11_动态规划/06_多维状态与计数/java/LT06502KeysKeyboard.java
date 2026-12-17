package com.shinnlove.springall.algorithm.leetcode.dp_11.states;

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
 * LeetCode 650 · 两个键的键盘 / 2 Keys Keyboard · Medium
 * 配套笔记  ../LT_0650_动态规划_两个键的键盘.md
 * 手算样例 1（参数列表 → 参考结果）  [3] → 3
 * 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
 * 11_动态规划 / 06_多维状态与计数 · 全局 #636
 * https://leetcode.cn/problems/2-keys-keyboard/
 * 记忆化搜索、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0650.2%20Keys%20Keyboard/README.md
 */
public class LT06502KeysKeyboard {
    public int minSteps(int n) {
        return new Method1.Solution().minSteps(n);
    }

    public int minStepsV2(int n) {
        return new Method2.Solution().minSteps(n);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 从 1 个 `A` 出发，只靠复制与粘贴得到 $n$ 个。操作序列对应把当前长度倍增或累加，搜索树很宽。 若最后一次是把长度为 $n/j$ 的文本粘贴到共 $j$ 份，则 $dfs(n)=min(dfs(n/j)+j)$。对因子记忆化， $n=1$ 为 $0$。 定义 $dfs(i)$ 为输出 $i$ 个字符的最少操作次数。初始化 `dfs(1)=0`。 当 $i\gt 1$ 时，有： $$ dfs(i)=min _{j \mid i} (dfs(\frac{i}{j})+j, i), 2≤ j\lt i $$
     * 时间复杂度 O(n √{n})。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0650.2%20Keys%20Keyboard/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] f;

            public int minSteps(int n) {
                // 从 1 个 A 出发，只靠复制与粘贴得到 n 个。操作序列对应把当前长度倍增或累加，搜索树很宽。 若最后一次是把长度为 n/j 的文本粘贴到共 j 份，则 dfs(n)=\min(dfs(n/j)+j)。对因子记忆化， n=1 为 0。
                f = new int[n + 1];
                Arrays.fill(f, -1);
                return dfs(n);
            }

            private int dfs(int n) {
                if (n == 1) {
                    return 0;
                }
                if (f[n] != -1) {
                    // 1. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[n];
                }
                int ans = n;
                for (int i = 2; i * i <= n; ++i) {
                    if (n % i == 0) {
                        // 2. ans 是滚动维护的历史最小值。新候选 dfs(n / i) + i 不能改进时保留原值。
                        ans = Math.min(ans, dfs(n / i) + i);
                    }
                }
                f[n] = ans;
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 记忆化是自顶向下。改成 $dp[i]$ 自底向上枚举因子，转移相同，避免递归。 记忆化搜索也可以改成动态规划。 $$ dp[i]=min _{j \mid i} (dp[\frac{i}{j}]+j, i), 2≤ j\lt i $$
     * 时间复杂度 O(n √{n})。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0650.2%20Keys%20Keyboard/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minSteps(int n) {
                // 记忆化是自顶向下。改成 dp[i] 自底向上枚举因子，转移相同，避免递归。
                int[] dp = new int[n + 1];
                for (int i = 0; i < n + 1; ++i) {
                    dp[i] = i;
                }
                dp[1] = 0;
                for (int i = 2; i < n + 1; ++i) {
                    for (int j = 2; j * j <= i; ++j) {
                        if (i % j == 0) {
                            // 1. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            dp[i] = Math.min(dp[i], dp[i / j] + j);
                        }
                    }
                }
                // 2. 需要交出的状态是 dp[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return dp[n];
            }
        }
    }


    /**
     * 解法 3 · 数学
     * 最优操作次数等于 $n$ 的质因子之和：每个因子 $i$ 对应一次复制再粘贴 $i-1$ 次。直接分解 $n$ 即可，不必 DP。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0650.2%20Keys%20Keyboard/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int minSteps(int n) {
                int res = 0;
                for (int i = 2; n > 1; ++i) {
                    while (n % i == 0) {
                        // 本轮对 res 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
                        res += i;
                        n /= i;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(650, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":650,\"name\":\"minSteps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":3},{\"inputs\":[1],\"expected\":0}]}";
}
