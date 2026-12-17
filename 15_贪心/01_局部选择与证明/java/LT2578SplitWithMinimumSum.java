package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.Collections;
import java.util.ArrayList;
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
 * LeetCode 2578 · 最小和分割 / Split With Minimum Sum · Easy
 * 15_贪心 / 01_局部选择与证明 · 全局 #1418
 * https://leetcode.cn/problems/split-with-minimum-sum/
 * 计数 + 贪心、排序 + 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2578.Split%20With%20Minimum%20Sum/README.md
 */
public class LT2578SplitWithMinimumSum {
    public int splitNum(int num) {
        return new Method1.Solution().splitNum(num);
    }

    public int splitNumV2(int num) {
        return new Method2.Solution().splitNum(num);
    }

    /**
     * 解法 1 · 计数 + 贪心
     * 把 $num$ 的数位分成两个整数，使二者之和最小。高位应尽量小，故较小的数位应轮流放到两个数的高位。 统计 $0$– $9$ 的次数后，从小到大交替接到两个数的末尾，等价于让两个数的位数尽量接近且高位都尽量小。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为 num 的位数；而 C 为 num 中不同数字的个数，本题中 C ≤ 10。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2578.Split%20With%20Minimum%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int splitNum(int num) {
                int[] cnt = new int[10];
                int n = 0;
                for (; num > 0; num /= 10) {
                    ++cnt[num % 10];
                    ++n;
                }
                int[] ans = new int[2];
                for (int i = 0, j = 0; i < n; ++i) {
                    while (cnt[j] == 0) {
                        ++j;
                    }
                    --cnt[j];
                    ans[i & 1] = ans[i & 1] * 10 + j;
                }
                return ans[0] + ans[1];
            }
        }
    }

    /**
     * 解法 2 · 排序 + 贪心
     * 方法一用手写计数保证线性。位数至多十位，排序字符串后取偶数位与奇数位分别拼成两个整数，分配规则相同，实现更短。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为 num 的位数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2578.Split%20With%20Minimum%20Sum/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int splitNum(int num) {
                char[] s = (num + "").toCharArray();
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(s);
                int[] ans = new int[2];
                for (int i = 0; i < s.length; ++i) {
                    ans[i & 1] = ans[i & 1] * 10 + s[i] - '0';
                }
                return ans[0] + ans[1];
            }
        }
    }


    /**
     * 解法 3 · 排序
     * 代码使用排序。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2578.java
     */
    public static class Method3 {
        public static class Solution {
        public int splitNum(int num) {
            List<Integer> digits = new ArrayList<>();
            while (num != 0) {
                digits.add(num % 10);
                num /= 10;
            }
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Collections.sort(digits);
            StringBuilder nums1 = new StringBuilder();
            StringBuilder nums2 = new StringBuilder();
            for (int i = 0; i < digits.size(); i++) {
                if (nums1.length() < nums2.length()) {
                    nums1.append(digits.get(i));
                } else {
                    nums2.append(digits.get(i));
                }
            }
            return Integer.parseInt(nums1.toString()) + Integer.parseInt(nums2.toString());
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2578, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2578,\"name\":\"splitNum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4325],\"expected\":59},{\"inputs\":[687],\"expected\":75}]}";
}
