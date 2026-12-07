package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 3350 · 检测相邻递增子数组 II / Adjacent Increasing Subarrays Detection II · Medium
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1948
 * https://leetcode.cn/problems/adjacent-increasing-subarrays-detection-ii/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3350.Adjacent%20Increasing%20Subarrays%20Detection%20II/README.md
 */
public class LT3350AdjacentIncreasingSubarraysDetectionIi {
    public int maxIncreasingSubarrays(List<Integer> nums) {
        return new Method1.Solution().maxIncreasingSubarrays(nums);
    }

    /**
     * 解法 1 · 一次遍历
     * 在 I 的判定之外，要求最大的 $k$。 $n ≤ 2 × 10^5$，必须在同一次断裂扫描中维护答案。 候选仍是「单段对半切」与「两段取短」，与 I 相同，只是把判定改成取最大。 扫描结束时的 $ans$ 即为所求 $k$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3350.Adjacent%20Increasing%20Subarrays%20Detection%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxIncreasingSubarrays(List<Integer> nums) {
                int ans = 0, pre = 0, cur = 0;
                int n = nums.size();
                for (int i = 0; i < n; ++i) {
                    ++cur;
                    if (i == n - 1 || nums.get(i) >= nums.get(i + 1)) {
                        ans = Math.max(ans, Math.max(cur / 2, Math.min(pre, cur)));
                        pre = cur;
                        cur = 0;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3350, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3350,\"name\":\"maxIncreasingSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5,7,8,9,2,3,4,3,1]],\"expected\":3},{\"inputs\":[[1,2,3,4,4,4,4,5,6,7]],\"expected\":2}]}";
}
