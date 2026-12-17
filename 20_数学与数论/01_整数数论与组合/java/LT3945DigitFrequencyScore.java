package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 3945 · 计算数字频率得分 / Digit Frequency Score · Easy
 * 配套笔记  ../LT_3945_数学与数论_计算数字频率得分.md
 * 手算样例 1（参数列表 → 参考结果）  [122] → 5
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1597
 * https://leetcode.cn/problems/digit-frequency-score/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3945.Digit%20Frequency%20Score/README.md
 */
public class LT3945DigitFrequencyScore {
    public int digitFrequencyScore(int n) {
        return new Method1.Solution().digitFrequencyScore(n);
    }

    /**
     * 解法 1 · 模拟
     * 题面将得分定义为各位数字之和。不断对 $10$ 取模并整除，累加余数即可，直至 $n$ 变为 $0$。 位数为 $O(log n)$，无需转字符串。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 log n 是数字 n 的位数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3945.Digit%20Frequency%20Score/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int digitFrequencyScore(int n) {
                int ans = 0;
                for (; n > 0; n /= 10) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  2 → 4 → 5。
                    ans += n % 10;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/fourththousand/_3945.java
     */
    public static class Method2 {
        public static class Solution {
        public int digitFrequencyScore(int n) {
            Map<Integer, Integer> map = new HashMap<>();
            while (n > 0) {
                // 1. 查 map 时，键 n % 10 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(n % 10, map.getOrDefault(n % 10, 0) + 1);
                n /= 10;
            }
            int score = 0;
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                // 2. 样例 1 中，观察本行执行后 score 的变化（节选）  1 → 5。
                score += entry.getKey() * entry.getValue();
            }
            return score;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3945, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3945,\"name\":\"digitFrequencyScore\",\"systemdesign\":false,\"examples\":[{\"inputs\":[122],\"expected\":5},{\"inputs\":[101],\"expected\":2}]}";
}
