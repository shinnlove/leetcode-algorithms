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
 * LeetCode 967 · 连续差相同的数字 / Numbers With Same Consecutive Differences · Medium
 * 配套笔记  ../LT_0967_回溯_连续差相同的数字.md
 * 手算样例 1（参数列表 → 参考结果）  [3,7] → [181,292,707,818,929]
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1422
 * https://leetcode.cn/problems/numbers-with-same-consecutive-differences/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0967.Numbers%20With%20Same%20Consecutive%20Differences/README.md
 */
public class LT0967NumbersWithSameConsecutiveDifferences {
    public int[] numsSameConsecDiff(int n, int k) {
        return new Method1.Solution().numsSameConsecDiff(n, k);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 构造 $n$ 位整数，相邻数位差的绝对值为 $k$。 $n≤ 9$，从最高位 $1..9$ 出发 DFS，下一位为 $last\pm k$（落在 $0..9$ 内）； $k=0$ 时只走一次以免重复。达到 $n$ 位后收入答案。
     * 时间复杂度 O(n 2^n／\Sigma／)，空间复杂度 O(2^n)。其中 ／\Sigma／ 表示数字集合，本题中 ／\Sigma／ = 9。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0967.Numbers%20With%20Same%20Consecutive%20Differences/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer> ans = new ArrayList<>();
            private int boundary;
            private int k;

            public int[] numsSameConsecDiff(int n, int k) {
                this.k = k;
                boundary = (int) Math.pow(10, n - 1);
                for (int i = 1; i < 10; ++i) {
                    dfs(i);
                }
                return ans.stream().mapToInt(i -> i).toArray();
            }

            private void dfs(int x) {
                if (x >= boundary) {
                    ans.add(x);
                    return;
                }
                // 样例 1 中，观察本行执行后 last 的变化（节选）  1 → 8 → 2 → 9。
                int last = x % 10;
                if (last + k < 10) {
                    dfs(x * 10 + last + k);
                }
                if (k != 0 && last - k >= 0) {
                    dfs(x * 10 + last - k);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(967, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":967,\"name\":\"numsSameConsecDiff\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,7],\"expected\":[181,292,707,818,929]},{\"inputs\":[2,1],\"expected\":[10,12,21,23,32,34,43,45,54,56,65,67,76,78,87,89,98]},{\"inputs\":[2,0],\"expected\":[11,22,33,44,55,66,77,88,99]},{\"inputs\":[2,2],\"expected\":[13,20,24,31,35,42,46,53,57,64,68,75,79,86,97]}]}";
}
