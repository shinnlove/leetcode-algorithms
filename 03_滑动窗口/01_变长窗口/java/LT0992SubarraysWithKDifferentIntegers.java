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
 * LeetCode 992 · K 个不同整数的子数组 / Subarrays with K Different Integers · Hard
 * 03_滑动窗口 / 01_变长窗口 · 全局 #391
 * https://leetcode.cn/problems/subarrays-with-k-different-integers/
 * 双指针、滑动窗口、滑动窗口 (单次扫描) - I
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0992.Subarrays%20with%20K%20Different%20Integers/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-with-k-different-integers.md
 */
public class LT0992SubarraysWithKDifferentIntegers {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return new Method1.Solution().subarraysWithKDistinct(nums, k);
    }

    public int subarraysWithKDistinctV2(int[] nums, int k) {
        return new Method2.Solution().subarraysWithKDistinct(nums, k);
    }

    public int subarraysWithKDistinctV3(int[] nums, int k) {
        return new Method3.Solution().subarraysWithKDistinct(nums, k);
    }

    /**
     * 解法 1 · 双指针
     * 恰含 $k$ 种整数的子数组个数。 $n≤ 2× 10^4$，不能枚举。种类数随窗口单调，于是“至多 $k$ 种”可用滑动窗口。恰为 $k$ 种等于“至多 $k$ 种的最左端”减去“至多 $k-1$ 种的最左端”，对每个右端点求和。 我们遍历数组 $nums$，对于每个 $i$，我们需要找到最小的 $j_1$，使得 $nums[j_1], nums[j_1 + 1], \dots, nums[i]$ 中不同的整数个数小于等于 $k$，以及最小的 $j_2$，使得 $nums[j_2], nums[j_2 + 1], \dots, nums[i]$ 中不同的整数个数小于等于 $k-1$。那么 $j_2 - j_1$ 就是以 $i$ 结尾的满足条件的子数组的个数。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0992.Subarrays%20with%20K%20Different%20Integers/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int subarraysWithKDistinct(int[] nums, int k) {
                // 恰含 k 种整数的子数组个数。 n\le 2\times 10^4，不能枚举。种类数随窗口单调，于是“至多 k 种”可用滑动窗口。恰为 k 种等于“至多 k 种的最左端”减去“至多 k-1 种的最左端”，对每个右端点求和。
                int[] left = f(nums, k);
                int[] right = f(nums, k - 1);
                int ans = 0;
                for (int i = 0; i < nums.length; ++i) {
                    ans += right[i] - left[i];
                }
                return ans;
            }

            private int[] f(int[] nums, int k) {
                int n = nums.length;
                int[] cnt = new int[n + 1];
                int[] pos = new int[n];
                int s = 0;
                for (int i = 0, j = 0; i < n; ++i) {
                    if (++cnt[nums[i]] == 1) {
                        ++s;
                    }
                    for (; s > k; ++j) {
                        if (--cnt[nums[j]] == 0) {
                            --s;
                        }
                    }
                    pos[i] = j;
                }
                return pos;
            }
        }
    }

    /**
     * 解法 2 · 滑动窗口
     * Counting subarrays with exactly `k` distinct values is tricky because adding an element can either increase or maintain the count of distinct values. A clever observation is that we can reframe the problem: subarrays with exactly `k` distinct = subarrays with at most `k` distinct minus subarrays with at most `k-1` distinct. Counting "at most k" is easier using a sliding window that shrinks whenever we exceed `k` distinct va…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-with-k-different-integers.md
     */
    public static class Method2 {
        public static class Solution {
            public int subarraysWithKDistinct(int[] nums, int k) {
                return atMostK(nums, k) - atMostK(nums, k - 1);
            }

            private int atMostK(int[] nums, int k) {
                HashMap<Integer, Integer> count = new HashMap<>();
                int res = 0, l = 0;

                for (int r = 0; r < nums.length; r++) {
                    count.put(nums[r], count.getOrDefault(nums[r], 0) + 1);
                    if (count.get(nums[r]) == 1) {
                        k--;
                    }

                    while (k < 0) {
                        count.put(nums[l], count.get(nums[l]) - 1);
                        if (count.get(nums[l]) == 0) {
                            k++;
                        }
                        l++;
                    }

                    res += (r - l + 1);
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 滑动窗口 (单次扫描) - I
     * Instead of computing "at most k" twice, we can count exactly `k` in a single pass by tracking a range of valid left boundaries. For any right pointer position with exactly `k` distinct values, there may be multiple valid starting positions. We maintain two left pointers: `l_far` marks the leftmost valid start, and `l_near` marks the rightmost valid start (where the leftmost element appears exactly once). The count of valid …
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarrays-with-k-different-integers.md
     */
    public static class Method3 {
        public static class Solution {
            public int subarraysWithKDistinct(int[] nums, int k) {
                HashMap<Integer, Integer> count = new HashMap<>();
                int res = 0, l_far = 0, l_near = 0;

                for (int r = 0; r < nums.length; r++) {
                    count.put(nums[r], count.getOrDefault(nums[r], 0) + 1);

                    while (count.size() > k) {
                        count.put(nums[l_near], count.get(nums[l_near]) - 1);
                        if (count.get(nums[l_near]) == 0) {
                            count.remove(nums[l_near]);
                        }
                        l_near++;
                        l_far = l_near;
                    }

                    while (count.get(nums[l_near]) > 1) {
                        count.put(nums[l_near], count.get(nums[l_near]) - 1);
                        l_near++;
                    }

                    if (count.size() == k) {
                        res += l_near - l_far + 1;
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(992, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":992,\"name\":\"subarraysWithKDistinct\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,1,2,3],2],\"expected\":7},{\"inputs\":[[1,2,1,3,4],3],\"expected\":3}]}";
}
