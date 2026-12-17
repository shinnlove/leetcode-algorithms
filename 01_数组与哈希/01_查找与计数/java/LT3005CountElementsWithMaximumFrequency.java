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
 * 配套笔记  ../LT_3005_数组与哈希_最大频率元素计数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,2,3,1,4]] → 4
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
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
                    // 1. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt[x];
                }
                int ans = 0, mx = -1;
                for (int x : cnt) {
                    if (mx < x) {
                        // 2. 样例 1 中，观察本行执行后 mx 的变化（节选）  0 → 2。
                        mx = x;
                        ans = x;
                    } else if (mx == x) {
                        // 3. 本轮对 ans 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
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
                    // 1. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    int c = cnt.merge(x, 1, Integer::sum); // c = ++cnt[x]
                    if (c > maxCnt) {
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2。
                        ans = maxCnt = c;
                    } else if (c == maxCnt) {
                        // 3. 本轮对 ans 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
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
