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
 * LeetCode 1574 · 删除最短的子数组使剩余数组有序 / Shortest Subarray to be Removed to Make Array Sorted · Medium
 * 配套笔记  ../LT_1574_双指针_删除最短的子数组使剩余数组有序.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,10,4,2,3,5]] → 3
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #697
 * https://leetcode.cn/problems/shortest-subarray-to-be-removed-to-make-array-sorted/
 * 双指针 + 二分查找、双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1574.Shortest%20Subarray%20to%20be%20Removed%20to%20Make%20Array%20Sorted/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1574.%20Shortest%20Subarray%20to%20be%20Removed%20to%20Make%20Array%20Sorted
 */
public class LT1574ShortestSubarrayToBeRemovedToMakeArraySorted {
    public int findLengthOfShortestSubarray(int[] arr) {
        return new Method1.Solution().findLengthOfShortestSubarray(arr);
    }

    public int findLengthOfShortestSubarrayV2(int[] arr) {
        return new Method2.Solution().findLengthOfShortestSubarray(arr);
    }

    public int findLengthOfShortestSubarrayV3(int[] arr) {
        return new Method3.Solution().findLengthOfShortestSubarray(arr);
    }

    /**
     * 解法 1 · 双指针 + 二分查找
     * 删除一段连续子数组后使剩余部分非递减，求最短删除长度。 $n≤ 10^5$，不能枚举删除区间。剩余数组只能是「一段前缀加一段后缀」，且前缀的末元不超过后缀的首元。 先找出最长非递减前缀 $[0,i]$ 与后缀 $[j,n)$。整段有序则答案为 $0$；否则至少可删掉整段后缀或整段前缀。再枚举前缀右端 $l$，在后缀中二分第一个 $≥ arr[l]$ 的位置 $r$，删除 $(l,r)$ 并取最短。 我们先找出数组的最长非递减前缀和最长非递减后缀，分别记为 $nums[0..i]$ 和 $nums[j..n-1]$。 如果 $i ≥ j$，说明数组本身就是非递减的，返回 $0$。 否则，我们可以选择删除右侧后缀，也可以选择删除左侧前缀，因此初始时答案为 $min(n - i - 1, j)$。
     * 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1574.Shortest%20Subarray%20to%20be%20Removed%20to%20Make%20Array%20Sorted/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findLengthOfShortestSubarray(int[] arr) {
                // 删除一段连续子数组后使剩余部分非递减，求最短删除长度。 n\le 10^5，不能枚举删除区间。剩余数组只能是「一段前缀加一段后缀」，且前缀的末元不超过后缀的首元。 先找出最长非递减前缀 [0,i] 与后缀 [j,n)。整段有序则答案为 0；否则至少可删掉整段后缀或整段前缀。再枚举前缀右端 l，在后缀中二分第一个 \ge arr[l] 的位置 r，删除 (l,r) 并取最短。
                int n = arr.length;
                int i = 0, j = n - 1;
                while (i + 1 < n && arr[i] <= arr[i + 1]) {
                    ++i;
                }
                while (j - 1 >= 0 && arr[j - 1] <= arr[j]) {
                    --j;
                }
                if (i >= j) {
                    return 0;
                }
                int ans = Math.min(n - i - 1, j);
                for (int l = 0; l <= i; ++l) {
                    int r = search(arr, arr[l], j);
                    // 1. ans 是滚动维护的历史最小值。新候选 r - l - 1 不能改进时保留原值。
                    ans = Math.min(ans, r - l - 1);
                }
                return ans;
            }

            private int search(int[] arr, int x, int left) {
                int right = arr.length;
                while (left < right) {
                    // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  6 → 5 → 6 → 5。
                    int mid = (left + right) >> 1;
                    if (arr[mid] >= x) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * 方法一对每个 $l$ 单独二分，多出 $log n$ 因子。前缀与后缀都有序，随着 $l$ 增大，对应的 $r$ 只增不减，右指针单调右移即可，总时间降为线性。 与方法一类似，我们先找出数组的最长非递减前缀和最长非递减后缀，分别记为 $nums[0..i]$ 和 $nums[j..n-1]$。 如果 $i ≥ j$，说明数组本身就是非递减的，返回 $0$。 否则，我们可以选择删除右侧后缀，也可以选择删除左侧前缀，因此初始时答案为 $min(n - i - 1, j)$。 接下来，我们枚举左侧前缀的最右端点 $l$，对于每个 $l$，我们直接利用双指针找到第一个大于等于 $nums[l]$ 的位置，记为 $r$，此时我们可以删除 $nums[l+1..r-1]$，并且更新答案 $ans = min(ans, r - l - 1)$。继续枚举 $l$，最终得到答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1574.Shortest%20Subarray%20to%20be%20Removed%20to%20Make%20Array%20Sorted/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int findLengthOfShortestSubarray(int[] arr) {
                // 方法一对每个 l 单独二分，多出 \log n 因子。前缀与后缀都有序，随着 l 增大，对应的 r 只增不减，右指针单调右移即可，总时间降为线性。
                int n = arr.length;
                int i = 0, j = n - 1;
                while (i + 1 < n && arr[i] <= arr[i + 1]) {
                    ++i;
                }
                while (j - 1 >= 0 && arr[j - 1] <= arr[j]) {
                    --j;
                }
                if (i >= j) {
                    return 0;
                }
                int ans = Math.min(n - i - 1, j);
                for (int l = 0, r = j; l <= i; ++l) {
                    while (r < n && arr[r] < arr[l]) {
                        ++r;
                    }
                    // ans 是滚动维护的历史最小值。新候选 r - l - 1 不能改进时保留原值。
                    ans = Math.min(ans, r - l - 1);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 前缀和
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1574.%20Shortest%20Subarray%20to%20be%20Removed%20to%20Make%20Array%20Sorted
     */
    public static class Method3 {
        public static class Solution {
          public int findLengthOfShortestSubarray(int[] arr) {
            final int n = arr.length;
            int l = 0;
            int r = n - 1;

            // arr[0..l] is non-decreasing prefix.
            while (l < n - 1 && arr[l + 1] >= arr[l])
              ++l;
            // arr[r..n - 1] is non-decreasing suffix.
            while (r > 0 && arr[r - 1] <= arr[r])
              --r;
            // Remove arr[l + 1..n - 1] or arr[0..r - 1]
            int ans = Math.min(n - 1 - l, r);

            // Since arr[0..l] and arr[r..n - 1] are non-decreasing, we place pointers
            // at the rightmost indices, l and n - 1, and greedily shrink them toward
            // the leftmost indices, 0 and r, respectively. By removing arr[i + 1..j],
            // we ensure that `arr` becomes non-decreasing.
            int i = l;
            int j = n - 1;
            while (i >= 0 && j >= r && j > i) {
              if (arr[i] <= arr[j])
                --j;
              else
                --i;
              // ans 是滚动维护的历史最小值。新候选 j - i 不能改进时保留原值。
              ans = Math.min(ans, j - i);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1574, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1574,\"name\":\"findLengthOfShortestSubarray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,10,4,2,3,5]],\"expected\":3},{\"inputs\":[[5,4,3,2,1]],\"expected\":4},{\"inputs\":[[1,2,3]],\"expected\":0}]}";
}
