package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 795 · 区间子数组个数 / Number of Subarrays with Bounded Maximum · Medium
 * 配套笔记  ../LT_0795_双指针_区间子数组个数.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,4,3],2,3] → 3
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1776
 * https://leetcode.cn/problems/number-of-subarrays-with-bounded-maximum/
 * 区间计数、单调栈 + 枚举元素计算贡献
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0795.Number%20of%20Subarrays%20with%20Bounded%20Maximum/README.md
 */
public class LT0795NumberOfSubarraysWithBoundedMaximum {
    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        return new Method1.Solution().numSubarrayBoundedMax(nums, left, right);
    }

    public int numSubarrayBoundedMaxV2(int[] nums, int left, int right) {
        return new Method2.Solution().numSubarrayBoundedMax(nums, left, right);
    }

    /**
     * 解法 1 · 区间计数
     * 统计最大值落在 $[left,right]$ 的子数组。 $n≤ 10^5$，枚举两端再求最大过慢。最大值 $≤ R$ 的子数组减去最大值 $≤ L-1$ 的，即所求。 $f(x)$ 扫一遍：当前值 $≤ x$ 则延长合法后缀，个数加其长度，否则清零。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0795.Number%20of%20Subarrays%20with%20Bounded%20Maximum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numSubarrayBoundedMax(int[] nums, int left, int right) {
                return f(nums, right) - f(nums, left - 1);
            }

            private int f(int[] nums, int x) {
                int cnt = 0, t = 0;
                for (int v : nums) {
                    t = v > x ? 0 : t + 1;
                    // 本轮对 cnt 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += t;
                }
                return cnt;
            }
        }
    }

    /**
     * 解法 2 · 单调栈 + 枚举元素计算贡献
     * 差分把「落在区间」拆开。也可枚举谁当最大值：用单调栈找左严格更大、右非严格更大，贡献 $(i-l)(r-i)$，仅当该值在 $[left,right]$ 内计入。 左右边界不对等是为了每个子数组只算一个最大元（相同时取最左）。
     * 时间复杂度 O(n)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0795.Number%20of%20Subarrays%20with%20Bounded%20Maximum/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int numSubarrayBoundedMax(int[] nums, int left, int right) {
                int n = nums.length;
                int[] l = new int[n];
                int[] r = new int[n];
                Arrays.fill(l, -1);
                Arrays.fill(r, n);
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    int v = nums[i];
                    while (!stk.isEmpty() && nums[stk.peek()] <= v) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        l[i] = stk.peek();
                    }
                    // 样例 1 中，观察本行执行后 stk 的变化（节选）  [0] → [1,0] → [2] → [3,2]。
                    stk.push(i);
                }
                stk.clear();
                for (int i = n - 1; i >= 0; --i) {
                    int v = nums[i];
                    while (!stk.isEmpty() && nums[stk.peek()] < v) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        r[i] = stk.peek();
                    }
                    stk.push(i);
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    if (left <= nums[i] && nums[i] <= right) {
                        ans += (i - l[i]) * (r[i] - i);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(795, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":795,\"name\":\"numSubarrayBoundedMax\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,4,3],2,3],\"expected\":3},{\"inputs\":[[2,9,2,5,6],2,8],\"expected\":7}]}";
}
