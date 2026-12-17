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
 * LeetCode 3129 · 找出所有稳定的二进制数组 I / Find All Possible Stable Binary Arrays I · Medium
 * 配套笔记  ../LT_3129_动态规划_找出所有稳定的二进制数组_I.md
 * 手算样例 1（参数列表 → 参考结果）  [1,1,2] → 2
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1076
 * https://leetcode.cn/problems/find-all-possible-stable-binary-arrays-i/
 * 记忆化搜索、动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3129.Find%20All%20Possible%20Stable%20Binary%20Arrays%20I/README.md
 */
public class LT3129FindAllPossibleStableBinaryArraysI {
    public int numberOfStableArrays(int zero, int one, int limit) {
        return new Method1.Solution().numberOfStableArrays(zero, one, limit);
    }

    public int numberOfStableArraysV2(int zero, int one, int limit) {
        return new Method2.Solution().numberOfStableArrays(zero, one, limit);
    }

    /**
     * 解法 1 · 记忆化搜索
     * 推演 f[i][j][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
     * 稳定数组要求任意连续相同段长度不超过 $limit$。在 $zero$ 个 $0$ 与 $one$ 个 $1$ 上直接回溯，方案数随组合爆炸。 填完后的合法性只依赖剩余 $0$、 $1$ 个数以及下一位准备填的数字。连续超限等价于「连续填了 $limit+1$ 个相同位且再往前是另一种位」。 定义 $dfs(i,j,k)$ 为剩余 $i$ 个 $0$、 $j$ 个 $1$ 且下一位填 $k$ 的方案。转移为续填同色或改色，并减去超限的那一支。记忆化后状态量为 $O(zero one)$。
     * 时间复杂度 O(zero one)，空间复杂度 O(zero one)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3129.Find%20All%20Possible%20Stable%20Binary%20Arrays%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int mod = (int) 1e9 + 7;
            private Long[][][] f;
            private int limit;

            public int numberOfStableArrays(int zero, int one, int limit) {
                f = new Long[zero + 1][one + 1][2];
                this.limit = limit;
                return (int) ((dfs(zero, one, 0) + dfs(zero, one, 1)) % mod);
            }

            private long dfs(int i, int j, int k) {
                if (i < 0 || j < 0) {
                    return 0;
                }
                if (i == 0) {
                    return k == 1 && j <= limit ? 1 : 0;
                }
                if (j == 0) {
                    return k == 0 && i <= limit ? 1 : 0;
                }
                if (f[i][j][k] != null) {
                    // 需要交出的状态是 f[i][j][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return f[i][j][k];
                }
                if (k == 0) {
                    f[i][j][k]
                        = (dfs(i - 1, j, 0) + dfs(i - 1, j, 1) - dfs(i - limit - 1, j, 1) + mod) % mod;
                } else {
                    f[i][j][k]
                        = (dfs(i, j - 1, 0) + dfs(i, j - 1, 1) - dfs(i, j - limit - 1, 0) + mod) % mod;
                }
                return f[i][j][k];
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 方法一的状态转移没有后效，递归与缓存的常系数在 $zero,one$ 接近上界时偏大。 同一递推可按剩余个数从小到大填表： $f[i][j][k]$ 表示用掉 $i$ 个 $0$、 $j$ 个 $1$ 且最后一位为 $k$。 边界为只填一种数字且长度不超过 $limit$ 的串。迭代加上模运算后直接读取 $f[zero][one][0]+f[zero][one][1]$。
     * 时间复杂度 O(zero one)，空间复杂度 O(zero one)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3129.Find%20All%20Possible%20Stable%20Binary%20Arrays%20I/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numberOfStableArrays(int zero, int one, int limit) {
                final int mod = (int) 1e9 + 7;
                long[][][] f = new long[zero + 1][one + 1][2];
                for (int i = 1; i <= Math.min(zero, limit); ++i) {
                    f[i][0][0] = 1;
                }
                for (int j = 1; j <= Math.min(one, limit); ++j) {
                    f[0][j][1] = 1;
                }
                for (int i = 1; i <= zero; ++i) {
                    for (int j = 1; j <= one; ++j) {
                        long x = i - limit - 1 < 0 ? 0 : f[i - limit - 1][j][1];
                        long y = j - limit - 1 < 0 ? 0 : f[i][j - limit - 1][0];
                        f[i][j][0] = (f[i - 1][j][0] + f[i - 1][j][1] - x + mod) % mod;
                        f[i][j][1] = (f[i][j - 1][0] + f[i][j - 1][1] - y + mod) % mod;
                    }
                }
                return (int) ((f[zero][one][0] + f[zero][one][1]) % mod);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3129, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3129,\"name\":\"numberOfStableArrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,1,2],\"expected\":2},{\"inputs\":[1,2,1],\"expected\":1},{\"inputs\":[3,3,2],\"expected\":14}]}";
}
