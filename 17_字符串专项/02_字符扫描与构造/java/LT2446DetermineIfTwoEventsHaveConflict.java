package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;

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
 * LeetCode 2446 · 判断两个事件是否存在冲突 / Determine if Two Events Have Conflict · Easy
 * 配套笔记  ../LT_2446_字符串专项_判断两个事件是否存在冲突.md
 * 手算样例 1（参数列表 → 参考结果）  [["01:15","02:00"],["02:00","03:00"]] → true
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1920
 * https://leetcode.cn/problems/determine-if-two-events-have-conflict/
 * 字符串比较
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2446.Determine%20if%20Two%20Events%20Have%20Conflict/README.md
 */
public class LT2446DetermineIfTwoEventsHaveConflict {
    public boolean haveConflict(String[] event1, String[] event2) {
        return new Method1.Solution().haveConflict(event1, event2);
    }

    /**
     * 解法 1 · 字符串比较
     * 时间格式 $HH:MM$ 可直接按字符串比较。两区间无交当且仅当其一完全在另一之左，即 $event1[0]>event2[1]$ 或 $event1[1]<event2[0]$。取反即为冲突。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2446.Determine%20if%20Two%20Events%20Have%20Conflict/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean haveConflict(String[] event1, String[] event2) {
                return !(event1[0].compareTo(event2[1]) > 0 || event1[1].compareTo(event2[0]) < 0);
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2401_2500/s2446_determine_if_two_events_have_conflict/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean haveConflict(String[] event1, String[] event2) {
                int aStart = getTimeSerial(event1[0]);
                int aEnd = getTimeSerial(event1[1]);
                int bStart = getTimeSerial(event2[0]);
                int bEnd = getTimeSerial(event2[1]);
                return (bStart >= aStart && bStart <= aEnd) || (bStart <= aStart && bEnd >= aStart);
            }

            private int getTimeSerial(String timestamp) {
                int hours = 0;
                int minutes = 0;
                boolean isHours = true;
                for (int i = 0; i < timestamp.length(); i += 1) {
                    if (timestamp.charAt(i) == ':') {
                        isHours = false;
                    } else if (isHours) {
                        // 1. hours 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                        hours = hours * 10 + Character.getNumericValue(timestamp.charAt(i));
                    } else {
                        // 2. minutes 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                        minutes = minutes * 10 + Character.getNumericValue(timestamp.charAt(i));
                    }
                }
                return 60 * hours + minutes;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2446, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2446,\"name\":\"haveConflict\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"01:15\",\"02:00\"],[\"02:00\",\"03:00\"]],\"expected\":true},{\"inputs\":[[\"01:00\",\"02:00\"],[\"01:20\",\"03:00\"]],\"expected\":true},{\"inputs\":[[\"10:00\",\"11:00\"],[\"14:00\",\"15:00\"]],\"expected\":false}]}";
}
