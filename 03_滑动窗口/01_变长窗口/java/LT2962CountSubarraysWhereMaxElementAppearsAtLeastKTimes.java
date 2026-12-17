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
 * LeetCode 2962 · 统计最大元素出现至少 K 次的子数组 / Count Subarrays Where Max Element Appears at Least K Times · Medium
 * 03_滑动窗口 / 01_变长窗口 · 全局 #892
 * https://leetcode.cn/problems/count-subarrays-where-max-element-appears-at-least-k-times/
 * 双指针、Variable Size 滑动窗口、Variable Size 滑动窗口 (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2962.Count%20Subarrays%20Where%20Max%20Element%20Appears%20at%20Least%20K%20Times/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-subarrays-where-max-element-appears-at-least-k-times.md
 */
public class LT2962CountSubarraysWhereMaxElementAppearsAtLeastKTimes {
    public long countSubarrays(int[] nums, int k) {
        return new Method1.Solution().countSubarrays(nums, k);
    }

    public long countSubarraysV2(int[] nums, int k) {
        return new Method2.Solution().countSubarrays(nums, k);
    }

    public long countSubarraysV3(int[] nums, int k) {
        return new Method3.Solution().countSubarrays(nums, k);
    }

    /**
     * 解法 1 · 双指针
     * 子数组须包含全局最大值至少 $k$ 次。 $n ≤ 10^5$，不能枚举。固定左端后，使窗口内 $mx$ 出现次数达到 $k$ 的最小右端单调，其后所有右端都合法。 双指针维护 $cnt$，左端每进一步就尽可能右移 $j$，把 $n-j+1$ 加入答案，再扣掉离开窗口的 $mx$。 不妨记数组中的最大值为 $mx$。 我们用两个指针 $i$ 和 $j$ 维护一个滑动窗口，使得 $[i, j)$ 之间的子数组中，有 $k$ 个元素等于 $mx$。如果我们固定左端点 $i$，那么所有大于等于 $j-1$ 的右端点都满足条件，一共有 $n - (j - 1)$ 个。 因此，我们枚举左端点 $i$，用指针 $j$ 维护右端点，用一个变量 $cnt$ 记录当前窗口中等于 $mx$ 的元素个数，当 $cnt$ 大于等于 $k$ 时，我们就找到了满足条件的子数组，将答案增加 $n - (j - 1)$。然后我们更新 $cnt$，继续枚举下一个左端点。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2962.Count%20Subarrays%20Where%20Max%20Element%20Appears%20at%20Least%20K%20Times/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long countSubarrays(int[] nums, int k) {
                // 子数组须包含全局最大值至少 k 次。 n \le 10^5，不能枚举。固定左端后，使窗口内 mx 出现次数达到 k 的最小右端单调，其后所有右端都合法。 双指针维护 cnt，左端每进一步就尽可能右移 j，把 n-j+1 加入答案，再扣掉离开窗口的 mx。
                int mx = Arrays.stream(nums).max().getAsInt();
                int n = nums.length;
                long ans = 0;
                int cnt = 0, j = 0;
                for (int x : nums) {
                    while (j < n && cnt < k) {
                        cnt += nums[j++] == mx ? 1 : 0;
                    }
                    if (cnt < k) {
                        break;
                    }
                    ans += n - j + 1;
                    cnt -= x == mx ? 1 : 0;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · Variable Size 滑动窗口
     * Instead of checking all subarrays, we can use a sliding window. For each right endpoint, we find the smallest left endpoint such that the window contains exactly `k` occurrences of the max element with the max element at position `l`. All positions from `0` to `l` can serve as left endpoints for valid subarrays ending at `r`.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-subarrays-where-max-element-appears-at-least-k-times.md
     */
    public static class Method2 {
        public static class Solution {
            public long countSubarrays(int[] nums, int k) {
                int maxN = Integer.MIN_VALUE, maxCnt = 0, l = 0;
                long res = 0;
                for (int num : nums) {
                    maxN = Math.max(maxN, num);
                }

                for (int r = 0; r < nums.length; r++) {
                    if (nums[r] == maxN) {
                        maxCnt++;
                    }

                    while (maxCnt > k || (l <= r && maxCnt == k && nums[l] != maxN)) {
                        if (nums[l] == maxN) {
                            maxCnt--;
                        }
                        l++;
                    }

                    if (maxCnt == k) {
                        res += l + 1;
                    }
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · Variable Size 滑动窗口 (优化)
     * We can simplify the sliding window by counting subarrays with fewer than `k` occurrences and subtracting from total, or equivalently, counting invalid prefixes. For each right endpoint, we maintain a window that has exactly `k` occurrences of the max element, then shrink it until we have fewer than `k`. The left pointer position tells us how many valid subarrays end at this right position.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-subarrays-where-max-element-appears-at-least-k-times.md
     */
    public static class Method3 {
        public static class Solution {
            public long countSubarrays(int[] nums, int k) {
                int max_n = Integer.MIN_VALUE, max_cnt = 0, l = 0;
                long res = 0;
                for (int num : nums) {
                    max_n = Math.max(max_n, num);
                }

                for (int r = 0; r < nums.length; r++) {
                    if (nums[r] == max_n) {
                        max_cnt++;
                    }
                    while (max_cnt == k) {
                        if (nums[l] == max_n) {
                            max_cnt--;
                        }
                        l++;
                    }
                    res += l;
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2962, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2962,\"name\":\"countSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2,3,3],2],\"expected\":6},{\"inputs\":[[1,4,2,1],3],\"expected\":0}]}";
}
