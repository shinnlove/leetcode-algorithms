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
 * LeetCode 3637 · 三段式数组 I / Trionic Array I · Easy
 * 01_数组与哈希 / 01_查找与计数 · 全局 #873
 * https://leetcode.cn/problems/trionic-array-i/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3637.Trionic%20Array%20I/README.md
 */
public class LT3637TrionicArrayI {
    public boolean isTrionic(int[] nums) {
        return new Method1.Solution().isTrionic(nums);
    }

    /**
     * 解法 1 · 一次遍历
     * 三段式要求严格升、严格降、再严格升，三段均非空。分段检查比枚举两个峰谷更直接。 指针 $p$ 走完第一段上升，若停在起点则失败。 $q$ 接着走下降，若未移动或已到末尾则缺少中段或末段。 最后继续上升，必须恰好走到 $n-1$。一次遍历同时验证三段的存在性与严格性。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3637.Trionic%20Array%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isTrionic(int[] nums) {
                int n = nums.length;
                int p = 0;
                while (p < n - 2 && nums[p] < nums[p + 1]) {
                    p++;
                }
                if (p == 0) {
                    return false;
                }
                int q = p;
                while (q < n - 1 && nums[q] > nums[q + 1]) {
                    q++;
                }
                if (q == p || q == n - 1) {
                    return false;
                }
                while (q < n - 1 && nums[q] < nums[q + 1]) {
                    q++;
                }
                return q == n - 1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3637, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3637,\"name\":\"isTrionic\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,5,4,2,6]],\"expected\":true},{\"inputs\":[[2,1,3]],\"expected\":false}]}";
}
