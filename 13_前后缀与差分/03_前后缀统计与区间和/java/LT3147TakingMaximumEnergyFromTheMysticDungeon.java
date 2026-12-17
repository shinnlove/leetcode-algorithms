package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 3147 · 从魔法师身上吸取的最大能量 / Taking Maximum Energy From the Mystic Dungeon · Medium
 * 配套笔记  ../LT_3147_前后缀与差分_从魔法师身上吸取的最大能量.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,2,-10,-5,1],3] → 3
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1316
 * https://leetcode.cn/problems/taking-maximum-energy-from-the-mystic-dungeon/
 * 枚举 + 逆序遍历、动态规划、前缀和
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3147.Taking%20Maximum%20Energy%20From%20the%20Mystic%20Dungeon/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3147.%20Taking%20Maximum%20Energy%20From%20the%20Mystic%20Dungeon
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/397/b/README.md
 */
public class LT3147TakingMaximumEnergyFromTheMysticDungeon {
    public int maximumEnergy(int[] energy, int k) {
        return new Method1.Solution().maximumEnergy(energy, k);
    }

    public int maximumEnergyV2(int[] energy, int k) {
        return new Method2.Solution().maximumEnergy(energy, k);
    }

    public int maximumEnergyV3(int[] energy, int k) {
        return new Method3.Solution().maximumEnergy(energy, k);
    }

    /**
     * 解法 1 · 枚举 + 逆序遍历
     * 从某下标出发每次跳 $k$ 步，能量可正可负，求最大路径和。枚举起点再向前累加是 $O(n)$，但若从左往右需要先知道后面的最优后缀。 同一余系互不交叉。从每个余系的末端向前走，前缀和（逆序）的最大值即该起点的最优。 因此在 $[n-k,n)$ 枚举终点，沿 $j-=k$ 累加并更新全局最大。每个下标恰访问一次。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 energy 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3147.Taking%20Maximum%20Energy%20From%20the%20Mystic%20Dungeon/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumEnergy(int[] energy, int k) {
                int ans = -(1 << 30);
                int n = energy.length;
                for (int i = n - k; i < n; ++i) {
                    for (int j = i, s = 0; j >= 0; j -= k) {
                        // 本轮对 s 的贡献是 energy[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += energy[j];
                        ans = Math.max(ans, s);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3147.%20Taking%20Maximum%20Energy%20From%20the%20Mystic%20Dungeon
     */
    public static class Method2 {
        public static class Solution {
          public int maximumEnergy(int[] energy, int k) {
            int[] dp = energy.clone();
            for (int i = energy.length - 1 - k; i >= 0; --i)
              dp[i] += dp[i + k];
            return Arrays.stream(dp).max().getAsInt();
          }
        }
    }

    /**
     * 解法 3 · 前缀和
     * 从特殊到一般，先想一想，$k=1$ 怎么做？ 此时只能一步一步地向右走。无论起点在哪，终点都是 $n-1$。 如果选择 $i$ 为起点，我们计算的是子数组 $[i,n-1]$ 的元素和，即后缀和。 后缀和怎么算？我们可以倒着遍历 $energy$，同时累加元素和，即为后缀和。 答案等于所有后缀和的最大值。 再想一想，$k=2$ 怎么做？ 此时我们有两个终点：$n-2$ 和 $n-1$。 对于终点 $n-1$： - 如果选择 $n-3$ 为起点，那么我们累加的是下标为 $n-3,n-1$ 的元素和。 - 如果选择 $n-5$ 为起点，那么我们累加的是下标为 $n-5,n-3,n-1$ 的元素和。 - 如果选择 $n-7$ 为起点，那么我们累加的是下标为 $n-7,n-5,n-3,n-1$ 的元素和。 - 一般地，从 $n-1$ 开始倒着遍历，步长为 $-k=-2$，累加元素和，计算元素和的最大值。
     * 前缀或分组累计使每个元素只处理常数次。总时间 O(n)，数组型预处理 O(n) 空间，若滚动保存可更低。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/397/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int maximumEnergy(int[] energy, int k) {
                int n = energy.length;
                // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int ans = Integer.MIN_VALUE;
                for (int i = n - k; i < n; i++) { // 枚举终点 i
                    int sufSum = 0;
                    for (int j = i; j >= 0; j -= k) {
                        sufSum += energy[j]; // 计算后缀和
                        // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                        ans = Math.max(ans, sufSum);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3147, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3147,\"name\":\"maximumEnergy\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,2,-10,-5,1],3],\"expected\":3},{\"inputs\":[[-2,-3,-1],2],\"expected\":-1}]}";
}
