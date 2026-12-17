package com.shinnlove.springall.algorithm.leetcode.dp_11.sequence;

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
 * LeetCode 300 · 最长递增子序列 / Longest Increasing Subsequence · Medium
 * 配套笔记  ../LT_0300_动态规划_最长递增子序列.md
 * 手算样例 1（参数列表 → 参考结果）  [[10,9,2,5,3,7,101,18]] → 4
 * 自测  子序列可以跳过元素，但必须严格递增。[2,2,2] 的答案只有 1。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #33
 * https://leetcode.cn/problems/longest-increasing-subsequence/
 * 贪心维护最小末尾 + 二分、按结尾位置做二次动态规划、离散化 + 树状数组
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence.md
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0300.Longest%20Increasing%20Subsequence/README.md
 */
public class LT0300LongestIncreasingSubsequence {
    public int lengthOfLIS(int[] nums) {
        return new Method1.Solution().lengthOfLIS(nums);
    }

    public int lengthOfLISV2(int[] nums) {
        return new Method2.Solution().lengthOfLIS(nums);
    }

    public int lengthOfLISV3(int[] nums) {
        return new Method3.Solution().lengthOfLIS(nums);
    }

    /**
     * 解法 1 · 贪心维护最小末尾 + 二分
     * We maintain an array `dp` where `dp[i]` is the smallest ending element of all increasing subsequences of length `i + 1`. This array stays sorted. For each new element, if it's larger than the last element in `dp`, it extends the longest subsequence. Otherwise, we use binary search to find the position where it can replace an element, keeping the array optimal for future extensions.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-increasing-subsequence.md
     */
    public static class Method1 {
        public static class Solution {
            public int lengthOfLIS(int[] nums) {
                List<Integer> dp = new ArrayList<>();
                dp.add(nums[0]);

                int LIS = 1;
                for (int i = 1; i < nums.length; i++) {
                    if (dp.get(dp.size() - 1) < nums[i]) {
                        dp.add(nums[i]);
                        LIS++;
                        continue;
                    }

                    // 样例 1 中，观察本行执行后 idx 的变化（节选）  -1 → -1 → -2 → -4。
                    int idx = Collections.binarySearch(dp, nums[i]);
                    if (idx < 0) idx = -idx - 1;
                    dp.set(idx, nums[i]);
                }

                return LIS;
            }
        }
    }

    /**
     * 解法 2 · 按结尾位置做二次动态规划
     * 子序列须保持相对顺序且严格递增。若枚举全部子序列，长度为 $n$ 时状态过多； $n ≤ 2500$，故可接受按结尾位置转移。 以 $nums[i]$ 结尾的最长递增子序列，只依赖于左侧更小的元素。为此定义 $f[i]$ 为该长度，枚举 $j < i$ 且 $nums[j] < nums[i]$，取 $f[j]+1$ 的最大值。每个位置独立成段时长度为 $1$，最终答案为 $max f$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0300.Longest%20Increasing%20Subsequence/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int lengthOfLIS(int[] nums) {
                int n = nums.length;
                int[] f = new int[n];
                Arrays.fill(f, 1);
                int ans = 1;
                for (int i = 1; i < n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        if (nums[j] < nums[i]) {
                            // 1. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i] = Math.max(f[i], f[j] + 1);
                        }
                    }
                    // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, f[i]);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 离散化 + 树状数组
     * 方法一查询「左侧小于 $x$ 的最大 $f[j]$」需线性扫描，整体为 $O(n^2)$。将数值离散化后，该查询变为秩上的前缀最大值，树状数组可在 $O(log n)$ 内维护。 按原序遍历每个 $x$：先查询小于 $x$ 的前缀最大长度再写回 $x$ 处，保证只用到左侧信息。因此时间降至 $O(n log n)$，转移语义与方法一相同。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0300.Longest%20Increasing%20Subsequence/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int lengthOfLIS(int[] nums) {
                int[] s = nums.clone();
                // 1. 直接重排 s 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(s);
                int m = 0;
                int n = s.length;
                for (int i = 0; i < n; ++i) {
                    if (i == 0 || s[i] != s[i - 1]) {
                        s[m++] = s[i];
                    }
                }
                BinaryIndexedTree tree = new BinaryIndexedTree(m);
                for (int x : nums) {
                    x = search(s, x, m);
                    int t = tree.query(x - 1) + 1;
                    tree.update(x, t);
                }
                return tree.query(m);
            }

            private int search(int[] nums, int x, int r) {
                int l = 0;
                while (l < r) {
                    // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  4 → 6 → 5 → 4。
                    int mid = (l + r) >> 1;
                    if (nums[mid] >= x) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l + 1;
            }
        }

        public static class BinaryIndexedTree {
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                c = new int[n + 1];
            }

            public void update(int x, int v) {
                while (x <= n) {
                    c[x] = Math.max(c[x], v);
                    x += x & -x;
                }
            }

            public int query(int x) {
                int mx = 0;
                while (x > 0) {
                    // 3. mx 是滚动维护的历史最大值。新候选 c[x] 不能改进时保留原值。
                    mx = Math.max(mx, c[x]);
                    x -= x & -x;
                }
                return mx;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(300, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":300,\"name\":\"lengthOfLIS\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,9,2,5,3,7,101,18]],\"expected\":4},{\"inputs\":[[0,1,0,3,2,3]],\"expected\":4},{\"inputs\":[[7,7,7,7,7,7,7]],\"expected\":1},{\"inputs\":[[5,-5,-5]],\"expected\":1},{\"inputs\":[[-5,-1,3]],\"expected\":3},{\"inputs\":[[5,-3,2]],\"expected\":2},{\"inputs\":[[0,0,-1,-5]],\"expected\":1},{\"inputs\":[[3,-3,3,4,-1]],\"expected\":3},{\"inputs\":[[5,-5,1,4,-3,1]],\"expected\":3},{\"inputs\":[[4,-1,-3,-3,0]],\"expected\":2},{\"inputs\":[[-1]],\"expected\":1},{\"inputs\":[[5,-5,5,1,3,4]],\"expected\":4},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0]],\"expected\":3},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5]],\"expected\":4},{\"inputs\":[[2,-4,1,0,-4,-4,3]],\"expected\":3},{\"inputs\":[[3,-5,-2,3,-4,0,2]],\"expected\":4},{\"inputs\":[[3,3,5,2,2,-5,-2]],\"expected\":2},{\"inputs\":[[-3,5]],\"expected\":2},{\"inputs\":[[5,1,-2,5,-1,-1]],\"expected\":2},{\"inputs\":[[1,5,5,2,-4,1,-3]],\"expected\":2},{\"inputs\":[[1,4,5,5]],\"expected\":3},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1]],\"expected\":2},{\"inputs\":[[1,3,4,4,-1,2]],\"expected\":3},{\"inputs\":[[4,0,0,3]],\"expected\":2},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3]],\"expected\":3},{\"inputs\":[[-2,4,3,-2,1,4]],\"expected\":3},{\"inputs\":[[1,0,-3,-4,1,-5,2]],\"expected\":3},{\"inputs\":[[3,-4,5,-5,5]],\"expected\":2},{\"inputs\":[[-1,-4,-4,-5,3]],\"expected\":2},{\"inputs\":[[-3,1,1,0]],\"expected\":2},{\"inputs\":[[4,0]],\"expected\":1},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3]],\"expected\":3},{\"inputs\":[[-3,5,-5,-5,-4,5]],\"expected\":3},{\"inputs\":[[-4,2,1,-2,4]],\"expected\":3},{\"inputs\":[[1,1,0,3,3,4,-5]],\"expected\":3}]}";
}
