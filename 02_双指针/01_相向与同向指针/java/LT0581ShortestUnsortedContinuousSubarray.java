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
 * LeetCode 581 · 最短无序连续子数组 / Shortest Unsorted Continuous Subarray · Medium
 * 配套笔记  ../LT_0581_双指针_最短无序连续子数组.md
 * 找必须排序的最小边界。
 * 手算样例 1（参数列表 → 参考结果）  [[2,6,4,8,10,9,15]] → 5
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #304
 * https://leetcode.cn/problems/shortest-unsorted-continuous-subarray/
 * 排序、维护左侧最大值和右侧最小值
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0581.Shortest%20Unsorted%20Continuous%20Subarray/README.md
 */
public class LT0581ShortestUnsortedContinuousSubarray {
    public int findUnsortedSubarray(int[] nums) {
        return new Method1.Solution().findUnsortedSubarray(nums);
    }

    public int findUnsortedSubarrayV2(int[] nums) {
        return new Method2.Solution().findUnsortedSubarray(nums);
    }

    /**
     * 解法 1 · 排序
     * 最短无序子数组排序后应使整个数组有序。把数组排序再与原数组比较，两端第一个不同的位置就是要排序的区间。 $n ≤ 10^4$，排序可以接受。若两端从未错位则数组已有序，长度为 $0$。 我们可以先对数组进行排序，然后比较排序后的数组和原数组，找到最左边和最右边不相等的位置，它们之间的长度就是我们要找的最短无序连续子数组的长度。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0581.Shortest%20Unsorted%20Continuous%20Subarray/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findUnsortedSubarray(int[] nums) {
                // 最短无序子数组排序后应使整个数组有序。把数组排序再与原数组比较，两端第一个不同的位置就是要排序的区间。 n \le 10^4，排序可以接受。若两端从未错位则数组已有序，长度为 0。
                int[] arr = nums.clone();
                // 先把 arr 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(arr);
                int l = 0, r = arr.length - 1;
                while (l <= r && nums[l] == arr[l]) {
                    l++;
                }
                while (l <= r && nums[r] == arr[r]) {
                    r--;
                }
                return r - l + 1;
            }
        }
    }

    /**
     * 解法 2 · 维护左侧最大值和右侧最小值
     * 排序多花了对数因子。从左扫，一旦当前值小于左侧最大值，它就必须落入待排序区间，右端点持续更新；从右扫则用右侧最小值更新左端点。 两端初值为 $-1$，若右端从未更新则返回 $0$。线性两遍，空间常数。 我们可以从左到右遍历数组，维护一个最大值 $mx$，如果当前值小于 $mx$，说明当前值不在正确的位置上，我们更新右边界 $r$ 为当前位置。同理，我们可以从右到左遍历数组，维护一个最小值 $mi$，如果当前值大于 $mi$，说明当前值不在正确的位置上，我们更新左边界 $l$ 为当前位置。在初始化时，我们将 $l$ 和 $r$ 都初始化为 $-1$，如果 $l$ 和 $r$ 都没有被更新，说明数组已经有序，返回 $0$，否则返回 $r - l + 1$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0581.Shortest%20Unsorted%20Continuous%20Subarray/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int findUnsortedSubarray(int[] nums) {
                // 排序多花了对数因子。从左扫，一旦当前值小于左侧最大值，它就必须落入待排序区间，右端点持续更新；从右扫则用右侧最小值更新左端点。 两端初值为 -1，若右端从未更新则返回 0。线性两遍，空间常数。
                final int inf = 1 << 30;
                int n = nums.length;
                int l = -1, r = -1;
                int mi = inf, mx = -inf;
                for (int i = 0; i < n; ++i) {
                    // 1. 边界自测  令 mx 恰好等于 nums[i]，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (mx > nums[i]) {
                        r = i;
                    } else {
                        // 2. 样例 1 中，观察本行执行后 mx 的变化（节选）  2 → 6 → 8 → 10。
                        mx = nums[i];
                    }
                    if (mi < nums[n - i - 1]) {
                        l = n - i - 1;
                    } else {
                        mi = nums[n - i - 1];
                    }
                }
                return r == -1 ? 0 : r - l + 1;
            }
        }
    }


    /**
     * 解法 3 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/581.%20Shortest%20Unsorted%20Continuous%20Subarray
     */
    public static class Method3 {
        public static class Solution {
          public int findUnsortedSubarray(int[] nums) {
            final int n = nums.length;
            // 1. 给 mn 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int mn = Integer.MAX_VALUE;
            int mx = Integer.MIN_VALUE;
            boolean meetDecrease = false;
            boolean meetIncrease = false;

            for (int i = 1; i < n; ++i) {
              if (nums[i] < nums[i - 1])
                meetDecrease = true;
              if (meetDecrease)
                // 2. mn 是滚动维护的历史最小值。新候选 nums[i] 不能改进时保留原值。
                mn = Math.min(mn, nums[i]);
            }

            for (int i = n - 2; i >= 0; --i) {
              if (nums[i] > nums[i + 1])
                meetIncrease = true;
              if (meetIncrease)
                // 3. mx 是滚动维护的历史最大值。新候选 nums[i] 不能改进时保留原值。
                mx = Math.max(mx, nums[i]);
            }

            int l = 0;
            for (l = 0; l < n; ++l)
              if (nums[l] > mn)
                break;

            int r = 0;
            for (r = n - 1; r >= 0; --r)
              if (nums[r] < mx)
                break;

            return l > r ? 0 : r - l + 1;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(581, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":581,\"name\":\"findUnsortedSubarray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,6,4,8,10,9,15]],\"expected\":5},{\"inputs\":[[1,2,3,4]],\"expected\":0},{\"inputs\":[[1]],\"expected\":0}]}";
}
