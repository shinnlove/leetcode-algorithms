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
 * LeetCode 2817 · 限制条件下元素之间的最小绝对差 / Minimum Absolute Difference Between Elements With Constraint · Medium
 * 配套笔记  ../LT_2817_二分查找_限制条件下元素之间的最小绝对差.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,3,2,4],2] → 0
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #865
 * https://leetcode.cn/problems/minimum-absolute-difference-between-elements-with-constraint/
 * 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2817.Minimum%20Absolute%20Difference%20Between%20Elements%20With%20Constraint/README.md
 */
public class LT2817MinimumAbsoluteDifferenceBetweenElementsWithConstraint {
    public int minAbsoluteDifference(List<Integer> nums, int x) {
        return new Method1.Solution().minAbsoluteDifference(nums, x);
    }

    /**
     * 解法 1 · 有序集合
     * 要求下标距离至少为 $x$ 的两数之差的最小绝对值。若对每个 $i$ 在 $[0,i-x]$ 中线性扫描，复杂度偏高。有序集合保存已经落后至少 $x$ 的元素，对 $nums[i]$ 查询前驱与后继，即可在对数时间内得到最近点。 我们创建一个有序集合，用于存储距离当前下标至少为 $x$ 的元素。 接下来，我们从下标 $i = x$ 开始枚举，每次将 $nums[i - x]$ 加入到有序集合中。然后找出有序集合中与 $nums[i]$ 最接近的两个元素，它们的差值绝对值的最小值就是答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2817.Minimum%20Absolute%20Difference%20Between%20Elements%20With%20Constraint/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minAbsoluteDifference(List<Integer> nums, int x) {
                // 要求下标距离至少为 x 的两数之差的最小绝对值。若对每个 i 在 [0,i-x] 中线性扫描，复杂度偏高。有序集合保存已经落后至少 x 的元素，对 nums[i] 查询前驱与后继，即可在对数时间内得到最近点。
                TreeMap<Integer, Integer> tm = new TreeMap<>();
                int ans = 1 << 30;
                for (int i = x; i < nums.size(); ++i) {
                    // 1. tm 用 nums.get(i - x) 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    tm.merge(nums.get(i - x), 1, Integer::sum);
                    Integer key = tm.ceilingKey(nums.get(i));
                    if (key != null) {
                        // 2. ans 是滚动维护的历史最小值。新候选 key - nums.get(i) 不能改进时保留原值。
                        ans = Math.min(ans, key - nums.get(i));
                    }
                    // 3. 样例 1 中，观察本行执行后 key 的变化（节选）  null → 4。
                    key = tm.floorKey(nums.get(i));
                    if (key != null) {
                        // 4. ans 是滚动维护的历史最小值。新候选 nums.get(i) - key 不能改进时保留原值。
                        ans = Math.min(ans, nums.get(i) - key);
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 二分查找
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2817.%20Minimum%20Absolute%20Difference%20Between%20Elements%20With%20Constraint
     */
    public static class Method2 {
        public static class Solution {
          public int minAbsoluteDifference(List<Integer> nums, int x) {
            // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int ans = Integer.MAX_VALUE;
            TreeSet<Integer> seen = new TreeSet<>();

            for (int i = x; i < nums.size(); ++i) {
              // 2. 样例 1 中，观察本行执行后 seen 的变化（节选）  [4] → [3,4]。
              seen.add(nums.get(i - x));
              Integer hi = seen.ceiling(nums.get(i));
              if (hi != null)
                // 3. ans 是滚动维护的历史最小值。新候选 hi - nums.get(i) 不能改进时保留原值。
                ans = Math.min(ans, hi - nums.get(i));
              Integer lo = seen.floor(nums.get(i));
              if (lo != null)
                // 4. ans 是滚动维护的历史最小值。新候选 nums.get(i) - lo 不能改进时保留原值。
                ans = Math.min(ans, nums.get(i) - lo);
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2817, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2817,\"name\":\"minAbsoluteDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,3,2,4],2],\"expected\":0},{\"inputs\":[[5,3,2,10,15],1],\"expected\":1},{\"inputs\":[[1,2,3,4],3],\"expected\":3}]}";
}
