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
 * LeetCode 220 · 存在重复元素 III / Contains Duplicate III · Hard
 * 配套笔记  ../LT_0220_滑动窗口_存在重复元素_III.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1],3,0] → true
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1022
 * https://leetcode.cn/problems/contains-duplicate-iii/
 * 滑动窗口 + 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0220.Contains%20Duplicate%20III/README.md
 */
public class LT0220ContainsDuplicateIII {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        return new Method1.Solution().containsNearbyAlmostDuplicate(nums, indexDiff, valueDiff);
    }

    /**
     * 解法 1 · 滑动窗口 + 有序集合
     * 除下标差不超过 $indexDiff$ 外，还要求值差不超过 $valueDiff$。哈希只能判相等，无法在窗口内找“最接近”的数。 维护长度为 $indexDiff$ 的有序集合：对 $v$ 查找不小于 $v-valueDiff$ 的最小元，若它也不超过 $v+valueDiff$ 则成功。随后插入 $v$，并删去滑出窗口的元素。 我们维护一个大小为 $k$ 的滑动窗口，窗口中的元素保持有序。 遍历数组 $nums$，对于每个元素 $nums[i]$，我们在有序集合中查找第一个大于等于 $nums[i] - t$ 的元素，如果元素存在，并且该元素小于等于 $nums[i] + t$，说明找到了一对符合条件的元素，返回 `true`。否则，我们将 $nums[i]$ 插入到有序集合中，并且如果有序集合的大小超过了 $k$，我们需要将最早加入有序集合的元素删除。
     * 时间复杂度 O(n log k)。其中 n 是数组 nums 的长度。对于每个元素，我们需要 O(log k) 的时间来查找有序集合中的元素，一共有 n 个元素，因此总时间复杂度是 O(n log k)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0220.Contains%20Duplicate%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
                // 除下标差不超过 indexDiff 外，还要求值差不超过 valueDiff。哈希只能判相等，无法在窗口内找“最接近”的数。 维护长度为 indexDiff 的有序集合：对 v 查找不小于 v-valueDiff 的最小元，若它也不超过 v+valueDiff 则成功。随后插入 v，并删去滑出窗口的元素。
                TreeSet<Long> ts = new TreeSet<>();
                for (int i = 0; i < nums.length; ++i) {
                    Long x = ts.ceiling((long) nums[i] - (long) valueDiff);
                    if (x != null && x <= (long) nums[i] + (long) valueDiff) {
                        return true;
                    }
                    ts.add((long) nums[i]);
                    // 边界自测  令 i 恰好等于 indexDiff，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (i >= indexDiff) {
                        ts.remove((long) nums[i - indexDiff]);
                    }
                }
                return false;
            }
        }
    }


    /**
     * 解法 2 · 有序集合
     * 时间 O(nlog k)，空间 O(k)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/220.%20Contains%20Duplicate%20III
     */
    public static class Method2 {
        public static class Solution {
          public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
            if (nums.length == 0 || indexDiff <= 0 || valueDiff < 0)
              return false;

            final long mn = Arrays.stream(nums).min().getAsInt();
            final long diff = (long) valueDiff + 1; // In case that `valueDiff` equals 0.
            // Use Long because of corner case Integer.MAX_VALUE - (-1) will overflow
            HashMap<Long, Long> bucket = new HashMap<>();

            for (int i = 0; i < nums.length; ++i) {
              final long num = (long) nums[i];
              final long key = getKey(nums[i], mn, diff);
              if (bucket.containsKey(key)) // the current bucket
                return true;
              if (bucket.containsKey(key - 1) &&
                  num - bucket.get(key - 1) < diff) // the left adjacent bucket
                return true;
              if (bucket.containsKey(key + 1) &&
                  bucket.get(key + 1) - num < diff) // the right adjacent bucket
                return true;
              bucket.put(key, num);
              // 边界自测  令 i 恰好等于 indexDiff，仍会进入这一分支。若改变比较符号，最小反例是什么？
              if (i >= indexDiff)
                bucket.remove(getKey(nums[i - indexDiff], mn, diff));
            }

            return false;
          }

          private long getKey(int num, long mn, long diff) {
            return ((long) num - mn) / diff;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(220, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":220,\"name\":\"containsNearbyAlmostDuplicate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,1],3,0],\"expected\":true},{\"inputs\":[[1,5,9,1,5,9],2,3],\"expected\":false}]}";
}
