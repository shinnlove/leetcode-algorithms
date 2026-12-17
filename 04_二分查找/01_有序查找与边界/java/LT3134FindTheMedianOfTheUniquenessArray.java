package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 3134 · 找出唯一性数组的中位数 / Find the Median of the Uniqueness Array · Hard
 * 配套笔记  ../LT_3134_二分查找_找出唯一性数组的中位数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 1
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1908
 * https://leetcode.cn/problems/find-the-median-of-the-uniqueness-array/
 * 二分查找 + 双指针、提示 1：二分答案
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3134.Find%20the%20Median%20of%20the%20Uniqueness%20Array/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/395/d/README.md
 */
public class LT3134FindTheMedianOfTheUniquenessArray {
    public int medianOfUniquenessArray(int[] nums) {
        return new Method1.Solution().medianOfUniquenessArray(nums);
    }

    public int medianOfUniquenessArrayV2(int[] nums) {
        return new Method2.Solution().medianOfUniquenessArray(nums);
    }

    /**
     * 解法 1 · 二分查找 + 双指针
     * 唯一性数组含全部 $O(n^2)$ 个子数组的不同元素个数，显式构造后再取中位数不可行。 子数组不同元素个数 $≤ x$ 的个数随 $x$ 单调，中位数即第一个使该个数达到一半的 $x$。滑动窗口可在线性时间内统计「不同元素 $≤ mx$」的子数组数。 因此对 $x$ 二分，窗口右端纳入新值，当种类超过 $mx$ 时左端右移，累加 $r-l+1$。个数达到 $⌈ m/2⌉$ 即合法。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3134.Find%20the%20Median%20of%20the%20Uniqueness%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            private long m;
            private int[] nums;

            public int medianOfUniquenessArray(int[] nums) {
                int n = nums.length;
                this.nums = nums;
                m = (1L + n) * n / 2;
                int l = 0, r = n;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    if (check(mid)) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l;
            }

            private boolean check(int mx) {
                Map<Integer, Integer> cnt = new HashMap<>();
                long k = 0;
                for (int l = 0, r = 0; r < nums.length; ++r) {
                    int x = nums[r];
                    // 4. 样例 1 中，观察本行执行后 cnt 的变化（节选）  {1:1} → {1:1,2:1} → {2:1,3:1} → {1:1}。
                    cnt.merge(x, 1, Integer::sum);
                    while (cnt.size() > mx) {
                        int y = nums[l++];
                        if (cnt.merge(y, -1, Integer::sum) == 0) {
                            cnt.remove(y);
                        }
                    }
                    k += r - l + 1;
                    if (k >= (m + 1) / 2) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 提示 1：二分答案
     * $nums$ 的唯一性数组有多少个？也就是 $nums$ 的非空连续子数组的个数。 长为 $n$ 的子数组有 $1$ 个，长为 $n-1$ 的子数组有 $2$ 个，……，长为 $1$ 的子数组有 $n$ 个。 所有一共有 $m = 1+2+… +n = \dfrac{n(n+1)}{2}$ 个非空连续子数组。 这 $m$ 个子数组，对应着 $m$ 个 $\text{distinct}$ 值。 中位数是这 $m$ 个数中的第 $$ k = ≤ft⌈\dfrac{m}{2}\right⌉ = ≤ft⌊\dfrac{m+1}{2}\right⌋ $$ 小。例如 $m=4$ 时，中位数是其中第 $2$ 小元素。$m=5$ 时，中位数是其中第 $3$ 小元素。 考虑这 $m$ 个数中，小于等于某个定值 $upper$ 的数有多少个。
     * 时间复杂度：O(nlog n)，其中 n 为 nums 的长度。二分 O(log n) 次，每次会跑一个 O(n) 的滑动窗口。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/395/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int medianOfUniquenessArray(int[] nums) {
                int n = nums.length;
                long k = ((long) n * (n + 1) / 2 + 1) / 2;
                int left = 0;
                int right = n;
                while (left + 1 < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) / 2;
                    if (check(nums, mid, k)) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        left = mid;
                    }
                }
                return right;
            }

            private boolean check(int[] nums, int upper, long k) {
                long cnt = 0;
                int l = 0;
                HashMap<Integer, Integer> freq = new HashMap<>();
                for (int r = 0; r < nums.length; r++) {
                    // 3. freq 用 nums[r] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    freq.merge(nums[r], 1, Integer::sum); // 移入右端点
                    while (freq.size() > upper) { // 窗口内元素过多
                        int out = nums[l++];
                        if (freq.merge(out, -1, Integer::sum) == 0) { // 移出左端点
                            freq.remove(out);
                        }
                    }
                    cnt += r - l + 1; // 右端点固定为 r 时，有 r-l+1 个合法左端点
                    if (cnt >= k) {
                        return true;
                    }
                }
                return false;
            }
        }
    }


    /**
     * 解法 3 · 二分查找、计数表
     * 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3101_3200/s3134_find_the_median_of_the_uniqueness_array/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int medianOfUniquenessArray(int[] nums) {
                int max = 0;
                for (int x : nums) {
                    // 1. max 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    max = Math.max(max, x);
                }
                int n = nums.length;
                long k = ((long) n * (n + 1) / 2 + 1) / 2;
                int left = 0;
                int right = n / 2;
                while (left <= right) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = left + right >> 1;
                    if (check(nums, max, mid, k)) {
                        right = mid - 1;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                return left;
            }

            private boolean check(int[] nums, int max, int target, long k) {
                long count = 0;
                int distinct = 0;
                int n = nums.length;
                int left = 0;
                int right = 0;
                int[] freq = new int[max + 1];
                while (right < n) {
                    int x = nums[right++];
                    if (++freq[x] == 1) {
                        // 4. 样例 1 中，观察本行执行后 distinct 的变化（节选）  1 → 1 → 1 → 1。
                        distinct++;
                    }
                    while (distinct > target) {
                        x = nums[left++];
                        if (--freq[x] == 0) {
                            distinct--;
                        }
                    }
                    count += right - left;
                    if (count >= k) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3134, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3134,\"name\":\"medianOfUniquenessArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":1},{\"inputs\":[[3,4,3,4,5]],\"expected\":2},{\"inputs\":[[4,3,5,4]],\"expected\":2}]}";
}
