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
 * LeetCode 2910 · 合法分组的最少组数 / Minimum Number of Groups to Create a Valid Assignment · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1669
 * https://leetcode.cn/problems/minimum-number-of-groups-to-create-a-valid-assignment/
 * 哈希表 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2910.Minimum%20Number%20of%20Groups%20to%20Create%20a%20Valid%20Assignment/README.md
 */
public class LT2910MinimumNumberOfGroupsToCreateAValidAssignment {
    public int minGroupsForValidAssignment(int[] nums) {
        return new Method1.Solution().minGroupsForValidAssignment(nums);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 同值必须分到若干组，且任意两组大小相差不超过 $1$，故全局组大小只能是某 $k$ 或 $k+1$。组数最少时 $k$ 应尽可能大，其上界不超过最小频次。 从 $min(cnt.values())$ 递减枚举 $k$。对频次 $v$，若 $⌊ v/k ⌋ < v \bmod k$，则无法拆成若干个 $k$ 或 $k+1$；否则最少组数为 $⌈ v/(k+1) ⌉$。第一个完全可行的 $k$ 即为最优。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2910.Minimum%20Number%20of%20Groups%20to%20Create%20a%20Valid%20Assignment/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minGroupsForValidAssignment(int[] nums) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : nums) {
                    cnt.merge(x, 1, Integer::sum);
                }
                int k = nums.length;
                for (int v : cnt.values()) {
                    k = Math.min(k, v);
                }
                for (;; --k) {
                    int ans = 0;
                    for (int v : cnt.values()) {
                        if (v / k < v % k) {
                            ans = 0;
                            break;
                        }
                        ans += (v + k) / (k + 1);
                    }
                    if (ans > 0) {
                        return ans;
                    }
                }
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 代码使用递归调用。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2910.%20Minimum%20Number%20of%20Groups%20to%20Create%20a%20Valid%20Assignment
     */
    public static class Method2 {
        public static class Solution {
          public int minGroupsForValidAssignment(int[] nums) {
            Map<Integer, Integer> count = new HashMap<>();
            int minFreq = nums.length;

            for (final int num : nums)
              count.merge(num, 1, Integer::sum);

            for (final int freq : count.values())
              minFreq = Math.min(minFreq, freq);

            for (int groupSize = minFreq; groupSize >= 1; --groupSize) {
              final int numGroups = getNumGroups(count, groupSize);
              if (numGroups > 0)
                return numGroups;
            }

            throw new IllegalArgumentException();
          }

          // Returns the number of groups if each group's size is `groupSize` or
          // `groupSize + 1`.
          private int getNumGroups(Map<Integer, Integer> count, int groupSize) {
            int numGroups = 0;
            for (final int freq : count.values()) {
              final int a = freq / (groupSize + 1);
              final int b = freq % (groupSize + 1);
              if (b == 0) {
                numGroups += a;
              } else if (groupSize - b <= a) {
                // Assign 1 number from `groupSize - b` out of `a` groups to this group,
                // so we'll have `a - (groupSize - b)` groups of size `groupSize + 1`
                // and `groupSize - b + 1` groups of size `groupSize`. In total, we have
                // `a + 1` groups.
                numGroups += a + 1;
              } else {
                return 0;
              }
            }
            return numGroups;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2910, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2910,\"name\":\"minGroupsForValidAssignment\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,3,2,3]],\"expected\":2},{\"inputs\":[[10,10,10,3,1,1]],\"expected\":4}]}";
}
