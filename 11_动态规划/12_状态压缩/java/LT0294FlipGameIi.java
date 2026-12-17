package com.shinnlove.springall.algorithm.leetcode.dp_11.mask;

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
 * LeetCode 294 · 翻转游戏 II / Flip Game II · Medium
 * 配套笔记  ../LT_0294_动态规划_翻转游戏_II.md
 * 手算样例 1（参数列表 → 参考结果）  ["++++"] → true
 * 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
 * 11_动态规划 / 12_状态压缩 · 全局 #1780
 * https://leetcode.cn/problems/flip-game-ii/
 * 状态压缩 + 记忆化搜索、Sprague-Grundy 定理、记忆化
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0294.Flip%20Game%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/294.%20Flip%20Game%20II
 */
public class LT0294FlipGameIi {
    public boolean canWin(String currentState) {
        return new Method1.Solution().canWin(currentState);
    }

    public boolean canWinV2(String currentState) {
        return new Method2.Solution().canWin(currentState);
    }

    public boolean canWinV3(String currentState) {
        return new Method3.Solution().canWin(currentState);
    }

    /**
     * 解法 1 · 状态压缩 + 记忆化搜索
     * 双方轮流翻 $++$，无法行动者负。状态可用长度为 $n$ 的位掩码表示 $+$ 的位置，枚举合法翻转后看对手是否必败。 同一掩码会反复出现，记忆化 $dfs(mask)$：存在一步使对手返回假则先手胜。
     * 时间复杂度 O(n^2)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0294.Flip%20Game%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private Map<Long, Boolean> memo = new HashMap<>();

            public boolean canWin(String currentState) {
                long mask = 0;
                n = currentState.length();
                for (int i = 0; i < n; ++i) {
                    if (currentState.charAt(i) == '+') {
                        // 1. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                        mask |= 1 << i;
                    }
                }
                return dfs(mask);
            }

            private boolean dfs(long mask) {
                if (memo.containsKey(mask)) {
                    return memo.get(mask);
                }
                for (int i = 0; i < n - 1; ++i) {
                    if ((mask & (1 << i)) == 0 || (mask & (1 << (i + 1))) == 0) {
                        continue;
                    }
                    if (dfs(mask ^ (1 << i) ^ (1 << (i + 1)))) {
                        continue;
                    }
                    memo.put(mask, true);
                    return true;
                }
                // 2. 样例 1 中，观察本行执行后 memo 的变化（节选）  {0:false} → {0:false,9:false,12:true}。
                memo.put(mask, false);
                return false;
            }
        }
    }

    /**
     * 解法 2 · Sprague-Grundy 定理
     * 记忆化搜索状态数为 $2^n$。连续的 $+$ 段彼此独立，可用 SG 函数：整局 SG 为各段异或，非零则先手胜。
     * 时间复杂度 O(n^2)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0294.Flip%20Game%20II/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int n;
            private int[] sg;

            public boolean canWin(String currentState) {
                n = currentState.length();
                sg = new int[n + 1];
                Arrays.fill(sg, -1);
                int i = 0;
                int ans = 0;
                while (i < n) {
                    int j = i;
                    while (j < n && currentState.charAt(j) == '+') {
                        ++j;
                    }
                    ans ^= win(j - i);
                    i = j + 1;
                }
                return ans > 0;
            }

            private int win(int i) {
                if (sg[i] != -1) {
                    // 需要交出的状态是 sg[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                    return sg[i];
                }
                boolean[] vis = new boolean[n];
                for (int j = 0; j < i - 1; ++j) {
                    vis[win(j) ^ win(i - j - 2)] = true;
                }
                for (int j = 0; j < n; ++j) {
                    if (!vis[j]) {
                        sg[i] = j;
                        return j;
                    }
                }
                return 0;
            }
        }
    }

    /**
     * 解法 3 · 记忆化
     * 时间 O(3^{n / 2})，空间 O(3^{n / 2})
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/294.%20Flip%20Game%20II
     */
    public static class Method3 {
        public static class Solution {
          public boolean canWin(String currentState) {
            if (mem.containsKey(currentState))
              mem.get(currentState);

            // If any of currentState[i:i + 2] == "++" and your friend can't win after
            // changing currentState[i:i + 2] to "--" (or "-"), then you can win.
            for (int i = 0; i + 1 < currentState.length(); ++i)
              if (currentState.charAt(i) == '+' && currentState.charAt(i + 1) == '+' &&
                  !canWin(currentState.substring(0, i) + "-" + currentState.substring(i + 2))) {
                mem.put(currentState, true);
                return true;
              }

            // 样例 1 中，观察本行执行后 mem 的变化（节选）  {"--":false} → {"--":false,"+-+":false,"-++":true}。
            mem.put(currentState, false);
            return false;
          }

          private Map<String, Boolean> mem = new HashMap<>();
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(294, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":294,\"name\":\"canWin\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"++++\"],\"expected\":true},{\"inputs\":[\"+\"],\"expected\":false}]}";
}
