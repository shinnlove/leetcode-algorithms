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
 * LeetCode 368 · 最大整除子集 / Largest Divisible Subset · Medium
 * 配套笔记  ../LT_0368_动态规划_最大整除子集.md
 * 可连接条件由小于变为整除，并记录前驱恢复集合。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → [1,2]
 * 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
 * 11_动态规划 / 03_子序列与字符串 · 全局 #423
 * https://leetcode.cn/problems/largest-divisible-subset/
 * 排序 + 动态规划、动态规划 (自顶向下)、动态规划 (自顶向下) 空间压缩
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0368.Largest%20Divisible%20Subset/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-divisible-subset.md
 */
public class LT0368LargestDivisibleSubset {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        return new Method1.Solution().largestDivisibleSubset(nums);
    }

    public List<Integer> largestDivisibleSubsetV2(int[] nums) {
        return new Method2.Solution().largestDivisibleSubset(nums);
    }

    public List<Integer> largestDivisibleSubsetV3(int[] nums) {
        return new Method3.Solution().largestDivisibleSubset(nums);
    }

    /**
     * 解法 1 · 排序 + 动态规划
     * 最大子集须任意两数互相整除。无序时整除关系不构成链。排序后只需看较大数是否整除较小数，转移与 LIS 相同。 $f[i]$ 为以 $nums[i]$ 为最大元的最长整除子集。 $nums[i]\% nums[j]=0$ 则可接 $f[j]+1$。记下最大 $f$ 的下标，再倒序按长度递减还原元素。 我们先对数组进行排序，这样可以保证对于任意的 $i \lt j$，如果 $nums[i]$ 可以整除 $nums[j]$，那么 $nums[i]$ 一定在 $nums[j]$ 的左边。 接下来，我们定义 $f[i]$ 表示以 $nums[i]$ 为最大元素的最大整除子集的大小，初始时 $f[i]=1$。 对于每一个 $i$，我们从左往右枚举 $j$，如果 $nums[i]$ 可以被 $nums[j]$ 整除，那么 $f[i]$ 可以从 $f[j]$ 转移而来，我们更新 $f[i]=max(f[i], f[j]+1)$。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0368.Largest%20Divisible%20Subset/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> largestDivisibleSubset(int[] nums) {
                // 最大子集须任意两数互相整除。无序时整除关系不构成链。排序后只需看较大数是否整除较小数，转移与 LIS 相同。 f[i] 为以 nums[i] 为最大元的最长整除子集。 nums[i]\% nums[j]=0 则可接 f[j]+1。记下最大 f 的下标，再倒序按长度递减还原元素。
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int n = nums.length;
                int[] f = new int[n];
                Arrays.fill(f, 1);
                int k = 0;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        if (nums[i] % nums[j] == 0) {
                            // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                            f[i] = Math.max(f[i], f[j] + 1);
                        }
                    }
                    if (f[k] < f[i]) {
                        k = i;
                    }
                }
                int m = f[k];
                List<Integer> ans = new ArrayList<>();
                for (int i = k; m > 0; --i) {
                    if (nums[k] % nums[i] == 0 && f[i] == m) {
                        // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  [2] → [2,1]。
                        ans.add(nums[i]);
                        k = i;
                        --m;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 动态规划 (自顶向下)
     * 以 dfs(0, -1, nums) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * A divisible subset has a special property: if we sort the numbers, then for any pair in the subset, the larger number must be divisible by the smaller one. This means if we sort the array and pick elements in order, we only need to check divisibility with the most recently picked element. We can use recursion with memoization to try including or skipping each number.
     * 时间: O(n ^ 2) 空间: O(n ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-divisible-subset.md
     */
    public static class Method2 {
        public static class Solution {
            private List<Integer>[][] cache;

            public List<Integer> largestDivisibleSubset(int[] nums) {
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int n = nums.length;
                cache = new ArrayList[n][n + 1];
                return dfs(0, -1, nums);
            }

            private List<Integer> dfs(int i, int prevIndex, int[] nums) {
                if (i == nums.length) return new ArrayList<>();
                if (cache[i][prevIndex + 1] != null) return cache[i][prevIndex + 1];

                List<Integer> res = dfs(i + 1, prevIndex, nums);

                if (prevIndex == -1 || nums[i] % nums[prevIndex] == 0) {
                    List<Integer> tmp = new ArrayList<>();
                    tmp.add(nums[i]);
                    tmp.addAll(dfs(i + 1, i, nums));
                    if (tmp.size() > res.size()) res = tmp;
                }

                cache[i][prevIndex + 1] = res;
                return res;
            }
        }
    }

    /**
     * 解法 3 · 动态规划 (自顶向下) 空间压缩
     * We can simplify the state by observing that we only need to track the starting index, not the previous index. For each starting position, we find the longest divisible subset that begins there. When building the subset from index `i`, we look at all later indices `j` where `nums[j]` is divisible by `nums[i]` and take the best result.
     * 时间: O(n ^ 2) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-divisible-subset.md
     */
    public static class Method3 {
        public static class Solution {
            private List<Integer>[] cache;

            public List<Integer> largestDivisibleSubset(int[] nums) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int n = nums.length;
                cache = new ArrayList[n];

                List<Integer> res = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    List<Integer> tmp = dfs(i, nums);
                    if (tmp.size() > res.size()) {
                        res = tmp;
                    }
                }
                return res;
            }

            private List<Integer> dfs(int i, int[] nums) {
                if (cache[i] != null) return cache[i];

                List<Integer> res = new ArrayList<>();
                res.add(nums[i]);
                // 2. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j < nums.length; j++) {
                    if (nums[j] % nums[i] == 0) {
                        List<Integer> tmp = new ArrayList<>();
                        tmp.add(nums[i]);
                        tmp.addAll(dfs(j, nums));

                        if (tmp.size() > res.size()) {
                            res = tmp;
                        }
                    }
                }
                return cache[i] = res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(368, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":368,\"name\":\"largestDivisibleSubset\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":[1,2]},{\"inputs\":[[1,2,4,8]],\"expected\":[1,2,4,8]}]}";
}
