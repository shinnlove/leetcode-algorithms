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
 * LeetCode 374 · 猜数字大小 / Guess Number Higher or Lower · Easy
 * 配套笔记  ../LT_0374_二分查找_猜数字大小.md
 * 通过外部比较 API 缩小范围。
 * 手算样例 1（参数列表 → 参考结果）  [10,6] → 6
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #238
 * https://leetcode.cn/problems/guess-number-higher-or-lower/
 * 二分查找、二分查找、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0374.Guess%20Number%20Higher%20or%20Lower/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/374.%20Guess%20Number%20Higher%20or%20Lower
 */
public class LT0374GuessNumberHigherOrLower {
    public int guessNumber(int n) {
        return new Method1.Solution().guessNumber(n);
    }

    public int guessNumberV2(int n) {
        return new Method2.Solution().guessNumber(n);
    }

    /**
     * 解法 1 · 二分查找
     * 在 $[1,n]$ 中猜数， $guess$ 告诉偏大或偏小。线性试探最坏 $n$ 次。有序区间上标准二分。 找第一个使 $guess(x)≤ 0$ 的 $x$，即所猜之数。代码把比较键写成 $-guess(x)$，用 `bisect` 一次完成。 我们在区间 $[1,..n]$ 进行二分查找，找到第一个满足 $guess(x)≤ 0$ 的数，即为答案。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为题目给定的上限。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0374.Guess%20Number%20Higher%20or%20Lower/README.md
     */
    public static class Method1 {
        /**
         * Forward declaration of guess API.
         * @param  num   your guess
         * @return 	     -1 if num is lower than the guess number
         *			      1 if num is higher than the guess number
         *               otherwise return 0
         * int guess(int num);
         */

        public static class Solution extends GuessGame {
            public int guessNumber(int n) {
                int left = 1, right = n;
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >>> 1;
                    if (guess(mid) <= 0) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }

    /**
     * 解法 2 · 二分查找、双指针
     * 时间 O(log n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/374.%20Guess%20Number%20Higher%20or%20Lower
     */
    public static class Method2 {
        /**
         * Forward declaration of guess API.
         * (The problem description is not clear, so I translate it into follows.)
         *
         * @param traget num
         *        guess num
         *
         * @return -1 if guess num >  target num
         *          0 if guess num == target num
         *          1 if guess num <  target num
         */

        public static class Solution extends GuessGame {
          public int guessNumber(int n) {
            int l = 1;
            int r = n;

            // Find the first guess number that >= the target number
            while (l < r) {
              final int m = l + (r - l) / 2;
              if (guess(m) <= 0) // -1, 0
                r = m;
              else
                // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1;
            }

            return l;
          }
        }
    }


    /**
     * 解法 3 · 线性扫描
     * The simplest approach is to try every number from `1` to `n` until we find the correct one. Each guess tells us whether we hit the target. While guaranteed to work, this method is slow for large `n` since we might need to check every single number.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/guess-number-higher-or-lower.md
     */
    public static class Method3 {
        /**
         * Forward declaration of guess API.
         * @param  num   your guess
         * @return        -1 if num is higher than the picked number
         *                 1 if num is lower than the picked number
         *               otherwise return 0
         * int guess(int num);
         */

        public static class Solution extends GuessGame {
            public int guessNumber(int n) {
                for (int num = 1; num <= n; num++) {
                    if (guess(num) == 0) return num;
                }
                return n;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(374, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":374,\"name\":\"guessNumber\",\"systemdesign\":false,\"examples\":[{\"inputs\":[10,6],\"expected\":6},{\"inputs\":[1,1],\"expected\":1},{\"inputs\":[2,1],\"expected\":1}]}";
}
