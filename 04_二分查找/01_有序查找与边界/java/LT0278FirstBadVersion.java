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
 * LeetCode 278 · 第一个错误的版本 / First Bad Version · Easy
 * 配套笔记  ../LT_0278_二分查找_第一个错误的版本.md
 * 寻找 false 到 true 的第一个位置。
 * 手算样例 1（参数列表 → 参考结果）  [5,4] → 4
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #284
 * https://leetcode.cn/problems/first-bad-version/
 * 二分查找、递归 二分查找、迭代 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0278.First%20Bad%20Version/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-bad-version.md
 */
public class LT0278FirstBadVersion {
    public int firstBadVersion(int n) {
        return new Method1.Solution().firstBadVersion(n);
    }

    public int firstBadVersionV2(int n) {
        return new Method2.Solution().firstBadVersion(n);
    }

    public int firstBadVersionV3(int n) {
        return new Method3.Solution().firstBadVersion(n);
    }

    /**
     * 解法 1 · 二分查找
     * 版本一旦变坏则之后全坏，具有单调性。对 $isBadVersion(mid)$ 为真则答案在左侧含 $mid$，否则在右侧。 二分收缩到 $l=r$ 即为第一个坏版本。 我们定义二分查找的左边界 $l = 1$，右边界 $r = n$。 当 $l < r$ 时，我们计算中间位置 $mid = ≤ft⌊ \frac{l + r}{2} \right⌋$，然后调用 `isBadVersion(mid)` 接口，如果返回 $true$，则说明第一个错误的版本在 $[l, mid]$ 之间，我们令 $r = mid$；否则第一个错误的版本在 $[mid + 1, r]$ 之间，我们令 $l = mid + 1$。 最终返回 $l$ 即可。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0278.First%20Bad%20Version/README.md
     */
    public static class Method1 {
        /* The isBadVersion API is defined in the parent class VersionControl.
              boolean isBadVersion(int version); */

        public static class Solution extends VersionControl {
            public int firstBadVersion(int n) {
                int l = 1, r = n;
                while (l < r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >>> 1;
                    if (isBadVersion(mid)) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        r = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = mid + 1;
                    }
                }
                return l;
            }
        }
    }

    /**
     * 解法 2 · 递归 二分查找
     * Since versions are sorted (all good versions come before all bad versions), we can use binary search to find the boundary between good and bad. If the middle version is bad, the first bad version is at or before the middle. If it's good, the first bad version is after the middle. This reduces our search space by half each time.
     * 时间: O(log n) 空间: O(log n) for recursion stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-bad-version.md
     */
    public static class Method2 {
        /* The isBadVersion API is defined in the parent class VersionControl.
              boolean isBadVersion(int version); */

        public static class Solution extends VersionControl {
            public int firstBadVersion(int n) {
                return helper(1, n);
            }

            private int helper(int l, int r) {
                // 边界自测  令 l 恰好等于 r，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (l > r) {
                    return l;
                }
                int m = l + (r - l) / 2;
                if (isBadVersion(m)) {
                    return helper(l, m - 1);
                } else {
                    return helper(m + 1, r);
                }
            }
        }
    }

    /**
     * 解法 3 · 迭代 二分查找
     * This is the iterative version of binary search. We maintain left and right pointers and repeatedly narrow down the search range. Each time we find a bad version, we record it as a potential answer and continue searching left for an earlier bad version.
     * 时间: O(log n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-bad-version.md
     */
    public static class Method3 {
        /* The isBadVersion API is defined in the parent class VersionControl.
              boolean isBadVersion(int version); */

        public static class Solution extends VersionControl {
            public int firstBadVersion(int n) {
                int l = 1, r = n, res = -1;
                while (l <= r) {
                    int m = l + (r - l) / 2;
                    if (isBadVersion(m)) {
                        res = m;
                        r = m - 1;
                    } else {
                        // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        l = m + 1;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(278, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":278,\"name\":\"firstBadVersion\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,4],\"expected\":4},{\"inputs\":[1,1],\"expected\":1}]}";
}
