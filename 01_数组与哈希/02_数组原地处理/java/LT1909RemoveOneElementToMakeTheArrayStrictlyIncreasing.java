package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.inplace;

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
 * LeetCode 1909 · 删除一个元素使数组严格递增 / Remove One Element to Make the Array Strictly Increasing · Easy
 * 配套笔记  ../LT_1909_数组与哈希_删除一个元素使数组严格递增.md
 * 遍历：枚举删除位置再检查严格递增需要 O(n^2)。 n 通常不超过 10^3 量级时尚可，但只需删除至多一个元素，破坏点至多一处。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,10,5,7]] → true
 * 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
 * 01_数组与哈希 / 02_数组原地处理 · 全局 #1061
 * https://leetcode.cn/problems/remove-one-element-to-make-the-array-strictly-increasing/
 * 遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1909.Remove%20One%20Element%20to%20Make%20the%20Array%20Strictly%20Increasing/README.md
 */
public class LT1909RemoveOneElementToMakeTheArrayStrictlyIncreasing {
    public boolean canBeIncreasing(int[] nums) {
        return new Method1.Solution().canBeIncreasing(nums);
    }

    /**
     * 解法 1 · 遍历
     * 枚举删除位置再检查严格递增需要 $O(n^2)$。 $n$ 通常不超过 $10^3$ 量级时尚可，但只需删除至多一个元素，破坏点至多一处。 从左扫描第一个满足 $nums[i]≥ nums[i+1]$ 的下标 $i$，此后只需验证「删 $i$」或「删 $i+1$」之一能使全数组严格递增。 线性检查跳过被删下标即可，不必真的改写数组。若无破坏点，删除任一端点仍成立。 我们可以遍历数组，找到第一个不满足 $nums[i] < nums[i+1]$ 的位置 $i$，然后检查删除 $i$ 或者 $i+1$ 后的数组是否严格递增，如果是则返回 $true$，否则返回 $false$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1909.Remove%20One%20Element%20to%20Make%20the%20Array%20Strictly%20Increasing/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canBeIncreasing(int[] nums) {
                int i = 0;
                while (i + 1 < nums.length && nums[i] < nums[i + 1]) {
                    ++i;
                }
                return check(nums, i) || check(nums, i + 1);
            }

            private boolean check(int[] nums, int k) {
                int pre = 0;
                for (int i = 0; i < nums.length; ++i) {
                    if (i == k) {
                        continue;
                    }
                    // 1. 边界自测  令 pre 恰好等于 nums[i]，仍会进入这一分支。若改变比较符号，最小反例是什么？
                    if (pre >= nums[i]) {
                        return false;
                    }
                    // 2. 样例 1 中，观察本行执行后 pre 的变化（节选）  1 → 2 → 5 → 7。
                    pre = nums[i];
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1909, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1909,\"name\":\"canBeIncreasing\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,10,5,7]],\"expected\":true},{\"inputs\":[[2,3,1,2]],\"expected\":false},{\"inputs\":[[1,1,1]],\"expected\":false}]}";
}
