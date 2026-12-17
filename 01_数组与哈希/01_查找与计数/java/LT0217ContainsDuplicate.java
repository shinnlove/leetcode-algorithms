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
 * LeetCode 217 · 存在重复元素 / Contains Duplicate · Easy
 * 配套笔记  ../LT_0217_数组与哈希_存在重复元素.md
 * 判断是否有重复。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1]] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #236
 * https://leetcode.cn/problems/contains-duplicate/
 * 排序、哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0217.Contains%20Duplicate/README.md
 */
public class LT0217ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        return new Method1.Solution().containsDuplicate(nums);
    }

    public boolean containsDuplicateV2(int[] nums) {
        return new Method2.Solution().containsDuplicate(nums);
    }

    /**
     * 解法 1 · 排序
     * 双重循环比较任意一对元素可行，但 $n$ 较大时偏慢。相等元素在排序后必然相邻。 为此先排序，再检查相邻两项是否相等。 我们先对数组 `nums` 进行排序。 然后遍历数组，如果存在相邻两个元素相同，说明数组中存在重复元素，直接返回 `true`。 否则，遍历结束，返回 `false`。
     * 时间复杂度 O(n log n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0217.Contains%20Duplicate/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean containsDuplicate(int[] nums) {
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                for (int i = 0; i < nums.length - 1; ++i) {
                    if (nums[i] == nums[i + 1]) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 哈希表
     * 排序改变相对次序且为 $O(n log n)$。只需判定是否出现过，哈希表一次扫描即可。 元素第二次进入集合则存在重复。 遍历数组，将出现过的元素记录在哈希表 $s$ 中。若元素第二次出现时，说明数组中存在重复元素，直接返回 `true`。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0217.Contains%20Duplicate/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean containsDuplicate(int[] nums) {
                Set<Integer> s = new HashSet<>();
                for (int num : nums) {
                    if (!s.add(num)) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(217, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":217,\"name\":\"containsDuplicate\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,1]],\"expected\":true},{\"inputs\":[[1,2,3,4]],\"expected\":false},{\"inputs\":[[1,1,1,3,3,4,3,2,4,2]],\"expected\":true},{\"inputs\":[[5,-5,-5]],\"expected\":true},{\"inputs\":[[-5,-1,3]],\"expected\":false},{\"inputs\":[[5,-3,2]],\"expected\":false},{\"inputs\":[[0,0,-1,-5]],\"expected\":true},{\"inputs\":[[3,-3,3,4,-1]],\"expected\":true},{\"inputs\":[[5,-5,1,4,-3,1]],\"expected\":true},{\"inputs\":[[4,-1,-3,-3,0]],\"expected\":true},{\"inputs\":[[-1]],\"expected\":false},{\"inputs\":[[5,-5,5,1,3,4]],\"expected\":true},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0]],\"expected\":true},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5]],\"expected\":true},{\"inputs\":[[2,-4,1,0,-4,-4,3]],\"expected\":true},{\"inputs\":[[3,-5,-2,3,-4,0,2]],\"expected\":true},{\"inputs\":[[3,3,5,2,2,-5,-2]],\"expected\":true},{\"inputs\":[[-3,5]],\"expected\":false},{\"inputs\":[[5,1,-2,5,-1,-1]],\"expected\":true},{\"inputs\":[[1,5,5,2,-4,1,-3]],\"expected\":true},{\"inputs\":[[1,4,5,5]],\"expected\":true},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1]],\"expected\":true},{\"inputs\":[[1,3,4,4,-1,2]],\"expected\":true},{\"inputs\":[[4,0,0,3]],\"expected\":true},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3]],\"expected\":true},{\"inputs\":[[-2,4,3,-2,1,4]],\"expected\":true},{\"inputs\":[[1,0,-3,-4,1,-5,2]],\"expected\":true},{\"inputs\":[[3,-4,5,-5,5]],\"expected\":true},{\"inputs\":[[-1,-4,-4,-5,3]],\"expected\":true},{\"inputs\":[[-3,1,1,0]],\"expected\":true},{\"inputs\":[[4,0]],\"expected\":false},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3]],\"expected\":true},{\"inputs\":[[-3,5,-5,-5,-4,5]],\"expected\":true},{\"inputs\":[[-4,2,1,-2,4]],\"expected\":false},{\"inputs\":[[1,1,0,3,3,4,-5]],\"expected\":true}]}";
}
