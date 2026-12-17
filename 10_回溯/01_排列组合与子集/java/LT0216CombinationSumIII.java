package com.shinnlove.springall.algorithm.leetcode.backtracking_10.combinations;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 216 · 组合总和 III / Combination Sum III · Medium
 * 10_回溯 / 01_排列组合与子集 · 全局 #362
 * https://leetcode.cn/problems/combination-sum-iii/
 * 剪枝 + 回溯（两种方式）、二进制枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0216.Combination%20Sum%20III/README.md
 */
public class LT0216CombinationSumIII {
    public List<List<Integer>> combinationSum3(int k, int n) {
        return new Method1.Solution().combinationSum3(k, n);
    }

    public List<List<Integer>> combinationSum3V2(int k, int n) {
        return new Method2.Solution().combinationSum3(k, n);
    }

    /**
     * 解法 1 · 剪枝 + 回溯（两种方式）
     * 从 $1$ 到 $9$ 中选 $k$ 个数使其和为 $n$，全集很小，可以全部枚举。按数字递增决策“选或不选”，并在剩余和、已选个数或数字越界时剪枝。 函数 $dfs(i,s)$ 表示当前考虑到 $i$、剩余和为 $s$，选 $i$ 则递归 $dfs(i+1,s-i)$，否则 $dfs(i+1,s)$。 我们设计一个函数 $dfs(i, s)$，表示当前枚举到数字 $i$，还剩下和为 $s$ 的数字需要枚举，当前搜索路径为 $t$，答案为 $ans$。 函数 $dfs(i, s)$ 的执行逻辑如下： 方式一： - 如果 $s = 0$，且当前搜索路径 $t$ 的长度为 $k$，说明找到了一组答案，将 $t$ 加入 $ans$ 中，然后返回。 - 如果 $i \gt 9$ 或者 $i \gt s$ 或者当前搜索路径 $t$ 的长度大于 $k$，说明当前搜索路径不可能是答案，直接返回。
     * 时间复杂度 O(2^9 · 9)，空间复杂度 O(k)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0216.Combination%20Sum%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<List<Integer>> ans = new ArrayList<>();
            private List<Integer> t = new ArrayList<>();
            private int k;

            public List<List<Integer>> combinationSum3(int k, int n) {
                // 从 1 到 9 中选 k 个数使其和为 n，全集很小，可以全部枚举。按数字递增决策“选或不选”，并在剩余和、已选个数或数字越界时剪枝。 函数 dfs(i,s) 表示当前考虑到 i、剩余和为 s，选 i 则递归 dfs(i+1,s-i)，否则 dfs(i+1,s)。
                this.k = k;
                dfs(1, n);
                return ans;
            }

            private void dfs(int i, int s) {
                if (s == 0) {
                    if (t.size() == k) {
                        ans.add(new ArrayList<>(t));
                    }
                    return;
                }
                if (i > 9 || i > s || t.size() >= k) {
                    return;
                }
                t.add(i);
                dfs(i + 1, s - i);
                t.remove(t.size() - 1);
                dfs(i + 1, s);
            }
        }
    }

    /**
     * 解法 2 · 二进制枚举
     * 回溯依赖递归栈。 $1$ 到 $9$ 只有 $2^9$ 个子集，可用长度为 $9$ 的二进制掩码枚举。 若掩码中 $1$ 的个数为 $k$ 且对应数字之和为 $n$，则收集该子集。 我们可以用一个长度为 $9$ 的二进制整数表示数字 $1$ 到 $9$ 的选取情况，其中二进制整数的第 $i$ 位表示数字 $i + 1$ 是否被选取，如果第 $i$ 位为 $1$，则表示数字 $i + 1$ 被选取，否则表示数字 $i + 1$ 没有被选取。 我们在 $0, 2^9)$ 范围内枚举二进制整数，对于当前枚举到的二进制整数 $mask$，如果 $mask$ 的二进制表示中 $1$ 的个数为 $k$，且 $mask$ 的二进制表示中 $1$ 所对应的数字之和为 $n$，则说明 $mask$ 对应的数字选取方案是一组答案。我们将 $mask$ 对应的数字选取方案加入答案即可。 相似题目： - [39. 组合总和 - 40. 组合总和 II - 77. 组合
     * 时间复杂度 O(2^9 · 9)，空间复杂度 O(k)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0216.Combination%20Sum%20III/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<List<Integer>> combinationSum3(int k, int n) {
                // 回溯依赖递归栈。 1 到 9 只有 2^9 个子集，可用长度为 9 的二进制掩码枚举。 若掩码中 1 的个数为 k 且对应数字之和为 n，则收集该子集。
                List<List<Integer>> ans = new ArrayList<>();
                for (int mask = 0; mask < 1 << 9; ++mask) {
                    if (Integer.bitCount(mask) == k) {
                        List<Integer> t = new ArrayList<>();
                        int s = 0;
                        for (int i = 0; i < 9; ++i) {
                            if ((mask >> i & 1) == 1) {
                                s += (i + 1);
                                t.add(i + 1);
                            }
                        }
                        if (s == n) {
                            ans.add(t);
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 位运算
     * 完整实现位于本题的 Java 文件。返回处 `return` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0201_0300/s0216_combination_sum_iii/Solution.java
     */
    public static class Method3 {
        @SuppressWarnings("java:S5413")
        public static class Solution {
            public List<List<Integer>> combinationSum3(int k, int n) {
                List<List<Integer>> res = new ArrayList<>();
                solve(k, n, new ArrayList<>(), res, 0, 1);
                return res;
            }

            private void solve(
                    int k, int target, List<Integer> temp, List<List<Integer>> res, int sum, int start) {
                if (sum == target && temp.size() == k) {
                    res.add(new ArrayList<>(temp));
                    return;
                }
                if (temp.size() >= k) {
                    return;
                }
                if (sum > target) {
                    return;
                }
                for (int i = start; i <= 9; i++) {
                    temp.add(i);
                    solve(k, target, temp, res, sum + i, i + 1);
                    temp.remove(temp.size() - 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(216, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":216,\"name\":\"combinationSum3\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,7],\"expected\":[[1,2,4]]},{\"inputs\":[3,9],\"expected\":[[1,2,6],[1,3,5],[2,3,4]]},{\"inputs\":[4,1],\"expected\":[]}]}";
}
