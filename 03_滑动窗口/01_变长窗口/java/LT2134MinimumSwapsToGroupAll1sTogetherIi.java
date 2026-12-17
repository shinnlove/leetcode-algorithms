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
 * LeetCode 2134 · 最少交换次数来组合所有的 1 II / Minimum Swaps to Group All 1's Together II · Medium
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1346
 * https://leetcode.cn/problems/minimum-swaps-to-group-all-1s-together-ii/
 * 滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2134.Minimum%20Swaps%20to%20Group%20All%201%27s%20Together%20II/README.md
 */
public class LT2134MinimumSwapsToGroupAll1sTogetherIi {
    public int minSwaps(int[] nums) {
        return new Method1.Solution().minSwaps(nums);
    }

    /**
     * 解法 1 · 滑动窗口
     * 环形数组中把全部 $1$ 换到一起，等价于找一个长度为 $k=count(1)$ 的窗口，使其中 $1$ 最多，答案为 $k$ 减该最大值。枚举所有窗口若每次重算计数则为二次。 窗口长度固定，环形只要把下标对 $n$ 取模继续滑 $k$ 步。先统计前 $k$ 个 $1$ 的个数，再每次加右端、减左端。 扫完一圈后返回 $k-mx$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2134.Minimum%20Swaps%20to%20Group%20All%201%27s%20Together%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minSwaps(int[] nums) {
                int k = Arrays.stream(nums).sum();
                int n = nums.length;
                int cnt = 0;
                for (int i = 0; i < k; ++i) {
                    cnt += nums[i];
                }
                int mx = cnt;
                for (int i = k; i < n + k; ++i) {
                    cnt += nums[i % n] - nums[(i - k + n) % n];
                    mx = Math.max(mx, cnt);
                }
                return k - mx;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2134, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2134,\"name\":\"minSwaps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,0,1,1,0,0]],\"expected\":1},{\"inputs\":[[0,1,1,1,0,0,1,1,0]],\"expected\":2},{\"inputs\":[[1,1,0,0,1]],\"expected\":0}]}";
}
