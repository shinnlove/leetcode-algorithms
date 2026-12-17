package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.List;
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
 * LeetCode 539 · 最小时间差 / Minimum Time Difference · Medium
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1355
 * https://leetcode.cn/problems/minimum-time-difference/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0539.Minimum%20Time%20Difference/README.md
 */
public class LT0539MinimumTimeDifference {
    public int findMinDifference(List<String> timePoints) {
        return new Method1.Solution().findMinDifference(timePoints);
    }

    /**
     * 解法 1 · 排序
     * 最小时间差出现在排序后的相邻时刻，还要比较「最后一个与第一个跨午夜」的差。时刻只有 $1440$ 种，点数超过 $1440$ 必有重复，差为 $0$。 化成分钟后排序，再把首元素加 $1440$ 接到末尾，相邻差的最小值即为答案。排序决定总复杂度。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为时间点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0539.Minimum%20Time%20Difference/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMinDifference(List<String> timePoints) {
                if (timePoints.size() > 1440) {
                    return 0;
                }
                int n = timePoints.size();
                int[] nums = new int[n + 1];
                for (int i = 0; i < n; ++i) {
                    String[] t = timePoints.get(i).split(":");
                    nums[i] = Integer.parseInt(t[0]) * 60 + Integer.parseInt(t[1]);
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums, 0, n);
                nums[n] = nums[0] + 1440;
                int ans = 1 << 30;
                for (int i = 1; i <= n; ++i) {
                    ans = Math.min(ans, nums[i] - nums[i - 1]);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 代码使用递归调用。与首解相比，省去位集合。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0501_0600/s0539_minimum_time_difference/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int findMinDifference(List<String> timePoints) {
                if (timePoints.size() < 300) {
                    return smallInputSize(timePoints);
                }
                return largeInputSize(timePoints);
            }

            private int largeInputSize(List<String> timePoints) {
                boolean[] times = new boolean[60 * 24];
                for (String time : timePoints) {
                    int hours = Integer.parseInt(time.substring(0, 2));
                    int minutes = Integer.parseInt(time.substring(3, 5));
                    if (times[hours * 60 + minutes]) {
                        return 0;
                    }
                    times[hours * 60 + minutes] = true;
                }
                int prev = -1;
                int min = 60 * 24;
                for (int i = 0; i < (times.length + times.length / 2); i++) {
                    if (i < times.length) {
                        if (times[i] && prev == -1) {
                            prev = i;
                        } else if (times[i]) {
                            min = Math.min(min, i - prev);
                            prev = i;
                        }
                    } else {
                        if (times[i - times.length] && prev == -1) {
                            prev = i;
                        } else if (times[i - times.length]) {
                            min = Math.min(min, i - prev);
                            prev = i;
                        }
                    }
                }
                return min;
            }

            private int smallInputSize(List<String> timePoints) {
                int[] times = new int[timePoints.size()];
                int j = 0;
                for (String time : timePoints) {
                    int hours = Integer.parseInt(time.substring(0, 2));
                    int minutes = Integer.parseInt(time.substring(3, 5));
                    times[j++] = hours * 60 + minutes;
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(times);
                int min = 60 * 24;
                for (int i = 1; i <= times.length; i++) {
                    if (i == times.length) {
                        min = Math.min(min, (times[0] + 60 * 24) - times[times.length - 1]);
                    } else {
                        min = Math.min(min, times[i] - times[i - 1]);
                    }
                    if (min == 0) {
                        return 0;
                    }
                }
                return min;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(539, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":539,\"name\":\"findMinDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"23:59\",\"00:00\"]],\"expected\":1},{\"inputs\":[[\"00:00\",\"23:59\",\"00:00\"]],\"expected\":0}]}";
}
