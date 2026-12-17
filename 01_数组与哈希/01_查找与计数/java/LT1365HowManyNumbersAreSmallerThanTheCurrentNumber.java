package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 1365 · 有多少小于当前数字的数字 / How Many Numbers Are Smaller Than the Current Number · Easy
 * 配套笔记  ../LT_1365_数组与哈希_有多少小于当前数字的数字.md
 * 转为小于当前值的累计频次。
 * 手算样例 1（参数列表 → 参考结果）  [[8,1,2,2,3]] → [4,0,1,1,3]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #460
 * https://leetcode.cn/problems/how-many-numbers-are-smaller-than-the-current-number/
 * 排序 + 二分查找、计数排序 + 前缀和、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1365.How%20Many%20Numbers%20Are%20Smaller%20Than%20the%20Current%20Number/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1365.%20How%20Many%20Numbers%20Are%20Smaller%20Than%20the%20Current%20Number
 */
public class LT1365HowManyNumbersAreSmallerThanTheCurrentNumber {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        return new Method1.Solution().smallerNumbersThanCurrent(nums);
    }

    public int[] smallerNumbersThanCurrentV2(int[] nums) {
        return new Method2.Solution().smallerNumbersThanCurrent(nums);
    }

    public int[] smallerNumbersThanCurrentV3(int[] nums) {
        return new Method3.Solution().smallerNumbersThanCurrent(nums);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 对每个 $x$ 统计严格更小的元素个数。双重循环在 $n ≤ 500$ 可过，但排序后 $x$ 的名次就是答案。复制一份升序数组，再对每个 $x$ 二分第一个不小于它的位置，该下标即更小元素个数。 我们可以将数组 $nums$ 复制一份，记为 $arr$，然后对 $arr$ 进行升序排序。 接下来，对于 $nums$ 中的每个元素 $x$，我们可以通过二分查找的方法找到第一个大于等于 $x$ 的元素的下标 $j$，那么 $j$ 就是比 $x$ 小的元素的个数，我们将 $j$ 存入答案数组中即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1365.How%20Many%20Numbers%20Are%20Smaller%20Than%20the%20Current%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] smallerNumbersThanCurrent(int[] nums) {
                int[] arr = nums.clone();
                // 1. 先使 arr 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(arr);
                for (int i = 0; i < nums.length; ++i) {
                    nums[i] = search(arr, nums[i]);
                }
                return nums;
            }

            private int search(int[] nums, int x) {
                int l = 0, r = nums.length;
                while (l < r) {
                    // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 4 → 3 → 2。
                    int mid = (l + r) >> 1;
                    if (nums[mid] >= x) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 计数排序 + 前缀和
     * 值域只有 $[0,100]$，不必比较排序。计数后再做前缀和， $s[x]$ 即为小于 $x$ 的个数，线性扫一遍原数组即可作答，去掉 $O(n log n)$ 的排序。 我们注意到数组 $nums$ 中的元素的范围是 $[0, 100]$，因此我们可以使用计数排序的方法，先统计数组 $nums$ 中每个元素的个数。然后对计数数组进行前缀和计算，最后遍历数组 $nums$，对于每个元素 $x$，我们直接将计数数组中下标为 $x$ 的元素的值加入答案数组即可。
     * 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 和 M 分别是数组 nums 的长度和最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1365.How%20Many%20Numbers%20Are%20Smaller%20Than%20the%20Current%20Number/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] smallerNumbersThanCurrent(int[] nums) {
                int[] cnt = new int[102];
                for (int x : nums) {
                    // cnt 以 x + 1 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x + 1];
                }
                for (int i = 1; i < cnt.length; ++i) {
                    cnt[i] += cnt[i - 1];
                }
                int n = nums.length;
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    ans[i] = cnt[nums[i]];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1365.%20How%20Many%20Numbers%20Are%20Smaller%20Than%20the%20Current%20Number
     */
    public static class Method3 {
        public static class Solution {
          public int[] smallerNumbersThanCurrent(int[] nums) {
            final int MAX = 100;
            int[] ans = new int[nums.length];
            int[] count = new int[MAX + 1];

            for (final int num : nums)
              // count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
              ++count[num];

            for (int i = 1; i <= MAX; ++i)
              count[i] += count[i - 1];

            for (int i = 0; i < nums.length; ++i)
              ans[i] = nums[i] == 0 ? 0 : count[nums[i] - 1];

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1365, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1365,\"name\":\"smallerNumbersThanCurrent\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[8,1,2,2,3]],\"expected\":[4,0,1,1,3]},{\"inputs\":[[6,5,4,8]],\"expected\":[2,1,0,3]},{\"inputs\":[[7,7,7,7]],\"expected\":[0,0,0,0]}]}";
}
