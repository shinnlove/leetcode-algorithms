package com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic;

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
 * LeetCode 1793 · 好子数组的最大分数 / Maximum Score of a Good Subarray · Hard
 * 06_栈与队列 / 02_单调栈与队列 · 全局 #1890
 * https://leetcode.cn/problems/maximum-score-of-a-good-subarray/
 * 单调栈、二分查找、二分查找 (Overwriting the Input)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1793.Maximum%20Score%20of%20a%20Good%20Subarray/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-of-a-good-subarray.md
 */
public class LT1793MaximumScoreOfAGoodSubarray {
    public int maximumScore(int[] nums, int k) {
        return new Method1.Solution().maximumScore(nums, k);
    }

    public int maximumScoreV2(int[] nums, int k) {
        return new Method2.Solution().maximumScore(nums, k);
    }

    public int maximumScoreV3(int[] nums, int k) {
        return new Method3.Solution().maximumScore(nums, k);
    }

    /**
     * 解法 1 · 单调栈
     * 好子数组必须覆盖下标 $k$，分数为长度乘区间最小值。 $n≤ 10^5$，不能枚举所有覆盖 $k$ 的区间。 改以每个位置作为最小值：单调栈求出左右第一个更小元，得到它能控制的最大区间；若该区间仍覆盖 $k$，则用 $v×width$ 更新答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1793.Maximum%20Score%20of%20a%20Good%20Subarray/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumScore(int[] nums, int k) {
                int n = nums.length;
                int[] left = new int[n];
                int[] right = new int[n];
                Arrays.fill(left, -1);
                Arrays.fill(right, n);
                Deque<Integer> stk = new ArrayDeque<>();
                for (int i = 0; i < n; ++i) {
                    int v = nums[i];
                    while (!stk.isEmpty() && nums[stk.peek()] >= v) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        left[i] = stk.peek();
                    }
                    stk.push(i);
                }
                stk.clear();
                for (int i = n - 1; i >= 0; --i) {
                    int v = nums[i];
                    while (!stk.isEmpty() && nums[stk.peek()] > v) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        right[i] = stk.peek();
                    }
                    stk.push(i);
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    if (left[i] + 1 <= k && k <= right[i] - 1) {
                        ans = Math.max(ans, nums[i] * (right[i] - left[i] - 1));
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 二分查找
     * For any subarray containing `k`, the minimum value decreases (or stays the same) as we expand outward from `k`. We can preprocess the array so that `arr[i]` represents the minimum value in the subarray from `i` to `k` (for left side) or from `k` to `i` (for right side). This creates sorted arrays on each side, allowing binary search to quickly find how far we can extend while maintaining at least a given minimum value.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-of-a-good-subarray.md
     */
    public static class Method2 {
        public static class Solution {
            public int maximumScore(int[] nums, int k) {
                int n = nums.length, res = 0;
                int[] arr = Arrays.copyOf(nums, n);
                Set<Integer> candidates = new HashSet<>();
                candidates.add(arr[k]);

                for (int i = k - 1; i >= 0; i--) {
                    arr[i] = Math.min(arr[i], arr[i + 1]);
                    candidates.add(arr[i]);
                }
                for (int i = k + 1; i < n; i++) {
                    arr[i] = Math.min(arr[i], arr[i - 1]);
                    candidates.add(arr[i]);
                }

                int[] leftArr = Arrays.copyOfRange(arr, 0, k + 1);
                int[] rightArr = Arrays.copyOfRange(arr, k, n);

                for (int minVal : candidates) {
                    int l = findLeft(leftArr, minVal);
                    int r = findRight(rightArr, minVal);
                    res = Math.max(res, minVal * (k - l + 1 + r));
                }
                return res;
            }

            private int findLeft(int[] arr, int target) {
                int lo = 0, hi = arr.length - 1;
                while (lo <= hi) {
                    int mid = (lo + hi) / 2;
                    if (arr[mid] < target) {
                        lo = mid + 1;
                    } else {
                        hi = mid - 1;
                    }
                }
                return lo;
            }

            private int findRight(int[] arr, int target) {
                int lo = 0, hi = arr.length - 1, pos = 0;
                while (lo <= hi) {
                    int mid = (lo + hi) / 2;
                    if (arr[mid] >= target) {
                        pos = mid;
                        lo = mid + 1;
                    } else {
                        hi = mid - 1;
                    }
                }
                return pos;
            }
        }
    }

    /**
     * 解法 3 · 二分查找 (Overwriting the Input)
     * This is a space-optimized version of the previous approach. Instead of creating a separate array, we modify the input array directly. The left portion becomes non-decreasing toward `k`, and the right portion becomes non-increasing from `k`. We can then binary search directly on the modified input array.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-score-of-a-good-subarray.md
     */
    public static class Method3 {
        public static class Solution {
            public int maximumScore(int[] nums, int k) {
                int n = nums.length, res = 0;

                for (int i = k - 1; i >= 0; i--) {
                    nums[i] = Math.min(nums[i], nums[i + 1]);
                }
                for (int i = k + 1; i < n; i++) {
                    nums[i] = Math.min(nums[i], nums[i - 1]);
                }

                Set<Integer> candidates = new TreeSet<>();
                for (int num : nums) {
                    candidates.add(num);
                }

                for (int minVal : candidates) {
                    int i = findLeft(nums, k, minVal);
                    int j = findRight(nums, k, minVal);
                    res = Math.max(res, minVal * (j - i + 1));
                }
                return res;
            }

            int findLeft(int[] nums, int k, int target) {
                int lo = 0, hi = k;
                while (lo <= hi) {
                    int mid = (lo + hi) / 2;
                    if (nums[mid] < target) {
                        lo = mid + 1;
                    } else {
                        hi = mid - 1;
                    }
                }
                return lo;
            }

            int findRight(int[] nums, int k, int target) {
                int lo = k, hi = nums.length - 1;
                while (lo <= hi) {
                    int mid = (lo + hi) / 2;
                    if (nums[mid] >= target) {
                        lo = mid + 1;
                    } else {
                        hi = mid - 1;
                    }
                }
                return hi;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1793, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1793,\"name\":\"maximumScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,3,7,4,5],3],\"expected\":15},{\"inputs\":[[5,5,4,5,4,1,1,1],0],\"expected\":20}]}";
}
