package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.List;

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
 * LeetCode 3349 · 检测相邻递增子数组 I / Adjacent Increasing Subarrays Detection I · Easy
 * 配套笔记  ../LT_3349_数组与哈希_检测相邻递增子数组_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,5,7,8,9,2,3,4,3,1],3] → true
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1223
 * https://leetcode.cn/problems/adjacent-increasing-subarrays-detection-i/
 * 一次遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3349.Adjacent%20Increasing%20Subarrays%20Detection%20I/README.md
 */
public class LT3349AdjacentIncreasingSubarraysDetectionI {
    public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
        return new Method1.Solution().hasIncreasingSubarrays(nums, k);
    }

    /**
     * 解法 1 · 一次遍历
     * 要判断是否存在两个相邻、长度均为 $k$ 的严格递增段。 $n ≤ 100$，枚举起点可行，一次扫描也能直接得到最大可行 $k$。 相邻两段要么来自同一段递增被从中切开（长度为 $⌊ cur/2 ⌋$），要么来自两段紧邻递增的较短者 $min(pre,cur)$。 在递增断裂处更新这两种候选，最后看最大值是否至少为 $k$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3349.Adjacent%20Increasing%20Subarrays%20Detection%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
                int mx = 0, pre = 0, cur = 0;
                int n = nums.size();
                for (int i = 0; i < n; ++i) {
                    ++cur;
                    if (i == n - 1 || nums.get(i) >= nums.get(i + 1)) {
                        // 样例 1 中，观察本行执行后 mx 的变化（节选）  2 → 3 → 3 → 3。
                        mx = Math.max(mx, Math.max(cur / 2, Math.min(pre, cur)));
                        pre = cur;
                        cur = 0;
                    }
                }
                return mx >= k;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3349_adjacent_increasing_subarrays_detection_i/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean hasIncreasingSubarrays(List<Integer> nums, int k) {
                int l = nums.size();
                if (l < k * 2) {
                    return false;
                }
                for (int i = 0; i < l - 2 * k + 1; i++) {
                    if (check(i, k, nums) && check(i + k, k, nums)) {
                        return true;
                    }
                }
                return false;
            }

            private boolean check(int p, int k, List<Integer> nums) {
                for (int i = p; i < p + k - 1; i++) {
                    if (nums.get(i) >= nums.get(i + 1)) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3349, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3349,\"name\":\"hasIncreasingSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,5,7,8,9,2,3,4,3,1],3],\"expected\":true},{\"inputs\":[[1,2,3,4,4,4,4,5,6,7],5],\"expected\":false}]}";
}
