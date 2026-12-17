package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 3524 · 求出数组的 X 值 I / Find X Value of Array I · Medium
 * 配套笔记  ../LT_3524_动态规划_求出数组的_X_值_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5],3] → [9,2,4]
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1337
 * https://leetcode.cn/problems/find-x-value-of-array-i/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3524.Find%20X%20Value%20of%20Array%20I/README.md
 */
public class LT3524FindXValueOfArrayI {
    public long[] resultArray(int[] nums, int k) {
        return new Method1.Solution().resultArray(nums, k);
    }

    /**
     * 解法 1 · 动态规划
     * 去掉前缀与后缀后剩下一段子数组，问乘积模 $k$ 等于各余数的子数组个数。 $n ≤ 10^5$ 而 $k ≤ 5$，应对余数做 DP 而非枚举子数组。 令 $f[i][r]$ 为以 $i$ 结尾、乘积模 $k$ 为 $r$ 的个数，由 $f[i-1]$ 乘上 $nums[i]$ 转移，并加上只含 $nums[i]$ 的新段。按余数累加即得 $result$。
     * 时间复杂度 O(nk)，空间复杂度 O(k)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3524.Find%20X%20Value%20of%20Array%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long[] resultArray(int[] nums, int k) {
                long[] ans = new long[k];
                long[] f = new long[k];
                for (int x : nums) {
                    long[] g = new long[k];
                    for (int r = 0; r < k; ++r) {
                        g[(int) (1L * r * x % k)] += f[r];
                    }
                    g[x % k] += 1;
                    for (int r = 0; r < k; ++r) {
                        ans[r] += g[r];
                    }
                    // 样例 1 中，观察本行执行后 f 的变化（节选）  [0,1,0] → [0,0,2] → [3,0,0] → [3,1,0]。
                    f = g;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3524, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3524,\"name\":\"resultArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],3],\"expected\":[9,2,4]},{\"inputs\":[[1,2,4,8,16,32],4],\"expected\":[18,1,2,0]},{\"inputs\":[[1,1,2,1,1],2],\"expected\":[9,6]}]}";
}
