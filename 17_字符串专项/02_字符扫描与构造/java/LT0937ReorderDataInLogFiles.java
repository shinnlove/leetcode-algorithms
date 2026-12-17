package com.shinnlove.springall.algorithm.leetcode.string_17.parsing;
import java.util.TreeMap;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 937 · 重新排列日志文件 / Reorder Data in Log Files · Medium
 * 配套笔记  ../LT_0937_字符串专项_重新排列日志文件.md
 * 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
 * 17_字符串专项 / 02_字符扫描与构造 · 全局 #1364
 * https://leetcode.cn/problems/reorder-data-in-log-files/
 * 自定义排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0937.Reorder%20Data%20in%20Log%20Files/README.md
 */
public class LT0937ReorderDataInLogFiles {
    public String[] reorderLogFiles(String[] logs) {
        return new Method1.Solution().reorderLogFiles(logs);
    }

    /**
     * 解法 1 · 自定义排序
     * 字母日志按内容再按标识符排序，数字日志保持原相对顺序且整体在后。用稳定的自定义键：字母日志键为 $(0,content,id)$，数字日志键为 $(1,)$，一次排序即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是日志的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0937.Reorder%20Data%20in%20Log%20Files/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String[] reorderLogFiles(String[] logs) {
                Arrays.sort(logs, (log1, log2) -> {
                    String[] split1 = log1.split(" ", 2);
                    String[] split2 = log2.split(" ", 2);

                    // 样例 1 中，观察本行执行后 isLetter1 的变化（节选）  true → false → false → true。
                    boolean isLetter1 = Character.isLetter(split1[1].charAt(0));
                    boolean isLetter2 = Character.isLetter(split2[1].charAt(0));

                    if (isLetter1 && isLetter2) {
                        int cmp = split1[1].compareTo(split2[1]);
                        if (cmp != 0) {
                            return cmp;
                        }
                        return split1[0].compareTo(split2[0]);
                    }

                    return isLetter1 ? -1 : (isLetter2 ? 1 : 0);
                });

                return logs;
            }
        }
    }


    /**
     * 解法 2 · 有序集合
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_937.java
     */
    public static class Method2 {
        public static class Solution {
        public String[] reorderLogFiles(String[] logs) {
            TreeMap<String, String> letterLogMap = new TreeMap<>();
            List<String> digitLogList = new ArrayList<>();
            for (String log : logs) {
                int firstSpaceIndex = log.indexOf(' ');
                // 样例 1 中，观察本行执行后 id 的变化（节选）  "dig1" → "let1" → "dig2" → "let2"。
                String id = log.substring(0, firstSpaceIndex);
                if (Character.isAlphabetic(log.charAt(firstSpaceIndex + 1))) {
                    String key = log.substring(firstSpaceIndex + 1) + id;
                    letterLogMap.put(key, log);
                } else {
                    digitLogList.add(log);
                }
            }
            String[] reorderedLogs = new String[logs.length];
            int i = 0;
            for (String key : letterLogMap.keySet()) {
                reorderedLogs[i++] = letterLogMap.get(key);
            }
            for (String log : digitLogList) {
                reorderedLogs[i++] = log;
            }
            return reorderedLogs;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(937, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":937,\"name\":\"reorderLogFiles\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"dig1 8 1 5 1\",\"let1 art can\",\"dig2 3 6\",\"let2 own kit dig\",\"let3 art zero\"]],\"expected\":[\"let1 art can\",\"let3 art zero\",\"let2 own kit dig\",\"dig1 8 1 5 1\",\"dig2 3 6\"]},{\"inputs\":[[\"a1 9 2 3 1\",\"g1 act car\",\"zo4 4 7\",\"ab1 off key dog\",\"a8 act zoo\"]],\"expected\":[\"g1 act car\",\"a8 act zoo\",\"ab1 off key dog\",\"a1 9 2 3 1\",\"zo4 4 7\"]}]}";
}
