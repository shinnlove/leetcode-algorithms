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
 * LeetCode 551 · 学生出勤记录 I / Student Attendance Record I · Easy
 * 配套笔记  ../LT_0551_字符串专项_学生出勤记录_I.md
 * 手算样例 1（参数列表 → 参考结果）  ["PPALLP"] → true
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1372
 * https://leetcode.cn/problems/student-attendance-record-i/
 * 字符串遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0551.Student%20Attendance%20Record%20I/README.md
 */
public class LT0551StudentAttendanceRecordI {
    public boolean checkRecord(String s) {
        return new Method1.Solution().checkRecord(s);
    }

    /**
     * 解法 1 · 字符串遍历
     * 合法记录至多一个 `'A'`，且不能有连续三个 `'L'`。扫描一遍计数即可，无需正则。 统计 `'A'` 的个数，并检查是否出现子串 `LLL`。两者同时满足则返回真。字符串长度不超过 $1000$，线性扫描足够。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0551.Student%20Attendance%20Record%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean checkRecord(String s) {
                return s.indexOf("A") == s.lastIndexOf("A") && !s.contains("LLL");
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(551, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":551,\"name\":\"checkRecord\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"PPALLP\"],\"expected\":true},{\"inputs\":[\"PPALLL\"],\"expected\":false}]}";
}
