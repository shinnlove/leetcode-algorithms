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
 * LeetCode 464 · 我能赢吗 / Can I Win · Medium
 * 配套笔记  ../LT_0464_动态规划_我能赢吗.md
 * 手算样例 1（参数列表 → 参考结果）  [10,11] → false
 * 自测  每走一步都要明确下一步由谁决策。若记录当前玩家的优势，轮到对手时视角也随之改变。
 * 11_动态规划 / 09_博弈状态 · 全局 #899
 * https://leetcode.cn/problems/can-i-win/
 * 状态压缩 + 记忆化搜索、记忆化、动态规划、位运算、位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0464.Can%20I%20Win/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/464.%20Can%20I%20Win
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/can-i-win.cpp
 */
public class LT0464CanIWin {
    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        return new Method1.Solution().canIWin(maxChoosableInteger, desiredTotal);
    }

    public boolean canIWinV2(int maxChoosableInteger, int desiredTotal) {
        return new Method2.Solution().canIWin(maxChoosableInteger, desiredTotal);
    }

    public boolean canIWinV3(int maxChoosableInteger, int desiredTotal) {
        return new Method3.Solution().canIWin(maxChoosableInteger, desiredTotal);
    }

    /**
     * 解法 1 · 状态压缩 + 记忆化搜索
     * 以 dfs(0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 两人轮流从 $1..n$ 里不放回取数，累计先达到目标者胜。 $n≤ 20$，状态是已选集合，全集枚举博弈树会重复。 总和不足则无人能赢。否则 $dfs(mask,s)$：枚举未选的 $i$，若 $s+i$ 已达目标或对手在新状态下必败，则当前赢。对 $mask$ 记忆化。 位掩码把集合压成整数，子问题至多 $2^{n}$ 个。先判总和，避免在必输局面上搜索。 我们首先判断可以选择的所有整数的和是否小于目标值，如果是，说明无论如何都无法赢，直接返回 `false`。 然后，我们设计一个函数 $dfs(mask, s)$，其中 $mask$ 表示当前已选择的整数的状态，`s` 表示当前的累计和。函数返回值为当前玩家是否能赢。
     * 时间复杂度 O(2^n)，空间复杂度 O(2^n)。其中 n 是 maxChoosableInteger。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0464.Can%20I%20Win/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<Integer, Boolean> f = new HashMap<>();
            private int maxChoosableInteger;
            private int desiredTotal;

            public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
                // 两人轮流从 1..n 里不放回取数，累计先达到目标者胜。 n\le 20，状态是已选集合，全集枚举博弈树会重复。 总和不足则无人能赢。否则 dfs(mask,s)：枚举未选的 i，若 s+i 已达目标或对手在新状态下必败，则当前赢。对 mask 记忆化。 位掩码把集合压成整数，子问题至多 2^{n} 个。先判总和，避免在必输局面上搜索。
                if ((1 + maxChoosableInteger) * maxChoosableInteger / 2 < desiredTotal) {
                    return false;
                }
                this.maxChoosableInteger = maxChoosableInteger;
                this.desiredTotal = desiredTotal;
                return dfs(0, 0);
            }

            private boolean dfs(int mask, int s) {
                if (f.containsKey(mask)) {
                    return f.get(mask);
                }
                for (int i = 0; i < maxChoosableInteger; ++i) {
                    if ((mask >> i & 1) == 0) {
                        // 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                        if (s + i + 1 >= desiredTotal || !dfs(mask | 1 << i, s + i + 1)) {
                            f.put(mask, true);
                            return true;
                        }
                    }
                }
                f.put(mask, false);
                return false;
            }
        }
    }

    /**
     * 解法 2 · 记忆化、动态规划、位运算
     * 时间 O(n \codt turns)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/464.%20Can%20I%20Win
     */
    public static class Method2 {
        public static class Solution {
          public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
            if (desiredTotal <= 0)
              return true;

            final int sum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;
            if (sum < desiredTotal)
              return false;

            Map<Integer, Boolean> mem = new HashMap<>();
            return canIWin(desiredTotal, 0, maxChoosableInteger, mem);
          }

          // Returns true if the first player can we, where `used` represents the used
          // numbers.
          private boolean canIWin(int total, int used, int maxChoosableInteger, Map<Integer, Boolean> mem) {
            if (total <= 0)
              return false;
            if (mem.containsKey(used))
              return mem.get(used);

            for (int i = 1; i <= maxChoosableInteger; ++i) {
              if ((used >> i & 1) == 1) // Integer i is used.
                continue;
              // 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
              if (!canIWin(total - i, used | 1 << i, maxChoosableInteger, mem))
                return true;
            }

            mem.put(used, false);
            return false;
          }
        }
    }

    /**
     * 解法 3 · 位运算
     * 以 dfs(0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 我们首先判断可以选择的所有整数的和是否小于目标值，如果是，说明无论如何都无法赢，直接返回 `false`。 然后，我们设计一个函数 $dfs(mask, s)$，其中 $mask$ 表示当前已选择的整数的状态，`s` 表示当前的累计和。函数返回值为当前玩家是否能赢。 函数 $dfs(mask, s)$ 的执行过程如下： 我们遍历 $1$ 到 $maxChoosableInteger$ 中的每个整数 $i$，如果 $i$ 还没有被选择，我们可以选择 $i$，如果选择 $i$ 后的累计和 $s + i$ 大于等于目标值 `desiredTotal`，或者对手选择 $i$ 后的结果是输的，那么当前玩家就是赢的，返回 `true`。 如果没有任何一个选择能让当前玩家赢，那么当前玩家就是输的，返回 `false`。 为了避免重复计算，我们使用一个哈希表 `f` 记录已经计算过的状态，键为 $mask$，值为当前玩家是否能赢。
     * 时间 O(n!)，空间 O(n)；时间复杂度 O(2^n)，空间复杂度 O(2^n)。其中 n 是 maxChoosableInteger。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0464.Can%20I%20Win/README.md
     */
    public static class Method3 {
        public static class Solution {
            private Map<Integer, Boolean> f = new HashMap<>();
            private int maxChoosableInteger;
            private int desiredTotal;

            public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
                if ((1 + maxChoosableInteger) * maxChoosableInteger / 2 < desiredTotal) {
                    return false;
                }
                this.maxChoosableInteger = maxChoosableInteger;
                this.desiredTotal = desiredTotal;
                return dfs(0, 0);
            }

            private boolean dfs(int mask, int s) {
                if (f.containsKey(mask)) {
                    return f.get(mask);
                }
                for (int i = 0; i < maxChoosableInteger; ++i) {
                    if ((mask >> i & 1) == 0) {
                        // 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                        if (s + i + 1 >= desiredTotal || !dfs(mask | 1 << i, s + i + 1)) {
                            f.put(mask, true);
                            return true;
                        }
                    }
                }
                f.put(mask, false);
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(464, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":464,\"name\":\"canIWin\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10,11],\"expected\":false},{\"inputs\":[10,0],\"expected\":true},{\"inputs\":[10,1],\"expected\":true}]}";
}
