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
 * LeetCode 1995 · 统计特殊四元组 / Count Special Quadruplets · Easy
 * 配套笔记  ../LT_1995_数组与哈希_统计特殊四元组.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,6]] → 1
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1674
 * https://leetcode.cn/problems/count-special-quadruplets/
 * 暴力枚举、哈希表、哈希表（枚举优化）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1995.Count%20Special%20Quadruplets/README.md
 */
public class LT1995CountSpecialQuadruplets {
    public int countQuadruplets(int[] nums) {
        return new Method1.Solution().countQuadruplets(nums);
    }

    public int countQuadrupletsV2(int[] nums) {
        return new Method2.Solution().countQuadruplets(nums);
    }

    public int countQuadrupletsV3(int[] nums) {
        return new Method3.Solution().countQuadruplets(nums);
    }

    /**
     * 解法 1 · 暴力枚举
     * $n≤ 50$，四重循环枚举 $a<b<c<d$ 并判断和式，时间可接受。
     * 若直接检查四重循环，O(n⁴) 时间、O(1) 额外空间；将差或和存入计数表后取 O(n²) 或 O(n³)，具体取决于固定的下标层数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1995.Count%20Special%20Quadruplets/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int countQuadruplets(int[] nums) {
                int ans = 0, n = nums.length;
                for (int a = 0; a < n - 3; ++a) {
                    for (int b = a + 1; b < n - 2; ++b) {
                        for (int c = b + 1; c < n - 1; ++c) {
                            for (int d = c + 1; d < n; ++d) {
                                if (nums[a] + nums[b] + nums[c] == nums[d]) {
                                    ++ans;
                                }
                            }
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希表
     * 四重循环常数偏大。从右固定 $c$，哈希统计其右侧 $d$ 的值，再枚举 $a,b$ 查询 $nums[a]+nums[b]+nums[c]$ 的出现次数，降为 $O(n^3)$。
     * 若直接检查四重循环，O(n⁴) 时间、O(1) 额外空间；将差或和存入计数表后取 O(n²) 或 O(n³)，具体取决于固定的下标层数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1995.Count%20Special%20Quadruplets/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int countQuadruplets(int[] nums) {
                int ans = 0, n = nums.length;
                int[] counter = new int[310];
                for (int c = n - 2; c > 1; --c) {
                    // counter 以 nums[c + 1] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++counter[nums[c + 1]];
                    for (int a = 0; a < c - 1; ++a) {
                        for (int b = a + 1; b < c; ++b) {
                            ans += counter[nums[a] + nums[b] + nums[c]];
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 哈希表（枚举优化）
     * 仍可再降一重：从右枚举 $b$，把所有 $d-c$（ $c=b+1$）计入哈希，再枚举 $a$ 查询 $nums[a]+nums[b]$，总时间 $O(n^2)$。
     * 若直接检查四重循环，O(n⁴) 时间、O(1) 额外空间；将差或和存入计数表后取 O(n²) 或 O(n³)，具体取决于固定的下标层数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1995.Count%20Special%20Quadruplets/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int countQuadruplets(int[] nums) {
                int ans = 0, n = nums.length;
                int[] counter = new int[310];
                for (int b = n - 3; b > 0; --b) {
                    int c = b + 1;
                    for (int d = c + 1; d < n; ++d) {
                        if (nums[d] - nums[c] >= 0) {
                            // counter 以 nums[d] - nums[c] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                            ++counter[nums[d] - nums[c]];
                        }
                    }
                    for (int a = 0; a < b; ++a) {
                        ans += counter[nums[a] + nums[b]];
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1995, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1995,\"name\":\"countQuadruplets\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,6]],\"expected\":1},{\"inputs\":[[3,3,6,4,5]],\"expected\":0},{\"inputs\":[[1,1,1,3,5]],\"expected\":4}]}";
}
