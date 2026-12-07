package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 526 · 优美的排列 / Beautiful Arrangement · Medium
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1048
 * https://leetcode.cn/problems/beautiful-arrangement/
 * 回溯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0526.Beautiful%20Arrangement/README.md
 */
public class LT0526BeautifulArrangement {
    public int countArrangement(int n) {
        return new Method1.Solution().countArrangement(n);
    }

    /**
     * 解法 1 · 回溯
     * 当前位置i只能选择满足i%v==0或v%i==0的未用数。回溯版本预计算可选值；位掩码DP用已用数字集合表示状态，下一位置由位数确定。 按位置枚举还能放的数字，满足整除条件则继续搜索。
     * 回溯保守O(n·n!+n²)时间，预计算匹配表O(n²)、递归O(n)；位掩码DP时间O(n·2^n)、空间O(2^n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0526.Beautiful%20Arrangement/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int n;
            private int ans;
            private boolean[] vis;
            private Map<Integer, List<Integer>> match;

            public int countArrangement(int n) {
                // 当前位置i只能选择满足i%v==0或v%i==0的未用数。回溯版本预计算可选值；位掩码DP用已用数字集合表示状态，下一位置由位数确定。
                this.n = n;
                ans = 0;
                vis = new boolean[n + 1];
                match = new HashMap<>();
                for (int i = 1; i <= n; ++i) {
                    for (int j = 1; j <= n; ++j) {
                        if (i % j == 0 || j % i == 0) {
                            match.computeIfAbsent(i, k -> new ArrayList<>()).add(j);
                        }
                    }
                }
                dfs(1);
                return ans;
            }

            private void dfs(int i) {
                if (i == n + 1) {
                    ++ans;
                    return;
                }
                if (!match.containsKey(i)) {
                    return;
                }
                for (int j : match.get(i)) {
                    if (!vis[j]) {
                        vis[j] = true;
                        dfs(i + 1);
                        vis[j] = false;
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 状态压缩动态规划
     * 回溯仍按排列树展开，存在重复子状态：已选集合相同、下一步位置相同，方案数应相同。 $n ≤ 15$ 可用 $2^n$ 子集表示已选数字。 $f[i]$ 为已选集合 $i$ 的方案数。集合大小 $s$ 对应即将填充的位置，枚举未选且与 $s$ 满足整除关系的 $j$ 进行转移。 $f[0]=1$，目标为全集。避免了同一集合的重复搜索。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0526.Beautiful%20Arrangement/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int countArrangement(int N) {
                int maxn = 1 << N;
                int[] f = new int[maxn];
                f[0] = 1;
                for (int i = 0; i < maxn; ++i) {
                    int s = 1;
                    for (int j = 0; j < N; ++j) {
                        s += (i >> j) & 1;
                    }
                    for (int j = 1; j <= N; ++j) {
                        if (((i >> (j - 1) & 1) == 0) && (s % j == 0 || j % s == 0)) {
                            f[i | (1 << (j - 1))] += f[i];
                        }
                    }
                }
                return f[maxn - 1];
            }
        }
    }

    /**
     * 解法 3 · 位掩码、递归
     * 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。
     * 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0501_0600/s0526_beautiful_arrangement/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int countArrangement(int n) {
                return backtrack(n, n, new Integer[1 << (n + 1)], 0);
            }

            private int backtrack(int n, int index, Integer[] cache, int cacheindex) {
                if (index == 0) {
                    return 1;
                }
                int result = 0;
                if (cache[cacheindex] != null) {
                    return cache[cacheindex];
                }
                for (int i = n; i > 0; i--) {
                    if ((cacheindex & (1 << i)) == 0 && (i % (index) == 0 || (index) % i == 0)) {
                        result += backtrack(n, index - 1, cache, cacheindex | 1 << i);
                    }
                }
                cache[cacheindex] = result;
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(526, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":526,\"name\":\"countArrangement\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2],\"expected\":2},{\"inputs\":[1],\"expected\":1}]}";
}
