package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 2789 · 合并后数组中的最大元素 / Largest Element in an Array after Merge Operations · Medium
 * 配套笔记  ../LT_2789_贪心_合并后数组中的最大元素.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,3,7,9,3]] → 21
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1936
 * https://leetcode.cn/problems/largest-element-in-an-array-after-merge-operations/
 * 倒序合并、暴力思路
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2789.Largest%20Element%20in%20an%20Array%20after%20Merge%20Operations/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/355/b/README.md
 */
public class LT2789LargestElementInAnArrayAfterMergeOperations {
    public long maxArrayValue(int[] nums) {
        return new Method1.Solution().maxArrayValue(nums);
    }

    public long maxArrayValueV2(int[] nums) {
        return new Method2.Solution().maxArrayValue(nums);
    }

    /**
     * 解法 1 · 倒序合并
     * 仅当 $nums[i]≤ nums[i+1]$ 时才能把二者合成右侧之和，求操作后可能出现的最大元素。从左合并会过早用掉较小的数，挡住后面的连锁。 从右向左：若 $nums[i]≤ nums[i+1]$ 就原地累加到 $nums[i]$，相当于把右侧已经尽量大的段并进来。最后数组中的最大值即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2789.Largest%20Element%20in%20an%20Array%20after%20Merge%20Operations/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxArrayValue(int[] nums) {
                int n = nums.length;
                long ans = nums[n - 1], t = nums[n - 1];
                for (int i = n - 2; i >= 0; --i) {
                    if (nums[i] <= t) {
                        t += nums[i];
                    } else {
                        t = nums[i];
                    }
                    // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    ans = Math.max(ans, t);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 暴力思路
     * 从暴力枚举到一次遍历（Python/Java/C++/Go/JS/Rust） 从 $i$ 开始，只要 $nums[i-1] ≤ nums[i]$，就不断向左合并数字。 例如示例 1 从 $i=3$ 开始，可以一直合并到 $i=0$。 $$ [2,3,U+nderline{7},U+nderline{9},3]\rightarrow[2,U+nderline{3},U+nderline{16},3]\rightarrow[U+nderline{2},U+nderline{19},3]\rightarrow[21,3] $$ 枚举从 $i=0,1,2,…,n-1$ 开始向左合并，取合并后的最大值为答案。
     * 从右到左维护可归并的段和。时间 O(n)，保存标量 O(1)，若另存段数组则 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/355/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long maxArrayValue(int[] nums) {
                int n = nums.length;
                long sum = nums[n - 1];
                for (int i = n - 2; i >= 0; i--) {
                    // 样例 1 中，观察本行执行后 sum 的变化（节选）  9 → 16 → 19 → 21。
                    sum = nums[i] <= sum ? sum + nums[i] : nums[i];
                }
                return sum;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2789, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2789,\"name\":\"maxArrayValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,3,7,9,3]],\"expected\":21},{\"inputs\":[[5,3,3]],\"expected\":11}]}";
}
