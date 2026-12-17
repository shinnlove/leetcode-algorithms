package com.shinnlove.springall.algorithm.leetcode.dp_11.knapsack;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 3592 · 硬币面值还原 / Inverse Coin Change · Medium
 * 配套笔记  ../LT_3592_动态规划_硬币面值还原.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,0,2,0,3,0,4,0,5]] → [2,4,6]
 * 自测  用只有一个候选的输入检验能否重复选择。滚动更新时，遍历方向会改变这一限制。
 * 11_动态规划 / 04_背包与计数 · 全局 #1265
 * https://leetcode.cn/problems/inverse-coin-change/
 * 完全背包反推面额、动态规划
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/inverse-coin-change.cpp
 */
public class LT3592InverseCoinChange {
    public List<Integer> findCoins(int[] numWays) {
        return new Method1.Solution().findCoins(numWays);
    }

    public List<Integer> findCoinsV2(int[] numWays) {
        return new Method2.Solution().findCoins(numWays);
    }

    /**
     * 解法 1 · 完全背包反推面额
     * 按面额从小到大扫描。当前组合数和题目给定值相差 1 时，唯一的新组合是面额本身；其余差值无法由该面额修正。
     * 时间 O(n²)，Java 辅助 O(n)，C++/Python 可在输入上逆向消去面额。
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/inverse-coin-change.cpp
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> findCoins(int[] numWays){
                int n=numWays.length; long[] ways=new long[n+1]; ways[0]=1;
                List<Integer> result=new ArrayList<>();
                for(int coin=1;coin<=n;coin++){
                    if(ways[coin]==numWays[coin-1]) continue;
                    if(ways[coin]+1!=numWays[coin-1]) return new ArrayList<>();
                    // 样例 1 中，观察本行执行后 result 的变化（节选）  [2] → [2,4] → [2,4,6]。
                    result.add(coin);
                    for(int value=coin;value<=n;value++) ways[value]=Math.min(1_000_000_001L,ways[value]+ways[value-coin]);
                }
                return result;
            }
        }
    }

    /**
     * 解法 2 · 动态规划
     * 时间 O(n^2)，空间 O(n)
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3592_inverse_coin_change/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> findCoins(int[] numWays) {
                int n = numWays.length;
                int[] dp = new int[n + 1];
                List<Integer> coins = new ArrayList<>();
                dp[0] = 1;
                for (int i = 0; i < n; i++) {
                    // 样例 1 中，观察本行执行后 amount 的变化（节选）  1 → 2 → 3 → 4。
                    int amount = i + 1;
                    int ways = numWays[i];
                    if (ways > 0 && dp[amount] == ways - 1) {
                        coins.add(amount);
                        for (int coin = amount; coin <= n; coin++) {
                            dp[coin] += dp[coin - amount];
                        }
                    }
                    if (dp[amount] != ways) {
                        return new ArrayList<>();
                    }
                }
                return coins;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3592, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3592,\"name\":\"findCoins\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,0,2,0,3,0,4,0,5]],\"expected\":[2,4,6]},{\"inputs\":[[1,2,2,3,4]],\"expected\":[1,2,5]},{\"inputs\":[[1,2,3,4,15]],\"expected\":[]}]}";
}
