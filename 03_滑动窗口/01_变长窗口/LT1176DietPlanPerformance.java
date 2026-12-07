package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 1176 · 健身计划评估 / Diet Plan Performance · Easy
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1956
 * https://leetcode.cn/problems/diet-plan-performance/
 * 前缀和、滑动窗口、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1176.Diet%20Plan%20Performance/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/diet-plan-performance.md
 */
public class LT1176DietPlanPerformance {
    public int dietPlanPerformance(int[] calories, int k, int lower, int upper) {
        return new Method1.Solution().dietPlanPerformance(calories, k, lower, upper);
    }

    public int dietPlanPerformanceV2(int[] calories, int k, int lower, int upper) {
        return new Method2.Solution().dietPlanPerformance(calories, k, lower, upper);
    }

    public int dietPlanPerformanceV3(int[] calories, int k, int lower, int upper) {
        return new Method3.Solution().dietPlanPerformance(calories, k, lower, upper);
    }

    /**
     * 解法 1 · 前缀和
     * 连续 $k$ 天热量与上下界比较后加减分。前缀和使任意窗口和 $s[i+k]-s[i]$ 为 $O(1)$，枚举起点即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 calories 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1176.Diet%20Plan%20Performance/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int dietPlanPerformance(int[] calories, int k, int lower, int upper) {
                int n = calories.length;
                int[] s = new int[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + calories[i];
                }
                int ans = 0;
                for (int i = 0; i < n - k + 1; ++i) {
                    int t = s[i + k] - s[i];
                    if (t < lower) {
                        --ans;
                    } else if (t > upper) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 滑动窗口
     * 方法一额外使用 $O(n)$ 前缀数组。定长窗口只需维护当前和：右端加入、左端减去，空间降为常数，判定规则不变。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 calories 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1176.Diet%20Plan%20Performance/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int dietPlanPerformance(int[] calories, int k, int lower, int upper) {
                int s = 0, n = calories.length;
                for (int i = 0; i < k; ++i) {
                    s += calories[i];
                }
                int ans = 0;
                if (s < lower) {
                    --ans;
                } else if (s > upper) {
                    ++ans;
                }
                for (int i = k; i < n; ++i) {
                    s += calories[i] - calories[i - k];
                    if (s < lower) {
                        --ans;
                    } else if (s > upper) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * 完整实现位于本题的 Java 文件。返回处 `return res` 给出了这一版最终取值的位置。
     * 时间: O(n * k) 空间: O(1) extra space.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/diet-plan-performance.md
     */
    public static class Method3 {
        public static class Solution {
            public int dietPlanPerformance(int[] calories, int k, int lower, int upper) {
                int res = 0;
                for (int i = 0; i + k <= calories.length; i++) {
                    int total = 0;
                    for (int j = i; j < i + k; j++) {
                        total += calories[j];
                    }
                    if (total < lower) {
                        res--;
                    } else if (total > upper) {
                        res++;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1176, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1176,\"name\":\"dietPlanPerformance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5],1,3,3],\"expected\":0},{\"inputs\":[[3,2],2,0,1],\"expected\":1},{\"inputs\":[[6,5,0,0],2,1,5],\"expected\":0}]}";
}
