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
 * LeetCode 2089 · 找出数组排序后的目标下标 / Find Target Indices After Sorting Array · Easy
 * 配套笔记  ../LT_2089_二分查找_找出数组排序后的目标下标.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,5,2,3],2] → [1,2]
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #620
 * https://leetcode.cn/problems/find-target-indices-after-sorting-array/
 * 排序、计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2089.Find%20Target%20Indices%20After%20Sorting%20Array/README.md
 */
public class LT2089FindTargetIndicesAfterSortingArray {
    public List<Integer> targetIndices(int[] nums, int target) {
        return new Method1.Solution().targetIndices(nums, target);
    }

    public List<Integer> targetIndicesV2(int[] nums, int target) {
        return new Method2.Solution().targetIndices(nums, target);
    }

    /**
     * 解法 1 · 排序
     * $n ≤ 100$，排序后收集等于 $target$ 的下标。下标已按升序产生。 若需线性时间，也可数更小值个数与相等个数，再生成区间；当前实现直接排序。 将数组 `nums` 排序后，遍历数组，找出所有等于 $target$ 的元素的下标，将其加入结果数组中。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2089.Find%20Target%20Indices%20After%20Sorting%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<Integer> targetIndices(int[] nums, int target) {
                // 1. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);
                List<Integer> ans = new ArrayList<>();
                for (int i = 0; i < nums.length; ++i) {
                    if (nums[i] == target) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,2]。
                        ans.add(i);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 计数
     * 方法一为了得到下标，先对整个数组做比较排序，时间停在 $O(n log n)$。返回的下标只由 $target$ 在有序序列中的位置决定，其它元素彼此的先后并不影响答案。 严格小于 $target$ 的个数就是这段连续下标的起点，等于 $target$ 的个数就是区间长度。这两个量在原数组上各计一次即可，不必再比较元素的相对次序，因此用一次扫描代替排序。 等于 $target$ 的元素在非递减排序后占据一段连续下标。这段下标的起点等于数组中严格小于 $target$ 的元素个数，长度等于等于 $target$ 的元素个数。 遍历一次 $nums$，分别用 $less$、 $equal$ 统计这两类元素。答案就是区间 $[less, less + equal)$ 中的全部整数。 $equal = 0$ 时区间为空。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2089.Find%20Target%20Indices%20After%20Sorting%20Array/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<Integer> targetIndices(int[] nums, int target) {
                int less = 0, equal = 0;
                for (int x : nums) {
                    // 1. 边界自测  令 x 恰好等于 target，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (x < target) {
                        ++less;
                    } else if (x == target) {
                        ++equal;
                    }
                }
                List<Integer> ans = new ArrayList<>();
                for (int i = less; i < less + equal; ++i) {
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [1] → [1,2]。
                    ans.add(i);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2089, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2089,\"name\":\"targetIndices\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,5,2,3],2],\"expected\":[1,2]},{\"inputs\":[[1,2,5,2,3],3],\"expected\":[3]},{\"inputs\":[[1,2,5,2,3],5],\"expected\":[4]}]}";
}
