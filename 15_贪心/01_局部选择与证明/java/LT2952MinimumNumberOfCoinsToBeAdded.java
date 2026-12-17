package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2952 · 需要添加的硬币的最小数量 / Minimum Number of Coins to be Added · Medium
 * 配套笔记  ../LT_2952_贪心_需要添加的硬币的最小数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,10],19] → 2
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1877
 * https://leetcode.cn/problems/minimum-number-of-coins-to-be-added/
 * 贪心 + 构造
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2952.Minimum%20Number%20of%20Coins%20to%20be%20Added/README.md
 */
public class LT2952MinimumNumberOfCoinsToBeAdded {
    public int minimumAddedCoins(int[] coins, int target) {
        return new Method1.Solution().minimumAddedCoins(coins, target);
    }

    /**
     * 解法 1 · 贪心 + 构造
     * 要用现有及新加的硬币凑出 $[1,target]$。若已能表示 $[0,s-1]$，加入 $x ≤ s$ 可将区间扩到 $s+x-1$；若下一个硬币太大，则必须先补一枚 $s$，区间翻倍。这是构造完全覆盖的经典贪心。 硬币先排序，指针只前进。 $s ≤ target$ 时循环，每次要么吃掉当前硬币，要么 $s ≤ftarrow 2s$ 并计数。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2952.Minimum%20Number%20of%20Coins%20to%20be%20Added/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumAddedCoins(int[] coins, int target) {
                // 1. 先确定 coins 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(coins);
                int ans = 0;
                for (int i = 0, s = 1; s <= target;) {
                    if (i < coins.length && coins[i] <= s) {
                        // 2. 本轮对 s 的贡献是 coins[i++]。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += coins[i++];
                    } else {
                        s <<= 1;
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2952, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2952,\"name\":\"minimumAddedCoins\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,10],19],\"expected\":2},{\"inputs\":[[1,4,10,5,7,19],19],\"expected\":1},{\"inputs\":[[1,1,1],20],\"expected\":3}]}";
}
