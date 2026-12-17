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
 * 配套笔记  ../LT_1793_栈与队列_好子数组的最大分数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,3,7,4,5],3] → 15
 * 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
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
                    // 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
                    while (!stk.isEmpty() && nums[stk.peek()] >= v) {
                        stk.pop();
                    }
                    if (!stk.isEmpty()) {
                        left[i] = stk.peek();
                    }
                    // 2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [0] → [1,0] → [2,0] → [3,2,0]。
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
                        // 3. ans 是滚动维护的历史最大值。新候选 nums[i] * (right[i] - left[i] - 1) 不能改进时保留原值。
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
                    // 1. 样例 1 中，观察本行执行后 candidates 的变化（节选）  [3,7] → [3,7] → [1,3,7]。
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
                    // 2. res 是滚动维护的历史最大值。新候选 minVal * (k - l + 1 + r) 不能改进时保留原值。
                    res = Math.max(res, minVal * (k - l + 1 + r));
                }
                return res;
            }

            private int findLeft(int[] arr, int target) {
                // 3. hi 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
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
                    // 1. 样例 1 中，观察本行执行后 candidates 的变化（节选）  [1] → [1,3] → [1,3] → [1,3,7]。
                    candidates.add(num);
                }

                for (int minVal : candidates) {
                    int i = findLeft(nums, k, minVal);
                    int j = findRight(nums, k, minVal);
                    // 2. res 是滚动维护的历史最大值。新候选 minVal * (j - i + 1) 不能改进时保留原值。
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
                // 3. hi 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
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
