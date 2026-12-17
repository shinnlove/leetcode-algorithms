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
 * LeetCode 744 · 寻找比目标字母大的最小字母 / Find Smallest Letter Greater Than Target · Easy
 * 配套笔记  ../LT_0744_二分查找_寻找比目标字母大的最小字母.md
 * 手算样例 1（参数列表 → 参考结果）  [["c","f","j"],"a"] → "c"
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #640
 * https://leetcode.cn/problems/find-smallest-letter-greater-than-target/
 * 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0744.Find%20Smallest%20Letter%20Greater%20Than%20Target/README.md
 */
public class LT0744FindSmallestLetterGreaterThanTarget {
    public char nextGreatestLetter(char[] letters, char target) {
        return new Method1.Solution().nextGreatestLetter(letters, target);
    }

    /**
     * 解法 1 · 二分查找
     * 在非递减的字母数组中找严格大于 $target$ 的最小字符，并环形回到开头。 $n≤ 10^4$，有序故可二分。 这是上界查找：第一个大于目标的位置。若该位置等于 $n$，则应取 $letters[0]$，对下标取模即可。 对码值做 $bisect\_right$，返回 $letters[i\bmod n]$。时间 $O(log n)$。 由于 $letters$ 是按照非递减顺序排序的，所以我们可以使用二分查找来找到大于 $target$ 的最小字符。 我们定义二分查找的左边界 $l = 0$，右边界 $r = n$。对于每一次二分查找，我们计算中间位置 $mid = (l + r) / 2$，如果 $letters[mid] > target$，则说明我们需要在左半部分继续查找，即 $r = mid$；否则我们需要在右半部分继续查找，即 $l = mid + 1$。 最后我们返回 $letters[l \bmod n]$ 即可。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是 letters 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0744.Find%20Smallest%20Letter%20Greater%20Than%20Target/README.md
     */
    public static class Method1 {
        public static class Solution {
            public char nextGreatestLetter(char[] letters, char target) {
                int i = Arrays.binarySearch(letters, (char) (target + 1));
                i = i < 0 ? -i - 1 : i;
                return letters[i % letters.length];
            }
        }
    }


    /**
     * 解法 2 · 双指针
     * 排序数组中的上界二分 O(log n)，线性扫描 O(n)，额外 O(1)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0701_0800/s0744_find_smallest_letter_greater_than_target/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public char nextGreatestLetter(char[] letters, char target) {
                int start = 0;
                // 1. end 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int end = letters.length - 1;
                // If target is greater than last element return first element of the array.
                if (letters[letters.length - 1] <= target) {
                    return letters[start];
                }
                while (start < end) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = start + (end - start) / 2;
                    if (letters[mid] <= target) {
                        start = mid + 1;
                    } else {
                        // 3. 样例 1 中，观察本行执行后 end 的变化（节选）  1 → 0。
                        end = mid;
                    }
                }
                return letters[start];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(744, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":744,\"name\":\"nextGreatestLetter\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"c\",\"f\",\"j\"],\"a\"],\"expected\":\"c\"},{\"inputs\":[[\"c\",\"f\",\"j\"],\"c\"],\"expected\":\"f\"},{\"inputs\":[[\"x\",\"x\",\"y\",\"y\"],\"z\"],\"expected\":\"x\"}]}";
}
