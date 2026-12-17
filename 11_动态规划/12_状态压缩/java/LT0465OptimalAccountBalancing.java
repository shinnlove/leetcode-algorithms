package com.shinnlove.springall.algorithm.leetcode.dp_11.mask;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;
import java.util.Stack;
import java.util.List;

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
 * LeetCode 465 · 最优账单平衡 / Optimal Account Balancing · Hard
 * 配套笔记  ../LT_0465_动态规划_最优账单平衡.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1,10],[2,0,5]]] → 2
 * 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
 * 11_动态规划 / 12_状态压缩 · 全局 #1105
 * https://leetcode.cn/problems/optimal-account-balancing/
 * 状态压缩动态规划 + 子集枚举、DFS、回溯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0465.Optimal%20Account%20Balancing/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/465.%20Optimal%20Account%20Balancing
 */
public class LT0465OptimalAccountBalancing {
    public int minTransfers(int[][] transactions) {
        return new Method1.Solution().minTransfers(transactions);
    }

    public int minTransfersV2(int[][] transactions) {
        return new Method2.Solution().minTransfers(transactions);
    }

    /**
     * 解法 1 · 状态压缩动态规划 + 子集枚举
     * 把债务清零的最少转账次数。余额为 $0$ 的人可以忽略。对剩余 $m$ 个人枚举转账顺序， $m≤ 12$ 仍偏大，但可以按子集划分。 一个和为 $0$ 的子集最少需要 $|S|-1$ 次转账。令 $f[i]$ 为集合 $i$ 清零的最少次数：仅当收支和为 $0$ 时， $f[i]$ 不超过 $|i|-1$，再与所有非空真子集之和取最小。 子集枚举是 $O(3^m)$。先把交易收成余额数组，再只对和为零的集合做转移。
     * 时间复杂度 O(3^n)，空间复杂度 O(2^n)。其中 n 是人的数量，本题中 n ≤ 12。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0465.Optimal%20Account%20Balancing/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minTransfers(int[][] transactions) {
                int[] g = new int[12];
                for (var t : transactions) {
                    g[t[0]] -= t[2];
                    g[t[1]] += t[2];
                }
                List<Integer> nums = new ArrayList<>();
                for (int x : g) {
                    if (x != 0) {
                        // 1. 样例 1 中，观察本行执行后 nums 的变化（节选）  [-5] → [-5,10] → [-5,10,-5]。
                        nums.add(x);
                    }
                }
                int m = nums.size();
                int[] f = new int[1 << m];
                Arrays.fill(f, 1 << 29);
                f[0] = 0;
                for (int i = 1; i < 1 << m; ++i) {
                    int s = 0;
                    for (int j = 0; j < m; ++j) {
                        if ((i >> j & 1) == 1) {
                            // 2. 本轮对 s 的贡献是 nums.get(j)。手推时保留累加前后的两个值，检查是否多算了一次。
                            s += nums.get(j);
                        }
                    }
                    if (s == 0) {
                        f[i] = Integer.bitCount(i) - 1;
                        for (int j = (i - 1) & i; j > 0; j = (j - 1) & i) {
                            // 3. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i] = Math.min(f[i], f[j] + f[i ^ j]);
                        }
                    }
                }
                // 4. 需要交出的状态是 f[(1 << m) - 1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[(1 << m) - 1];
            }
        }
    }

    /**
     * 解法 2 · DFS、回溯
     * 时间 O(n!)，空间 O(n!)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/465.%20Optimal%20Account%20Balancing
     */
    public static class Method2 {
        public static class Solution {
          public int minTransfers(int[][] transactions) {
            int[] balance = new int[21];
            List<Integer> debts = new ArrayList<>();

            for (int[] t : transactions) {
              final int from = t[0];
              final int to = t[1];
              final int amount = t[2];
              balance[from] -= amount;
              balance[to] += amount;
            }

            for (final int b : balance)
              if (b != 0)
                debts.add(b);

            return dfs(debts, 0);
          }

          private int dfs(List<Integer> debts, int s) {
            while (s < debts.size() && debts.get(s) == 0)
              ++s;
            if (s == debts.size())
              return 0;

            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MAX_VALUE;

            for (int i = s + 1; i < debts.size(); ++i)
              if (debts.get(i) * debts.get(s) < 0) {
                debts.set(i, debts.get(i) + debts.get(s)); // `debts.get(s)` is settled.
                // 2. ans 是滚动维护的历史最小值。新候选 1 + dfs(debts, s + 1) 不能改进时保留原值。
                ans = Math.min(ans, 1 + dfs(debts, s + 1));
                debts.set(i, debts.get(i) - debts.get(s)); // Backtrack.
              }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 单调栈、哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_465.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * Credit: https://discuss.leetcode.com/topic/68948/easy-java-solution-with-explanation
         */
        public int minTransfers(int[][] transactions) {
            if (transactions == null || transactions.length == 0) {
                return 0;
            }
            Map<Integer, Integer> acc = new HashMap<>();
            for (int i = 0; i < transactions.length; i++) {
                // 1. 样例 1 中，观察本行执行后 id1 的变化（节选）  0 → 2。
                int id1 = transactions[i][0];
                int id2 = transactions[i][1];
                int m = transactions[i][2];
                // 2. 查 acc 时，键 id1 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                acc.put(id1, acc.getOrDefault(id1, 0) - m);
                acc.put(id2, acc.getOrDefault(id2, 0) + m);
            }
            List<Integer> negs = new ArrayList<>();
            List<Integer> poss = new ArrayList<>();
            for (Integer key : acc.keySet()) {
                int m = acc.get(key);
                if (m == 0) {
                    continue;
                }
                if (m < 0) {
                    negs.add(-m);
                } else {
                    poss.add(m);
                }
            }
            // 3. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MAX_VALUE;
            Stack<Integer> stNeg = new Stack<>();
            Stack<Integer> stPos = new Stack<>();
            for (int i = 0; i < 1000; i++) {
                for (Integer num : negs) {
                    stNeg.push(num);
                }
                for (Integer num : poss) {
                    stPos.push(num);
                }
                int cur = 0;
                while (!stNeg.isEmpty()) {
                    int n = stNeg.pop();
                    int p = stPos.pop();
                    cur++;
                    if (n == p) {
                        continue;
                    }
                    if (n > p) {
                        stNeg.push(n - p);
                    } else {
                        stPos.push(p - n);
                    }
                }
                // 4. ans 是滚动维护的历史最小值。新候选 cur 不能改进时保留原值。
                ans = Math.min(ans, cur);
                Collections.shuffle(negs);
                Collections.shuffle(poss);
            }
            return ans;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(465, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":465,\"name\":\"minTransfers\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1,10],[2,0,5]]],\"expected\":2},{\"inputs\":[[[0,1,10],[1,0,1],[1,2,5],[2,0,5]]],\"expected\":1}]}";
}
