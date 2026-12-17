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
 * LeetCode 2302 · 统计得分小于 K 的子数组数目 / Count Subarrays With Score Less Than K · Hard
 * 03_滑动窗口 / 01_变长窗口 · 全局 #902
 * https://leetcode.cn/problems/count-subarrays-with-score-less-than-k/
 * 前缀和 + 二分查找、双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2302.Count%20Subarrays%20With%20Score%20Less%20Than%20K/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2302.%20Count%20Subarrays%20With%20Score%20Less%20Than%20K
 */
public class LT2302CountSubarraysWithScoreLessThanK {
    public long countSubarrays(int[] nums, long k) {
        return new Method1.Solution().countSubarrays(nums, k);
    }

    public long countSubarraysV2(int[] nums, long k) {
        return new Method2.Solution().countSubarrays(nums, k);
    }

    public long countSubarraysV3(int[] nums, long k) {
        return new Method3.Solution().countSubarrays(nums, k);
    }

    /**
     * 解法 1 · 前缀和 + 二分查找
     * 子数组评分为和与长度之积。枚举全部子数组需 $O(n^2)$， $n ≤ 10^5$ 不可行。元素均为正，故固定右端后，窗口越长积分越大，合法左端构成前缀。 用前缀和把任意区间和变成常数查询，再对长度二分，找到使 $(s[i]-s[i-l])× l < k$ 的最大 $l$。每个右端点贡献 $l$ 个子数组。 我们先计算出数组 $nums$ 的前缀和数组 $s$，其中 $s[i]$ 表示数组 $nums$ 前 $i$ 个元素的和。 接下来，我们枚举数组 $nums$ 每个元素作为子数组的最后一个元素，对于每个元素，我们可以通过二分查找的方式找到最大的长度 $l$，使得 $s[i] - s[i - l] × l < k$。那么以该元素为最后一个元素的子数组个数即为 $l$，我们将所有的 $l$ 相加即为答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2302.Count%20Subarrays%20With%20Score%20Less%20Than%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long countSubarrays(int[] nums, long k) {
                // 子数组评分为和与长度之积。枚举全部子数组需 O(n^2)， n \le 10^5 不可行。元素均为正，故固定右端后，窗口越长积分越大，合法左端构成前缀。 用前缀和把任意区间和变成常数查询，再对长度二分，找到使 (s[i]-s[i-l])\times l < k 的最大 l。每个右端点贡献 l 个子数组。
                int n = nums.length;
                long[] s = new long[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + nums[i];
                }
                long ans = 0;
                for (int i = 1; i <= n; ++i) {
                    int l = 0, r = i;
                    while (l < r) {
                        int mid = (l + r + 1) >> 1;
                        if ((s[i] - s[i - mid]) * mid < k) {
                            l = mid;
                        } else {
                            r = mid - 1;
                        }
                    }
                    ans += l;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * 方法一额外需要前缀数组，且每个右端点付出对数代价。正数保证积分随左端右移单调下降，因此左指针只需前进、不必回退。维护窗口和，一次扫过即可在线性时间内统计合法子数组。 我们可以使用双指针的方式，维护一个滑动窗口，使得窗口内的元素和小于 $k$。那么以当前元素为最后一个元素的子数组个数即为窗口的长度，我们将所有的窗口长度相加即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2302.Count%20Subarrays%20With%20Score%20Less%20Than%20K/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long countSubarrays(int[] nums, long k) {
                // 方法一额外需要前缀数组，且每个右端点付出对数代价。正数保证积分随左端右移单调下降，因此左指针只需前进、不必回退。维护窗口和，一次扫过即可在线性时间内统计合法子数组。
                long ans = 0, s = 0;
                for (int i = 0, j = 0; i < nums.length; ++i) {
                    s += nums[i];
                    while (s * (i - j + 1) >= k) {
                        s -= nums[j++];
                    }
                    ans += i - j + 1;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2302.%20Count%20Subarrays%20With%20Score%20Less%20Than%20K
     */
    public static class Method3 {
        public static class Solution {
          public long countSubarrays(int[] nums, long k) {
            long ans = 0;
            long sum = 0;

            for (int l = 0, r = 0; r < nums.length; ++r) {
              sum += nums[r];
              while (sum * (r - l + 1) >= k)
                sum -= nums[l++];
              ans += r - l + 1;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2302, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2302,\"name\":\"countSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,4,3,5],10],\"expected\":6},{\"inputs\":[[1,1,1],5],\"expected\":5}]}";
}
