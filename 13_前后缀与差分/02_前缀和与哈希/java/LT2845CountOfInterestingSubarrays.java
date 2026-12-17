package com.shinnlove.springall.algorithm.leetcode.prefix_13.hash;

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
 * LeetCode 2845 · 统计趣味子数组的数目 / Count of Interesting Subarrays · Medium
 * 配套笔记  ../LT_2845_前后缀与差分_统计趣味子数组的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,4],2,1] → 3
 * 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
 * 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1406
 * https://leetcode.cn/problems/count-of-interesting-subarrays/
 * 哈希表 + 前缀和、哈希计数、前缀和、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2845.Count%20of%20Interesting%20Subarrays/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2845.%20Count%20of%20Interesting%20Subarrays
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/c/README.md
 */
public class LT2845CountOfInterestingSubarrays {
    public long countInterestingSubarrays(List<Integer> nums, int modulo, int k) {
        return new Method1.Solution().countInterestingSubarrays(nums, modulo, k);
    }

    public long countInterestingSubarraysV2(List<Integer> nums, int modulo, int k) {
        return new Method2.Solution().countInterestingSubarrays(nums, modulo, k);
    }

    public long countInterestingSubarraysV3(List<Integer> nums, int modulo, int k) {
        return new Method3.Solution().countInterestingSubarrays(nums, modulo, k);
    }

    /**
     * 解法 1 · 哈希表 + 前缀和
     * 子数组中满足 $nums[i]\bmod modulo=k$ 的下标个数再模 $modulo$ 后等于 $k$。把满足条件的位置看成 $1$，问题化为前缀和 $s$ 满足 $(s_r-s_{l-1})\bmod modulo=k$。哈希表统计前缀和模 $modulo$ 的出现次数，即可在扫描时累加配对。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2845.Count%20of%20Interesting%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long countInterestingSubarrays(List<Integer> nums, int modulo, int k) {
                int n = nums.size();
                int[] arr = new int[n];
                for (int i = 0; i < n; ++i) {
                    arr[i] = nums.get(i) % modulo == k ? 1 : 0;
                }
                Map<Integer, Integer> cnt = new HashMap<>();
                cnt.put(0, 1);
                long ans = 0;
                int s = 0;
                for (int x : arr) {
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                    ans += cnt.getOrDefault((s - k + modulo) % modulo, 0);
                    // 2. cnt 用 s % modulo 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(s % modulo, 1, Integer::sum);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数、前缀和
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2845.%20Count%20of%20Interesting%20Subarrays
     */
    public static class Method2 {
        public static class Solution {
          public long countInterestingSubarrays(List<Integer> nums, int modulo, int k) {
            long ans = 0;
            int prefix = 0; // (number of nums[i] % modulo == k so far) % modulo
            Map<Integer, Integer> prefixCount = new HashMap<>();
            prefixCount.put(0, 1);

            for (final int num : nums) {
              if (num % modulo == k)
                prefix = (prefix + 1) % modulo;
              // 查 prefixCount 时，键 (prefix - k + modulo) % modulo 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
              ans += prefixCount.getOrDefault((prefix - k + modulo) % modulo, 0);
              prefixCount.merge(prefix, 1, Integer::sum);
            }

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 逐项维护状态
     * 两端单调移动，累计 O(n) 次窗口扩缩。哈希更新期望 O(1)，总期望 O(n)，计数表最多 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long countInterestingSubarrays(List<Integer> nums, int modulo, int k) {
                int[] cnt = new int[Math.min(nums.size() + 1, modulo)];
                cnt[0] = 1; // 单独统计 s[0]=0
                long ans = 0;
                int s = 0;
                for (int x : nums) {
                    if (x % modulo == k) {
                        s++;
                    }
                    if (s >= k) {
                        // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3。
                        ans += cnt[(s - k) % modulo];
                    }
                    // 2. cnt 以 s % modulo 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[s % modulo]++;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2845, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2845,\"name\":\"countInterestingSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,4],2,1],\"expected\":3},{\"inputs\":[[3,1,9,6],3,0],\"expected\":2}]}";
}
