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
 * LeetCode 3005 · 最大频率元素计数 / Count Elements With Maximum Frequency · Easy
 * 01_数组与哈希 / 01_查找与计数 · 全局 #841
 * https://leetcode.cn/problems/count-elements-with-maximum-frequency/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3005.Count%20Elements%20With%20Maximum%20Frequency/README.md
 */
public class LT3005CountElementsWithMaximumFrequency {
    public int maxFrequencyElements(int[] nums) {
        return new Method1.Solution().maxFrequencyElements(nums);
    }

    /**
     * 解法 1 · 计数
     * $n ≤ 100$，统计频次后按定义求和即可。需要的是「达到最高频次的那些元素的频次之和」，而非这样的元素种类数。 先得到每个值的出现次数，再取最大值 $mx$，最后把所有等于 $mx$ 的次数相加。 一次计数、一次扫描最大值即可，哈希表或数组均可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3005.Count%20Elements%20With%20Maximum%20Frequency/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxFrequencyElements(int[] nums) {
                int[] cnt = new int[101];
                for (int x : nums) {
                    ++cnt[x];
                }
                int ans = 0, mx = -1;
                for (int x : cnt) {
                    if (mx < x) {
                        mx = x;
                        ans = x;
                    } else if (mx == x) {
                        ans += x;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 遍历 $nums$，同时用哈希表统计每个元素的出现次数，并维护出现次数的最大值 $maxCnt$： - 如果出现次数 $c > maxCnt$，那么更新 $maxCnt=c$，答案 $ans = c$。 - 如果出现次数 $c = maxCnt$，那么答案增加 $c$。
     * 时间复杂度：O(n)，其中 n 是 nums 的长度。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/380/a/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int maxFrequencyElements(int[] nums) {
                Map<Integer, Integer> cnt = new HashMap<>(); // 更快的写法见【Java 数组】
                int maxCnt = 0;
                int ans = 0;
                for (int x : nums) {
                    int c = cnt.merge(x, 1, Integer::sum); // c = ++cnt[x]
                    if (c > maxCnt) {
                        ans = maxCnt = c;
                    } else if (c == maxCnt) {
                        ans += c;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3005, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3005,\"name\":\"maxFrequencyElements\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,2,3,1,4]],\"expected\":4},{\"inputs\":[[1,2,3,4,5]],\"expected\":5}]}";
}
