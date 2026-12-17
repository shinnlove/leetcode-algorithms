package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 3862 · 找出最小平衡下标 / Find the Smallest Balanced Index · Medium
 * 配套笔记  ../LT_3862_前后缀与差分_找出最小平衡下标.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,2]] → 1
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1498
 * https://leetcode.cn/problems/find-the-smallest-balanced-index/
 * 枚举、优化前、相向双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3862.Find%20the%20Smallest%20Balanced%20Index/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/492/b/README.md
 */
public class LT3862FindTheSmallestBalancedIndex {
    public int smallestBalancedIndex(int[] nums) {
        return new Method1.Solution().smallestBalancedIndex(nums);
    }

    public int smallestBalancedIndexV2(int[] nums) {
        return new Method2.Solution().smallestBalancedIndex(nums);
    }

    public int smallestBalancedIndexV3(int[] nums) {
        return new Method3.Solution().smallestBalancedIndex(nums);
    }

    /**
     * 解法 1 · 枚举
     * 平衡下标满足左侧和等于右侧积。 $n ≤ 10^5$，元素为正，右侧积随下标左移严格增大。 下标左移时左侧和减小、右侧积增大，等式至多成立一次，故存在则唯一，不必从左扫完全部位置。 自右向左维护剩余左侧和与右侧积，相等即返回；若积已不小于剩余和，其后更不可能相等。 一次逆序遍历即可判定。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3862.Find%20the%20Smallest%20Balanced%20Index/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int smallestBalancedIndex(int[] nums) {
                long s = 0, p = 1;
                for (int x : nums) {
                    // 1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += x;
                }
                for (int i = nums.length - 1; i >= 0; --i) {
                    // 2. 样例 1 中，观察本行执行后 s 的变化（节选）  3 → 2。
                    s -= nums[i];
                    if (s == p) {
                        return i;
                    }
                    if (p > Long.MAX_VALUE / nums[i]) {
                        break;
                    }
                    p *= nums[i];
                    if (p >= s) {
                        break;
                    }
                }
                return -1;
            }
        }
    }

    /**
     * 解法 2 · 优化前
     * 定义 $sum[i]$ 表示 $[0,i-1]$ 的元素和（前缀和）。特别地，$sum[0] = 0$。 定义 $mul[i]$ 表示 $[i+1,n-1]$ 的元素积（后缀积）。特别地，$mul[n-1] = 1$。 问题变成： - 寻找满足 $sum[i] = mul[i]$ 的最小的下标 $i$。 由于 $nums[i] > 0$，所以 $sum$ 是严格递增的，$mul$ 是（非严格）递减的。画出函数图像的话，至多有一个交点。 所以本题要么无解，要么恰好有一个解。 代码实现时，可以先把 $sum$ 算出来，然后倒着遍历 $nums$，同时计算 $mul$。这样做，$mul$ 可以简化成一个变量。 此外，当 $i=0$ 时，$sum[0] = 0$，$mul[0]>0$，所以 $sum[0] \ne mul[0]$。所以第二个循环只需循环到 $i=1$。
     * 时间复杂度：O(n)，其中 n 是 nums 的长度。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/492/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int smallestBalancedIndex(int[] nums) {
                int n = nums.length;
                long[] sum = new long[n]; // sum[i] 表示 [0,i-1] 之和
                for (int i = 0; i < n - 1; i++) {
                    sum[i + 1] = sum[i] + nums[i];
                }

                long mul = 1; // [i+1,n-1] 之积
                for (int i = n - 1; i > 0; i--) {
                    if (sum[i] == mul) { // [0,i-1] 之和等于 [i+1,n-1] 之积
                        return i;
                    }
                    // 如果 mul * nums[i] > sum[i-1]，那么继续向左遍历，mul 越来越大（或者不变），sum 越来越小，不可能找到答案
                    // 为避免乘法溢出，改成等价的除法
                    if (mul > sum[i - 1] / nums[i]) {
                        break;
                    }
                    mul *= nums[i];
                }
                return -1;
            }
        }
    }

    /**
     * 解法 3 · 相向双指针
     * - 时间复杂度：$O(n)$，其中 $n$ 是 $nums$ 的长度。 - 空间复杂度：$O(1)$。 左指针从 $0$ 开始，右指针从 $n-1$ 开始。 比较前缀和与后缀积的大小，谁小就移动哪边的指针（排除了一个错误答案）。 注意前缀和等于后缀积的情况。由于 $nums$ 包含 $1$： - 如果把前缀和加上 $1$，移动左指针，万一剩下的数都是 $1$，这会导致前缀和始终大于后缀积，最后返回的是 $-1$，计算错误。 - 右指针是可以移动的（排除了一个错误答案）。反证法：假设右指针是答案，由于 $nums$ 中的数都是正数，前缀和加上中间剩余的数会大于后缀积，矛盾。 所以前缀和等于后缀积的情况，要移动右指针。 优化：由于 $n≤ 10^5$ 以及 $nums[i]≤ 10^9$，所以前缀和不会超过 $10^{14}$。因此，一旦发现后缀积超过 $10^{14}$，那么后续不可能出现前缀和等于后缀积的情况，可以直接返回 $-1$。
     * 时间复杂度：O(n)，其中 n 是 nums 的长度。 空间复杂度：O(1)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/492/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int smallestBalancedIndex(int[] nums) {
                long sum = 0, mul = 1;
                // 1. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int l = 0, r = nums.length - 1;
                while (l < r) {
                    if (sum < mul) {
                        // 2. 本轮对 sum 的贡献是 nums[l++]。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += nums[l++];
                    } else {
                        if (mul > (long) 1e14 / nums[r]) {
                            return -1;
                        }
                        mul *= nums[r--];
                    }
                }
                return sum == mul ? l : -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3862, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3862,\"name\":\"smallestBalancedIndex\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,2]],\"expected\":1},{\"inputs\":[[2,8,2,2,5]],\"expected\":2},{\"inputs\":[[1]],\"expected\":-1}]}";
}
