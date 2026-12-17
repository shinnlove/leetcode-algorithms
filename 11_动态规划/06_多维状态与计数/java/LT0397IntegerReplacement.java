package com.shinnlove.springall.algorithm.leetcode.dp_11.states;
import java.util.LinkedList;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Iterator;
import java.util.HashSet;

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
 * LeetCode 397 · 整数替换 / Integer Replacement · Medium
 * 配套笔记  ../LT_0397_动态规划_整数替换.md
 * 手算样例 1（参数列表 → 参考结果）  [8] → 3
 * 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
 * 11_动态规划 / 06_多维状态与计数 · 全局 #813
 * https://leetcode.cn/problems/integer-replacement/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0397.Integer%20Replacement/README.md
 */
public class LT0397IntegerReplacement {
    public int integerReplacement(int n) {
        return new Method1.Solution().integerReplacement(n);
    }

    /**
     * 解法 1 · 位运算
     * 偶则除 $2$，奇则加一或减一，求到 $1$ 的最少步。BFS 可行，但贪心按二进制更短。偶必右移；奇时若末两位为 $11$ 且不是 $3$，加一可消更多 $1$，否则减一。 $3$ 特判减一，避免加到 $4$ 再除两次多走。循环直到 $1$。
     * 每几步至少消去一位二进制位，时间 O(log(n+1))，辅助 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0397.Integer%20Replacement/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int integerReplacement(int n) {
                int ans = 0;
                while (n != 1) {
                    if ((n & 1) == 0) {
                        n >>>= 1;
                    } else if (n != 3 && (n & 3) == 3) {
                        ++n;
                    } else {
                        --n;
                    }
                    ++ans;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 动态规划、哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0301_0400/s0397_integer_replacement/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int integerReplacement(int n) {
                Map<Integer, Integer> dp = new HashMap<>();
                return solve(n, dp);
            }

            private int solve(int n, Map<Integer, Integer> dp) {
                if (n == 1) {
                    return 0;
                }
                if (dp.containsKey(n)) {
                    return dp.get(n);
                }
                int ans;
                if (n % 2 == 0) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3。
                    ans = 1 + solve(n >>> 1, dp);
                } else {
                    ans = 1 + Math.min(solve(n + 1, dp), solve(n - 1, dp));
                }
                dp.put(n, ans);
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 哈希集合、队列
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_397.java
     */
    public static class Method3 {
        public static class Solution {
        public int integerReplacement(int n) {
            long min = Long.MAX_VALUE;
            Set<long[]> set = new HashSet();
            Queue<long[]> q = new LinkedList();
            long[] pair = new long[] {n, 0};
            q.offer(pair);
            while (!q.isEmpty()) {
                int size = q.size();
                for (int i = 0; i < size; i++) {
                    long[] curr = q.poll();
                    if (curr[0] == 1) {
                        set.add(curr);
                    } else {

                        if (curr[0] % 2 == 0) {
                            curr[0] /= 2;
                            curr[1]++;
                            // 1. 样例 1 中，观察本行执行后 q 的变化（节选）  [[4,1]] → [[2,2]] → [[1,3]]。
                            q.offer(curr);
                        } else {
                            long[] minus = new long[2];
                            minus[0] = curr[0] - 1;
                            minus[1] = curr[1] + 1;
                            q.offer(minus);

                            long[] plus = new long[2];
                            plus[0] = curr[0] + 1;
                            plus[1] = curr[1] + 1;
                            q.offer(plus);
                        }
                    }
                }
            }

            Iterator<long[]> it = set.iterator();
            while (it.hasNext()) {
                // 2. min 是滚动维护的历史最小值。新候选 it.next()[1] 不能改进时保留原值。
                min = Math.min(min, it.next()[1]);
            }
            return (int) min;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(397, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":397,\"name\":\"integerReplacement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[8],\"expected\":3},{\"inputs\":[7],\"expected\":4},{\"inputs\":[4],\"expected\":2}]}";
}
