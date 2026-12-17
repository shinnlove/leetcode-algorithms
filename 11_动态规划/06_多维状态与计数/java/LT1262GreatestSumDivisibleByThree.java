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
 * LeetCode 1262 · 可被三整除的最大和 / Greatest Sum Divisible by Three · Medium
 * 配套笔记  ../LT_1262_动态规划_可被三整除的最大和.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,6,5,1,8]] → 18
 * 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
 * 11_动态规划 / 06_多维状态与计数 · 全局 #825
 * https://leetcode.cn/problems/greatest-sum-divisible-by-three/
 * 动态规划、动态规划（滚动数组）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1262.Greatest%20Sum%20Divisible%20by%20Three/README.md
 */
public class LT1262GreatestSumDivisibleByThree {
    public int maxSumDivThree(int[] nums) {
        return new Method1.Solution().maxSumDivThree(nums);
    }

    public int maxSumDivThreeV2(int[] nums) {
        return new Method2.Solution().maxSumDivThree(nums);
    }

    /**
     * 解法 1 · 动态规划
     * 要最大子序列和能被 $3$ 整除。 $n ≤ 4× 10^4$，不能枚举子集。和模 $3$ 只有三种余数，选或不选当前数只在这三种状态间转移。 $f[i][j]$ 为前 $i$ 个数中模 $3$ 余 $j$ 的最大和。不选则继承，选则从余数 $j-x$ 加上 $x$。答案为 $f[n][0]$。余数把目标约束压成常数个状态。 我们定义 $f[i][j]$ 表示前 $i$ 个数中选取若干个数，使得这若干个数的和模 $3$ 余 $j$ 的最大值。初始时 $f[0][0]=0$，其余为 $-\infty$。 对于 $f[i][j]$，我们可以考虑第 $i$ 个数 $x$ 的状态： - 如果我们不选 $x$，那么 $f[i][j]=f[i-1][j]$； - 如果我们选 $x$，那么 $f[i][j]=f[i-1][(j-x \bmod 3 + 3)\bmod 3]+x$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1262.Greatest%20Sum%20Divisible%20by%20Three/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxSumDivThree(int[] nums) {
                // 要最大子序列和能被 3 整除。 n \le 4\times 10^4，不能枚举子集。和模 3 只有三种余数，选或不选当前数只在这三种状态间转移。 f[i][j] 为前 i 个数中模 3 余 j 的最大和。不选则继承，选则从余数 j-x 加上 x。答案为 f[n][0]。余数把目标约束压成常数个状态。
                int n = nums.length;
                final int inf = 1 << 30;
                int[][] f = new int[n + 1][3];
                f[0][1] = f[0][2] = -inf;
                for (int i = 1; i <= n; ++i) {
                    int x = nums[i - 1];
                    for (int j = 0; j < 3; ++j) {
                        // 1. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i][j] = Math.max(f[i - 1][j], f[i - 1][(j - x % 3 + 3) % 3] + x);
                    }
                }
                // 2. 需要交出的状态是 f[n][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[n][0];
            }
        }
    }

    /**
     * 解法 2 · 动态规划（滚动数组）
     * 方法一用 $O(n)$ 行。第 $i$ 行只读上一行三个值，滚动长度为 $3$ 的数组即可，空间降为常数，转移不变。
     * f[i][j] 只与上一行三个余数状态有关，用长度为 3 的数组滚动即可，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1262.Greatest%20Sum%20Divisible%20by%20Three/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxSumDivThree(int[] nums) {
                // 方法一用 O(n) 行。第 i 行只读上一行三个值，滚动长度为 3 的数组即可，空间降为常数，转移不变。
                final int inf = 1 << 30;
                int[] f = new int[] {0, -inf, -inf};
                for (int x : nums) {
                    int[] g = f.clone();
                    for (int j = 0; j < 3; ++j) {
                        g[j] = Math.max(f[j], f[(j - x % 3 + 3) % 3] + x);
                    }
                    f = g;
                }
                // 需要交出的状态是 f[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[0];
            }
        }
    }


    /**
     * 解法 3 · 状态递推
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1201_1300/s1262_greatest_sum_divisible_by_three/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int maxSumDivThree(int[] nums) {
                int sum = 0;
                int smallestNumWithMod1 = 10001;
                int secondSmallestNumWithMod1 = 10002;
                int smallestNumWithMod2 = 10001;
                int secondSmallestNumWithMod2 = 10002;
                for (int i : nums) {
                    // 本轮对 sum 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += i;
                    if (i % 3 == 1) {
                        if (i <= smallestNumWithMod1) {
                            int temp = smallestNumWithMod1;
                            smallestNumWithMod1 = i;
                            secondSmallestNumWithMod1 = temp;
                        } else if (i < secondSmallestNumWithMod1) {
                            secondSmallestNumWithMod1 = i;
                        }
                    }
                    if (i % 3 == 2) {
                        if (i <= smallestNumWithMod2) {
                            int temp = smallestNumWithMod2;
                            smallestNumWithMod2 = i;
                            secondSmallestNumWithMod2 = temp;
                        } else if (i < secondSmallestNumWithMod2) {
                            secondSmallestNumWithMod2 = i;
                        }
                    }
                }
                if (sum % 3 == 0) {
                    return sum;
                } else if (sum % 3 == 2) {
                    int min =
                            Math.min(smallestNumWithMod2, smallestNumWithMod1 + secondSmallestNumWithMod1);
                    return sum - min;
                } else if (sum % 3 == 1) {
                    int min =
                            Math.min(smallestNumWithMod1, smallestNumWithMod2 + secondSmallestNumWithMod2);
                    return sum - min;
                }
                return sum;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1262, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1262,\"name\":\"maxSumDivThree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,6,5,1,8]],\"expected\":18},{\"inputs\":[[4]],\"expected\":0},{\"inputs\":[[1,2,3,4,4]],\"expected\":12}]}";
}
