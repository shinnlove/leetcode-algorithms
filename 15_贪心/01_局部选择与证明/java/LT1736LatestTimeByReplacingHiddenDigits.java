package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 1736 · 替换隐藏数字得到的最晚时间 / Latest Time by Replacing Hidden Digits · Easy
 * 配套笔记  ../LT_1736_贪心_替换隐藏数字得到的最晚时间.md
 * 手算样例 1（参数列表 → 参考结果）  ["2?:?0"] → "23:50"
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1889
 * https://leetcode.cn/problems/latest-time-by-replacing-hidden-digits/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1736.Latest%20Time%20by%20Replacing%20Hidden%20Digits/README.md
 */
public class LT1736LatestTimeByReplacingHiddenDigits {
    public String maximumTime(String time) {
        return new Method1.Solution().maximumTime(time);
    }

    /**
     * 解法 1 · 贪心
     * 合法时刻为 $00$:$00$ 到 $23$:$59$，要把 $?$ 换成数字使时刻尽量晚。各位约束局部，从左到右贪心取最大可行数字即可。 小时十位依赖个位是否已是 $4$– $9$；小时个位依赖十位是否为 $2$；分钟两位分别最大为 $5$ 与 $9$。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1736.Latest%20Time%20by%20Replacing%20Hidden%20Digits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String maximumTime(String time) {
                char[] t = time.toCharArray();
                if (t[0] == '?') {
                    t[0] = t[1] >= '4' && t[1] <= '9' ? '1' : '2';
                }
                if (t[1] == '?') {
                    t[1] = t[0] == '2' ? '3' : '9';
                }
                if (t[3] == '?') {
                    t[3] = '5';
                }
                if (t[4] == '?') {
                    t[4] = '9';
                }
                return new String(t);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1736, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1736,\"name\":\"maximumTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"2?:?0\"],\"expected\":\"23:50\"},{\"inputs\":[\"0?:3?\"],\"expected\":\"09:39\"},{\"inputs\":[\"1?:22\"],\"expected\":\"19:22\"}]}";
}
