package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashSet;
import java.util.Set;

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
 * LeetCode 3471 · 找出最大的几近缺失整数 / Find the Largest Almost Missing Integer · Easy
 * 配套笔记  ../LT_3471_数组与哈希_找出最大的几近缺失整数.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,9,2,1,7],3] → 7
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1259
 * https://leetcode.cn/problems/find-the-largest-almost-missing-integer/
 * 分情况讨论
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3471.Find%20the%20Largest%20Almost%20Missing%20Integer/README.md
 */
public class LT3471FindTheLargestAlmostMissingInteger {
    public int largestInteger(int[] nums, int k) {
        return new Method1.Solution().largestInteger(nums, k);
    }

    /**
     * 解法 1 · 分情况讨论
     * 几近缺失整数在全部长度为 $k$ 的窗里恰好出现一次。不同 $k$ 下候选集合不同，统一枚举每个值的出现次数会漏掉窗口覆盖关系。 $k=1$ 时每个元素自成窗口，答案是出现恰好一次的最大值； $k=n$ 时只有一个窗口，答案是全局最大。 $1<k<n$ 时，中间元素至少落在两个窗里，只有两端 $nums[0]$、 $nums[n-1]$ 可能恰好出现一次。检查它们是否在别处重复，取较大者，否则 $-1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3471.Find%20the%20Largest%20Almost%20Missing%20Integer/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;

            public int largestInteger(int[] nums, int k) {
                this.nums = nums;
                if (k == 1) {
                    Map<Integer, Integer> cnt = new HashMap<>();
                    for (int x : nums) {
                        // 1. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        cnt.merge(x, 1, Integer::sum);
                    }
                    int ans = -1;
                    for (var e : cnt.entrySet()) {
                        if (e.getValue() == 1) {
                            // 2. ans 是滚动维护的历史最大值。新候选 e.getKey() 不能改进时保留原值。
                            ans = Math.max(ans, e.getKey());
                        }
                    }
                    return ans;
                }
                if (k == nums.length) {
                    return Arrays.stream(nums).max().getAsInt();
                }
                return Math.max(f(0), f(nums.length - 1));
            }

            private int f(int k) {
                for (int i = 0; i < nums.length; ++i) {
                    if (i != k && nums[i] == nums[k]) {
                        return -1;
                    }
                }
                return nums[k];
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 时间 O(n)，空间 O(50) = O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3471.%20Find%20the%20Largest%20Almost%20Missing%20Integer
     */
    public static class Method2 {
        public static class Solution {
          public int largestInteger(int[] nums, int k) {
            if (k == nums.length)
              return Arrays.stream(nums).max().getAsInt();
            int[] count = getCount(nums);
            if (k == 1)
              return maxUnique(nums, count);
            return Math.max(count[nums[0]] == 1 ? nums[0] : -1,
                            count[nums[nums.length - 1]] == 1 ? nums[nums.length - 1] : -1);
          }

          // Returns the maximum unique integer in nums if any. Otherwise, returns -1.
          private int maxUnique(int[] nums, int[] count) {
            return Arrays.stream(nums).filter(num -> count[num] == 1).max().orElse(-1);
          }

          private int[] getCount(int[] nums) {
            final int MAX = 50;
            int[] count = new int[MAX + 1];
            for (final int num : nums)
              // count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[num];
            return count;
          }
        }
    }

    /**
     * 解法 3 · 哈希集合、计数表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3471_find_the_largest_almost_missing_integer/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int largestInteger(int[] nums, int k) {
                int[] freq = new int[51];
                for (int i = 0; i <= nums.length - k; i++) {
                    Set<Integer> set = new HashSet<>();
                    for (int j = i; j < i + k; j++) {
                        // 1. 样例 1 中，观察本行执行后 set 的变化（节选）  [3] → [3,9] → [2,3,9] → [9]。
                        set.add(nums[j]);
                    }
                    for (int key : set) {
                        // 2. freq 以 key 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                        freq[key]++;
                    }
                }
                for (int i = 50; i >= 0; i--) {
                    if (freq[i] == 1) {
                        return i;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3471, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3471,\"name\":\"largestInteger\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,2,1,7],3],\"expected\":7},{\"inputs\":[[3,9,7,2,1,7],4],\"expected\":3},{\"inputs\":[[0,0],1],\"expected\":-1}]}";
}
