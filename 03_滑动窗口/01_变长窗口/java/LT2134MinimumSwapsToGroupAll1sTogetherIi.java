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
 * 配套笔记  ../LT_2134_滑动窗口_最少交换次数来组合所有的_1_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,0,1,1,0,0]] → 1
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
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
                    // 1. 本轮对 cnt 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    cnt += nums[i];
                }
                int mx = cnt;
                for (int i = k; i < n + k; ++i) {
                    cnt += nums[i % n] - nums[(i - k + n) % n];
                    // 2. mx 是滚动维护的历史最大值。新候选 cnt 不能改进时保留原值。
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
