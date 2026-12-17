package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 259 · 较小的三数之和 / 3Sum Smaller · Medium
 * 配套笔记  ../LT_0259_双指针_较小的三数之和.md
 * 手算样例 1（参数列表 → 参考结果）  [[-2,0,1,3],2] → 2
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1176
 * https://leetcode.cn/problems/3sum-smaller/
 * 排序 + 双指针 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0259.3Sum%20Smaller/README.md
 */
public class LT02593sumSmaller {
    public int threeSumSmaller(int[] nums, int target) {
        return new Method1.Solution().threeSumSmaller(nums, target);
    }

    /**
     * 解法 1 · 排序 + 双指针 + 枚举
     * 三元组顺序无关，可先排序。固定最小下标 $i$ 后，在右侧用双指针统计和小于 $target$ 的对数。 若 $nums[i]+nums[j]+nums[k]<target$，则 $j$ 与 $(j,k]$ 中每个 $k'$ 都合法，一次加上 $k-j$ 并右移 $j$；否则左移 $k$。
     * 时间复杂度 O(n^2)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0259.3Sum%20Smaller/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int threeSumSmaller(int[] nums, int target) {
                // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(nums);
                int ans = 0, n = nums.length;
                for (int i = 0; i + 2 < n; ++i) {
                    int j = i + 1, k = n - 1;
                    while (j < k) {
                        int x = nums[i] + nums[j] + nums[k];
                        if (x < target) {
                            // 2. 本轮对 ans 的贡献是 k - j。手推时保留累加前后的两个值，检查是否多算了一次。
                            ans += k - j;
                            ++j;
                        } else {
                            --k;
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(259, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":259,\"name\":\"threeSumSmaller\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-2,0,1,3],2],\"expected\":2},{\"inputs\":[[],0],\"expected\":0},{\"inputs\":[[0],0],\"expected\":0}]}";
}
