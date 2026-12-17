package com.shinnlove.springall.algorithm.leetcode.backtracking_10.combinations;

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
 * LeetCode 2044 · 统计按位或能得到最大值的子集数目 / Count Number of Maximum Bitwise-OR Subsets · Medium
 * 配套笔记  ../LT_2044_回溯_统计按位或能得到最大值的子集数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,1]] → 2
 * 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
 * 10_回溯 / 01_排列组合与子集 · 全局 #1526
 * https://leetcode.cn/problems/count-number-of-maximum-bitwise-or-subsets/
 * DFS、二进制枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2044.Count%20Number%20of%20Maximum%20Bitwise-OR%20Subsets/README.md
 */
public class LT2044CountNumberOfMaximumBitwiseOrSubsets {
    public int countMaxOrSubsets(int[] nums) {
        return new Method1.Solution().countMaxOrSubsets(nums);
    }

    public int countMaxOrSubsetsV2(int[] nums) {
        return new Method2.Solution().countMaxOrSubsets(nums);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(0, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * $n ≤ 16$，子集至多 $2^{16}$。全体或即为最大或值 $mx$，只需统计或等于 $mx$ 的非空子集（空集或为 $0$，一般不是最大）。 DFS 对每个下标选或不选，到达末尾时比较当前或值。递归深度 $n$，无需额外存储全部掩码。
     * 时间复杂度 O(2^n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2044.Count%20Number%20of%20Maximum%20Bitwise-OR%20Subsets/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int mx;
            private int ans;
            private int[] nums;

            public int countMaxOrSubsets(int[] nums) {
                mx = 0;
                for (int x : nums) {
                    mx |= x;
                }
                this.nums = nums;
                dfs(0, 0);
                return ans;
            }

            private void dfs(int i, int t) {
                if (i == nums.length) {
                    if (t == mx) {
                        ++ans;
                    }
                    return;
                }
                dfs(i + 1, t);
                dfs(i + 1, t | nums[i]);
            }
        }
    }

    /**
     * 解法 2 · 二进制枚举
     * 方法一依赖递归。二进制枚举每个掩码，按位累或，同时维护当前最大与计数，可在一层循环内完成，且不必预先知道 $mx$。 代价是多一个 $n$ 的内层扫描，空间降为常数。
     * 时间复杂度 O(2^n n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2044.Count%20Number%20of%20Maximum%20Bitwise-OR%20Subsets/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int countMaxOrSubsets(int[] nums) {
                int n = nums.length;
                int ans = 0;
                int mx = 0;
                for (int mask = 1; mask < 1 << n; ++mask) {
                    int t = 0;
                    for (int i = 0; i < n; ++i) {
                        if (((mask >> i) & 1) == 1) {
                            t |= nums[i];
                        }
                    }
                    // 边界自测  令 mx 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (mx < t) {
                        mx = t;
                        ans = 1;
                    } else if (mx == t) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 优化前
     * 以 dfs(0, 0, nums, totalOr) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 递归到 $nums[i]$ 时，如果发现 $subsetOr$ 已经等于 $totalOr$，那么 $subsetOr$ 不可能再变大。所以下标在 $[i,n-1]$ 中的每个数无论是选还是不选，对应的子集 OR 值都等于 $totalOr$。这一共有 $2^{n-i}$ 种方案，直接加入答案，不继续递归。
     * 时间复杂度：O(2^n)，其中 n 是 nums 的长度。搜索树是一棵高为 O(n) 的满二叉树，有 O(2^n) 个节点，遍历这棵搜索树需要 O(2^n) 的时间。 空间复杂度：O(n)。递归需要 O(n) 的栈空间。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/263/c/2044.md
     */
    public static class Method3 {
        public static class Solution {
            public int countMaxOrSubsets(int[] nums) {
                int totalOr = 0;
                for (int x : nums) {
                    totalOr |= x;
                }

                dfs(0, 0, nums, totalOr);
                return ans;
            }

            private int ans = 0;

            private void dfs(int i, int subsetOr, int[] nums, int totalOr) {
                if (subsetOr == totalOr) {
                    ans += 1 << (nums.length - i);
                    return;
                }
                if (i == nums.length) {
                    return;
                }
                dfs(i + 1, subsetOr, nums, totalOr); // 不选 nums[i]
                dfs(i + 1, subsetOr | nums[i], nums, totalOr); // 选 nums[i]
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2044, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2044,\"name\":\"countMaxOrSubsets\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1]],\"expected\":2},{\"inputs\":[[2,2,2]],\"expected\":7},{\"inputs\":[[3,2,1,5]],\"expected\":6}]}";
}
