package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 470 · 用 Rand7() 实现 Rand10() / Implement Rand10() Using Rand7() · Medium
 * 配套笔记  ../LT_0470_数学与数论_用_Rand7()_实现_Rand10().md
 * 手算样例 1（参数列表 → 参考结果）  [1] → [2]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #781
 * https://leetcode.cn/problems/implement-rand10-using-rand7/
 * 拒绝采样、回收被拒绝的区间，继续扩展均匀状态、分别抽取公平的二选一与五选一
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0470.Implement%20Rand10%28%29%20Using%20Rand7%28%29/README.md
 * 本版依据题面独立实现
 */
public class LT0470ImplementRand10UsingRand7 {
    public int rand10() {
        return new Method1.Solution().rand10();
    }

    public int rand10V2() {
        return new Method2.Solution().rand10();
    }

    public int rand10V3() {
        return new Method3.Solution().rand10();
    }

    /**
     * 解法 1 · 拒绝采样
     * 用均匀的 $rand7$ 造均匀的 $rand10$。直接 $rand7\bmod 10$ 会偏斜。两次调用可生成 $[1,49]$ 的均匀整数。 拒绝采样：保留 $[1,40]$，映射为 $x\bmod 10+1$；落在 $41$– $49$ 则重来。 $40$ 能被 $10$ 整除，十个残差各出现四次，因而均匀。 期望调用次数为常数。拒绝区间保证每个结果概率相同。 我们可以使用拒绝采样的方法实现等概率生成任意区间的随机数。拒绝采样的思路是如果生成的随机数落在我们希望的区间内，那么就返回该随机数，否则会不断生成直到生成一个落在区间内的随机数为止。
     * 期望时间复杂度为 O(1)，但是最坏情况下会达到无穷大的时间复杂度。空间复杂度为 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0470.Implement%20Rand10%28%29%20Using%20Rand7%28%29/README.md
     */
    public static class Method1 {
        /**
         * The rand7() API is already defined in the parent class SolBase.
         * public int rand7();
         * @return a random integer in the range 1 to 7
         */
        public static class Solution extends SolBase {
            public int rand10() {
                // 用均匀的 rand7 造均匀的 rand10。直接 rand7\bmod 10 会偏斜。两次调用可生成 [1,49] 的均匀整数。 拒绝采样：保留 [1,40]，映射为 x\bmod 10+1；落在 41– 49 则重来。 40 能被 10 整除，十个残差各出现四次，因而均匀。 期望调用次数为常数。拒绝区间保证每个结果概率相同。
                while (true) {
                    int i = rand7() - 1;
                    int j = rand7();
                    int x = i * 7 + j;
                    // 边界自测  令 x 恰好等于 40，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (x <= 40) {
                        return x % 10 + 1;
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 回收被拒绝的区间，继续扩展均匀状态
     * 两次 rand7 得到 0～48；前 40 个状态可均分成十组。剩下 9 个状态与下一次 rand7 组合为 63 个，再保留 60 个；余下 3 个可扩为 21 个。最后只丢弃一个状态。每一层接受的每个余数次数相同。
     * 期望时间 O(1)，最坏重试次数无上界，辅助空间 O(1)。
     * 本版依据题面独立实现
     */
    public static class Method2 {
        public static class Solution extends SolBase {
            public int rand10() {
                while (true) {
                    int state = (rand7() - 1) * 7 + rand7() - 1;
                    if (state < 40) return state % 10 + 1;
                    state = (state - 40) * 7 + rand7() - 1;
                    if (state < 60) return state % 10 + 1;
                    state = (state - 60) * 7 + rand7() - 1;
                    if (state < 20) return state % 10 + 1;
                }
            }
        }
    }

    /**
     * 解法 3 · 分别抽取公平的二选一与五选一
     * 先舍弃 7，在 1～6 里用奇偶取得一个公平比特；再独立舍弃 6、7，取得一个均匀的五选一下标。2 × 5 个等概率组合恰好对应 1～10。
     * rand7 的期望调用数为 7/6+7/5，期望时间 O(1)，辅助空间 O(1)。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution extends SolBase {
            public int rand10() {
                int coin, slot;
                do { coin = rand7(); } while (coin == 7);
                do { slot = rand7(); } while (slot > 5);
                return 2 * (slot - 1) + (coin % 2) + 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(470, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":470,\"name\":\"rand10\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1],\"expected\":[2]},{\"inputs\":[2],\"expected\":[2,8]},{\"inputs\":[3],\"expected\":[3,8,10]}]}";
}
