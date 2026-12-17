package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 209 · 长度最小的子数组 / Minimum Size Subarray Sum · Medium
 * 配套笔记  ../LT_0209_滑动窗口_长度最小的子数组.md
 * 正整数保证窗口和随扩展单调，求最短达标窗口。
 * 手算样例 1（参数列表 → 参考结果）  [7,[2,3,1,2,4,3]] → 2
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #60
 * https://leetcode.cn/problems/minimum-size-subarray-sum/
 * 前缀和 + 二分查找、双指针、滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0209.Minimum%20Size%20Subarray%20Sum/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-size-subarray-sum.md
 */
public class LT0209MinimumSizeSubarraySum {
    public int minSubArrayLen(int target, int[] nums) {
        return new Method1.Solution().minSubArrayLen(target, nums);
    }

    public int minSubArrayLenV2(int target, int[] nums) {
        return new Method2.Solution().minSubArrayLen(target, nums);
    }

    public int minSubArrayLenV3(int target, int[] nums) {
        return new Method3.Solution().minSubArrayLen(target, nums);
    }

    /**
     * 解法 1 · 前缀和 + 二分查找
     * 枚举全部子数组求和需 $O(n^2)$。元素均为正整数，前缀和单调递增，固定左端后最短右端可用二分定位。 为此先求前缀和 $s$，对每个 $s[i]$ 二分最小的 $j$ 使 $s[j] ≥ s[i]+target$，用 $j-i$ 更新最短长度。 我们先预处理出数组 $nums$ 的前缀和数组 $s$，其中 $s[i]$ 表示数组 $nums$ 前 $i$ 项元素之和。由于数组 $nums$ 中的元素都是正整数，因此数组 $s$ 也是单调递增的。另外，我们初始化答案 $ans = n + 1$，其中 $n$ 为数组 $nums$ 的长度。 接下来，我们遍历前缀和数组 $s$，对于其中的每个元素 $s[i]$，我们可以通过二分查找的方法找到满足 $s[j] ≥ s[i] + target$ 的最小下标 $j$，如果 $j ≤ n$，则说明存在满足条件的子数组，我们可以更新答案，即 $ans = min(ans, j - i)$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0209.Minimum%20Size%20Subarray%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minSubArrayLen(int target, int[] nums) {
                // 枚举全部子数组求和需 O(n^2)。元素均为正整数，前缀和单调递增，固定左端后最短右端可用二分定位。 为此先求前缀和 s，对每个 s[i] 二分最小的 j 使 s[j] \ge s[i]+target，用 j-i 更新最短长度。
                int n = nums.length;
                long[] s = new long[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + nums[i];
                }
                int ans = n + 1;
                for (int i = 0; i <= n; ++i) {
                    int j = search(s, s[i] + target);
                    if (j <= n) {
                        // 1. ans 是滚动维护的历史最小值。新候选 j - i 不能改进时保留原值。
                        ans = Math.min(ans, j - i);
                    }
                }
                return ans <= n ? ans : 0;
            }

            private int search(long[] nums, long x) {
                int l = 0, r = nums.length;
                while (l < r) {
                    // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  3 → 5 → 4 → 3。
                    int mid = (l + r) >> 1;
                    if (nums[mid] >= x) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * 前缀和加二分仍占用 $O(n)$ 空间，并多一个对数因子。正数保证窗口和随右端增大、随左端右移而减小。 为此用双指针维护当前和：右端纳入新元素，当和不少于 $target$ 时收缩左端并更新最短长度。 我们注意到，数组 $nums$ 中的元素均为正整数，我们可以考虑使用双指针来维护一个滑动窗口。 具体地，我们定义两个指针 $l$ 和 $r$ 分别表示滑动窗口的左边界和右边界，用一个变量 $s$ 代表滑动窗口中的元素和。 在每一步操作中，我们移动右指针 $r$，使得滑动窗口中加入一个元素，如果此时 $s ≥ target$，我们就更新最小长度 $ans = min(ans, r - l + 1$，并将左指针 $l$ 循环向右移动，直至有 $s < target$。 最后，如果最小长度 $ans$ 仍为初始值，我们就返回 $0$，否则返回 $ans$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0209.Minimum%20Size%20Subarray%20Sum/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minSubArrayLen(int target, int[] nums) {
                // 前缀和加二分仍占用 O(n) 空间，并多一个对数因子。正数保证窗口和随右端增大、随左端右移而减小。 为此用双指针维护当前和：右端纳入新元素，当和不少于 target 时收缩左端并更新最短长度。
                int l = 0, n = nums.length;
                long s = 0;
                int ans = n + 1;
                for (int r = 0; r < n; ++r) {
                    // 1. 本轮对 s 的贡献是 nums[r]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += nums[r];
                    while (s >= target) {
                        // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                        ans = Math.min(ans, r - l + 1);
                        s -= nums[l++];
                    }
                }
                return ans > n ? 0 : ans;
            }
        }
    }

    /**
     * 解法 3 · 滑动窗口
     * Since all elements are positive, we can use a sliding window approach. We expand the window by moving the right pointer to increase the sum. Once the sum meets or exceeds the target, we try to shrink the window from the left to find the minimum length. This works because removing elements from the left will only decrease the sum, and we want the smallest window that still satisfies the condition.
     * 时间: O(n) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-size-subarray-sum.md
     */
    public static class Method3 {
        public static class Solution {
            public int minSubArrayLen(int target, int[] nums) {
                int l = 0, total = 0;
                // 1. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;

                for (int r = 0; r < nums.length; r++) {
                    // 2. 本轮对 total 的贡献是 nums[r]。手推时保留累加前后的两个值，检查是否多算了一次。
                    total += nums[r];
                    while (total >= target) {
                        // 3. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                        res = Math.min(r - l + 1, res);
                        total -= nums[l];
                        // 4. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 2 → 3 → 4。
                        l++;
                    }
                }

                return res == Integer.MAX_VALUE ? 0 : res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(209, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":209,\"name\":\"minSubArrayLen\",\"systemdesign\":false,\"examples\":[{\"inputs\":[7,[2,3,1,2,4,3]],\"expected\":2},{\"inputs\":[4,[1,4,4]],\"expected\":1},{\"inputs\":[11,[1,1,1,1,1,1,1,1]],\"expected\":0},{\"inputs\":[15,[3,8,8]],\"expected\":2},{\"inputs\":[20,[7,8,7]],\"expected\":3},{\"inputs\":[13,[6,1,5]],\"expected\":0},{\"inputs\":[5,[1,8,6,7]],\"expected\":1},{\"inputs\":[15,[7,4,3,1,3]],\"expected\":4},{\"inputs\":[10,[6,6,5,5,7,5]],\"expected\":2},{\"inputs\":[10,[5,6,3,7,2]],\"expected\":2},{\"inputs\":[18,[1]],\"expected\":0},{\"inputs\":[1,[1,6,7,5,8,2]],\"expected\":1},{\"inputs\":[18,[6,2,6,6,7,7,5,3,2]],\"expected\":3},{\"inputs\":[9,[1,7,3,5,4,1,5,8,5]],\"expected\":2},{\"inputs\":[17,[2,5,5,7,3,6,6]],\"expected\":3},{\"inputs\":[14,[5,2,2,5,2,3,5]],\"expected\":4},{\"inputs\":[7,[1,3,7,8,3,1,3]],\"expected\":1},{\"inputs\":[4,[3,8]],\"expected\":1},{\"inputs\":[11,[1,2,1,5,2,4]],\"expected\":3},{\"inputs\":[6,[2,8,1,7,2,5,5]],\"expected\":1},{\"inputs\":[7,[5,7,3,5]],\"expected\":1},{\"inputs\":[19,[6,8,5,1,4,3,6,2,6]],\"expected\":3},{\"inputs\":[11,[1,8,7,4,1,3]],\"expected\":2},{\"inputs\":[3,[4,5,6,1]],\"expected\":1},{\"inputs\":[6,[6,7,2,3,4,4,4,7,7]],\"expected\":1},{\"inputs\":[14,[2,6,2,5,4,8]],\"expected\":3},{\"inputs\":[10,[8,2,8,5,1,2,8]],\"expected\":2},{\"inputs\":[5,[7,6,8,6,2]],\"expected\":1},{\"inputs\":[2,[7,3,5,6,5]],\"expected\":1},{\"inputs\":[14,[6,5,8,4]],\"expected\":3},{\"inputs\":[1,[3,8]],\"expected\":1},{\"inputs\":[18,[4,3,1,4,8,7,8,5,6]],\"expected\":3},{\"inputs\":[5,[3,3,1,2,8,5]],\"expected\":1},{\"inputs\":[12,[5,4,4,3,8]],\"expected\":3},{\"inputs\":[13,[2,8,3,4,7,3,1]],\"expected\":3}]}";
}
