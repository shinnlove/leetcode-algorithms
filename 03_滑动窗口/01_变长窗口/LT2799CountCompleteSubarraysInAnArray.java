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
 * LeetCode 2799 · 统计完全子数组的数目 / Count Complete Subarrays in an Array · Medium
 * 03_滑动窗口 / 01_变长窗口 · 全局 #612
 * https://leetcode.cn/problems/count-complete-subarrays-in-an-array/
 * 哈希表 + 枚举、哈希表 + 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2799.Count%20Complete%20Subarrays%20in%20an%20Array/README.md
 */
public class LT2799CountCompleteSubarraysInAnArray {
    public int countCompleteSubarrays(int[] nums) {
        return new Method1.Solution().countCompleteSubarrays(nums);
    }

    public int countCompleteSubarraysV2(int[] nums) {
        return new Method2.Solution().countCompleteSubarrays(nums);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 完全子数组须包含原数组的全部不同元素。枚举左右端点后对每个窗口建集合，在 $n≤ 1000$ 下可以接受。 先求出全局种类数 $cnt$，再枚举左端、向右扩张集合，一旦种类数达到 $cnt$ 就计入一个完全子数组。 我们先用哈希表统计数组中不同元素的数目，记为 $cnt$。 接下来，我们枚举子数组的左端点下标 $i$，并维护一个集合 $s$，用于存储子数组中的元素。每次向右移动右端点下标 $j$ 时，我们将 $nums[j]$ 加入集合 $s$ 中，并判断集合 $s$ 的大小是否等于 $cnt$。如果等于 $cnt$，则说明当前子数组是完全子数组，我们将答案增加 $1$。 枚举结束后，返回答案即可。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2799.Count%20Complete%20Subarrays%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countCompleteSubarrays(int[] nums) {
                // 完全子数组须包含原数组的全部不同元素。枚举左右端点后对每个窗口建集合，在 n\le 1000 下可以接受。 先求出全局种类数 cnt，再枚举左端、向右扩张集合，一旦种类数达到 cnt 就计入一个完全子数组。
                Set<Integer> s = new HashSet<>();
                for (int x : nums) {
                    s.add(x);
                }
                int cnt = s.size();
                int ans = 0, n = nums.length;
                for (int i = 0; i < n; ++i) {
                    s.clear();
                    for (int j = i; j < n; ++j) {
                        s.add(nums[j]);
                        if (s.size() == cnt) {
                            ++ans;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希表 + 双指针
     * 方法一对每个左端重建集合，重复统计同一窗口。种类数随右端单调不减：右端纳入新元素后，一旦窗口已完全，以该右端为结尾、左端不超过当前 $i$ 的子数组都完全，个数为 $n-j$；再右移左端并维护计数。 与方法一类似，我们可以使用哈希表统计数组中不同元素的数目，记为 $cnt$。 接下来，我们使用双指针维护一个滑动窗口，滑动窗口的右端点下标为 $j$，左端点下标为 $i$。 每次固定左端点下标 $i$，然后向右移动右端点下标 $j$，当滑动窗口中的元素种类数等于 $cnt$ 时，这意味着从左端点下标 $i$ 到右端点下标 $j$ 以及右侧的所有子数组都是完全子数组，我们将答案增加 $n - j$，其中 $n$ 是数组的长度。然后我们将左端点下标 $i$ 右移一位，继续上述过程。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2799.Count%20Complete%20Subarrays%20in%20an%20Array/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int countCompleteSubarrays(int[] nums) {
                // 方法一对每个左端重建集合，重复统计同一窗口。种类数随右端单调不减：右端纳入新元素后，一旦窗口已完全，以该右端为结尾、左端不超过当前 i 的子数组都完全，个数为 n-j；再右移左端并维护计数。
                Map<Integer, Integer> d = new HashMap<>();
                for (int x : nums) {
                    d.put(x, 1);
                }
                int cnt = d.size();
                int ans = 0, n = nums.length;
                d.clear();
                for (int i = 0, j = 0; j < n; ++j) {
                    d.merge(nums[j], 1, Integer::sum);
                    while (d.size() == cnt) {
                        ans += n - j;
                        if (d.merge(nums[i], -1, Integer::sum) == 0) {
                            d.remove(nums[i]);
                        }
                        ++i;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 哈希计数、哈希集合
     * 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2799.%20Count%20Complete%20Subarrays%20in%20an%20Array
     */
    public static class Method3 {
        public static class Solution {
          public int countCompleteSubarrays(int[] nums) {
            final int MAX = 2000;
            final int totalDistinct = Arrays.stream(nums).boxed().collect(Collectors.toSet()).size();
            int ans = 0;
            int distinct = 0;
            int[] count = new int[MAX + 1];

            int l = 0;
            for (final int num : nums) {
              if (++count[num] == 1)
                ++distinct;
              while (distinct == totalDistinct)
                if (--count[nums[l++]] == 0)
                  --distinct;
              // Assume nums[r] = num,
              // nums[0..r], nums[1..r], ..., nums[l - 1..r] have k different values.
              ans += l;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2799, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2799,\"name\":\"countCompleteSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,1,2,2]],\"expected\":4},{\"inputs\":[[5,5,5,5]],\"expected\":10}]}";
}
