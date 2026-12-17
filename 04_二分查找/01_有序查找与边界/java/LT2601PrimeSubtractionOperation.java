package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;
import java.util.Arrays;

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
 * LeetCode 2601 · 质数减法运算 / Prime Subtraction Operation · Medium
 * 配套笔记  ../LT_2601_二分查找_质数减法运算.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,9,6,10]] → true
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1003
 * https://leetcode.cn/problems/prime-subtraction-operation/
 * 预处理质数 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2601.Prime%20Subtraction%20Operation/README.md
 */
public class LT2601PrimeSubtractionOperation {
    public boolean primeSubOperation(int[] nums) {
        return new Method1.Solution().primeSubOperation(nums);
    }

    /**
     * 解法 1 · 预处理质数 + 二分查找
     * 每个位置至多减一次质数，且须使整个数组严格递增。从左向右处理时，只要当前值仍比前项大，保留越小的值就给后续留出越多选择。若对每个位置枚举全部质数， $n ≤ 1000$ 且值域不超过 $1000$，时间尚可，但需要确定扫描方向。 注意到右端 $nums[n-1]$ 越大越宽松，因此从右往左处理：当 $nums[i] ≥ nums[i+1]$ 时，必须减去一个严格大于 $nums[i]-nums[i+1]$ 且小于 $nums[i]$ 的质数，并取其中最小者，以免过度压缩左侧空间。 为此先筛出 $1000$ 以内质数表 $p$，再在 $p$ 上二分定位满足下界的最小质数。若无此类质数则不可行。 我们先预处理得到 $1000$ 以内的所有质数，记录在数组 $p$ 中。 对于数组 $nums$ 中的每个元素 $nums[i]$，我们需要找到一个质数 $p[j]$，使得 p[j] \gt nums[i] - nums[i + 1]，并且 $p[j]$ 尽可能小。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2601.Prime%20Subtraction%20Operation/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean primeSubOperation(int[] nums) {
                // 每个位置至多减一次质数，且须使整个数组严格递增。从左向右处理时，只要当前值仍比前项大，保留越小的值就给后续留出越多选择。若对每个位置枚举全部质数， n \le 1000 且值域不超过 1000，时间尚可，但需要确定扫描方向。 注意到右端 nums[n-1] 越大越宽松，因此从右往左处理：当 nums[i] \ge nums[i+1] 时，必须减去一个严格大于 nums[i]-nums[i+1] 且小于 nums[i] 的质数，并取其中最小者，以免过度压缩左侧空间。 为此先筛出 1000 以内质数表 p，再在 p 上二分定位满足下界的最小质数。若无此类质数则不可行。
                List<Integer> p = new ArrayList<>();
                for (int i = 2; i <= 1000; ++i) {
                    boolean ok = true;
                    for (int j : p) {
                        if (i % j == 0) {
                            ok = false;
                            break;
                        }
                    }
                    if (ok) {
                        // 1. 样例 1 中，观察本行执行后 p 的变化（节选）  [2] → [2,3] → [2,3,5] → [2,3,5,7]。
                        p.add(i);
                    }
                }
                int n = nums.length;
                for (int i = n - 2; i >= 0; --i) {
                    if (nums[i] < nums[i + 1]) {
                        continue;
                    }
                    int j = search(p, nums[i] - nums[i + 1]);
                    if (j == p.size() || p.get(j) >= nums[i]) {
                        return false;
                    }
                    nums[i] -= p.get(j);
                }
                return true;
            }

            private int search(List<Integer> nums, int x) {
                int l = 0, r = nums.size();
                while (l < r) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (nums.get(mid) > x) {
                        // 3. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 4. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }


    /**
     * 解法 2 · 前置知识：二分查找
     * 见【周赛 338】，从 3:00 开始。 见【基础算法精讲 04】。 见【周赛 326】，从 9:58 开始。 设 $pre$ 是上一个减完后的数字，$x=nums[i]$ 为当前数字。 设 $p$ 是满足 $x-p>pre$ 的最大质数，换言之，$p$ 是小于 $x-pre$ 的最大质数，这可以预处理质数列表后，用二分查找得到。
     * 时间复杂度：O(nlog U)，其中 n 为 nums 的长度，U 为 1000 以内的质数个数。 空间复杂度：O(1)。忽略预处理的空间，仅用到若干额外变量。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/338/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            private final static int MX = 1000;
            private final static int[] primes = new int[169];

            static {
                var np = new boolean[MX + 1];
                int pi = 1; // primes[0] = 0 避免二分越界
                for (int i = 2; i <= MX; ++i)
                    if (!np[i]) {
                        primes[pi++] = i; // 预处理质数列表
                        for (int j = i; j <= MX / i; ++j)
                            np[i * j] = true;
                    }
            }

            public boolean primeSubOperation(int[] nums) {
                int pre = 0;
                for (int x : nums) {
                    if (x <= pre) return false;
                    int j = lowerBound(primes, x - pre);
                    pre = x - primes[j - 1]; // 减去 < x-pre 的最大质数
                }
                return true;
            }

            // 见 https://www.bilibili.com/video/BV1AP41137w7/
            private int lowerBound(int[] nums, int target) {
                int left = -1, right = nums.length; // 开区间 (left, right)
                while (left + 1 < right) { // 区间不为空
                    // 循环不变量：
                    // nums[left] < target
                    // nums[right] >= target
                    int mid = (left + right) >>> 1;
                    // 边界自测  令 nums[mid] 恰好等于 target，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (nums[mid] < target)
                        left = mid; // 范围缩小到 (mid, right)
                    else
                        right = mid; // 范围缩小到 (left, mid)
                }
                return right;
            }
        }
    }


    /**
     * 解法 3 · 二分查找
     * 与首解相比，省去递归调用。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。
     * 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2601_2700/s2601_prime_subtraction_operation/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private int[] primesUntil(int n) {
                if (n < 2) {
                    return new int[0];
                }
                int[] primes = new int[200];
                boolean[] composite = new boolean[n + 1];
                primes[0] = 2;
                int added = 1;
                int i = 3;
                while (i <= n) {
                    if (composite[i]) {
                        i += 2;
                        continue;
                    }
                    primes[added++] = i;
                    int j = i * i;
                    while (j <= n) {
                        composite[j] = true;
                        j += i;
                    }
                    i += 2;
                }
                return Arrays.copyOf(primes, added);
            }

            public boolean primeSubOperation(int[] nums) {
                int max = 0;
                for (int n : nums) {
                    // 1. max 是滚动维护的历史最大值。新候选 n 不能改进时保留原值。
                    max = Math.max(max, n);
                }
                int[] primes = primesUntil(max);
                int prev = 0;
                for (int n : nums) {
                    // 2. 样例 1 中，观察本行执行后 pos 的变化（节选）  1 → 3 → 1 → -4。
                    int pos = Arrays.binarySearch(primes, n - prev - 1);
                    if (pos == -1 && n <= prev) {
                        return false;
                    }
                    final int index;
                    if (pos == -1) {
                        index = 0;
                    } else {
                        index = pos < 0 ? primes[-pos - 2] : primes[pos];
                    }
                    prev = n - index;
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2601, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2601,\"name\":\"primeSubOperation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,9,6,10]],\"expected\":true},{\"inputs\":[[6,8,11,12]],\"expected\":true},{\"inputs\":[[5,8,3]],\"expected\":false}]}";
}
