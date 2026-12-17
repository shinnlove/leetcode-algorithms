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
 * LeetCode 1389 · 按既定顺序创建目标数组 / Create Target Array in the Given Order · Easy
 * 配套笔记  ../LT_1389_数组与哈希_按既定顺序创建目标数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,2,3,4],[0,1,2,2,1]] → [0,4,1,3,2]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1673
 * https://leetcode.cn/problems/create-target-array-in-the-given-order/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1389.Create%20Target%20Array%20in%20the%20Given%20Order/README.md
 */
public class LT1389CreateTargetArrayInTheGivenOrder {
    public int[] createTargetArray(int[] nums, int[] index) {
        return new Method1.Solution().createTargetArray(nums, index);
    }

    /**
     * 解法 1 · 模拟
     * 按 $index[i]$ 把 $nums[i]$ 插入目标数组，题面保证下标合法。 $n ≤ 100$，直接 $insert$ 即可，每次插入把后续元素右移。
     * 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1389.Create%20Target%20Array%20in%20the%20Given%20Order/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] createTargetArray(int[] nums, int[] index) {
                int n = nums.length;
                List<Integer> target = new ArrayList<>();
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 target 的变化（节选）  [0] → [0,1] → [0,1,2] → [0,1,3,2]。
                    target.add(index[i], nums[i]);
                }
                // return target.stream().mapToInt(i -> i).toArray();
                int[] ans = new int[n];
                for (int i = 0; i < n; ++i) {
                    ans[i] = target.get(i);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1389, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1389,\"name\":\"createTargetArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,2,3,4],[0,1,2,2,1]],\"expected\":[0,4,1,3,2]},{\"inputs\":[[1,2,3,4,0],[0,1,2,3,0]],\"expected\":[0,1,2,3,4]},{\"inputs\":[[1],[0]],\"expected\":[1]}]}";
}
