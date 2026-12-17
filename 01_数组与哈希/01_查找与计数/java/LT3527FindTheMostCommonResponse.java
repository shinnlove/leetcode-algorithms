package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.List;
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
 * LeetCode 3527 · 找到最常见的回答 / Find the Most Common Response · Medium
 * 配套笔记  ../LT_3527_数组与哈希_找到最常见的回答.md
 * 手算样例 1（参数列表 → 参考结果）  [[["good","ok","good","ok"],["ok","bad","good","ok","ok"],["good"],["bad"]]] → "good"
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1942
 * https://leetcode.cn/problems/find-the-most-common-response/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3527.Find%20the%20Most%20Common%20Response/README.md
 */
public class LT3527FindTheMostCommonResponse {
    public String findCommonResponse(List<List<String>> responses) {
        return new Method1.Solution().findCommonResponse(responses);
    }

    /**
     * 解法 1 · 哈希表
     * 同一天的重复回答只计一次，跨天统计出现次数，再取次数最大且字典序最小者。 对每天先用集合去重，再用哈希表累加；最后一遍扫描比较次数与字典序。总长度线性。
     * 时间复杂度 O(L)，空间复杂度 O(L)。其中 L 是所有回答的总长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3527.Find%20the%20Most%20Common%20Response/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String findCommonResponse(List<List<String>> responses) {
                Map<String, Integer> cnt = new HashMap<>();
                for (var ws : responses) {
                    Set<String> s = new HashSet<>();
                    for (var w : ws) {
                        if (s.add(w)) {
                            // 1. cnt 用 w 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                            cnt.merge(w, 1, Integer::sum);
                        }
                    }
                }
                String ans = responses.get(0).get(0);
                for (var e : cnt.entrySet()) {
                    // 2. 样例 1 中，观察本行执行后 w 的变化（节选）  "bad" → "ok" → "good"。
                    String w = e.getKey();
                    int v = e.getValue();
                    if (cnt.get(ans) < v || (cnt.get(ans) == v && w.compareTo(ans) < 0)) {
                        ans = w;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3527_find_the_most_common_response/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private boolean compareStrings(String str1, String str2) {
                int n = str1.length();
                int m = str2.length();
                int i = 0;
                int j = 0;
                while (i < n && j < m) {
                    if (str1.charAt(i) < str2.charAt(j)) {
                        return true;
                    } else if (str1.charAt(i) > str2.charAt(j)) {
                        return false;
                    }
                    i++;
                    j++;
                }
                return n < m;
            }

            public String findCommonResponse(List<List<String>> responses) {
                int n = responses.size();
                Map<String, int[]> mp = new HashMap<>();
                String ans = responses.get(0).get(0);
                int maxFreq = 0;
                for (int row = 0; row < n; row++) {
                    int m = responses.get(row).size();
                    for (int col = 0; col < m; col++) {
                        // 1. 样例 1 中，观察本行执行后 resp 的变化（节选）  "good" → "ok" → "good" → "ok"。
                        String resp = responses.get(row).get(col);
                        int[] arr = mp.getOrDefault(resp, new int[] {0, -1});
                        if (arr[1] != row) {
                            // 2. arr 以 0 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                            arr[0]++;
                            arr[1] = row;
                            mp.put(resp, arr);
                        }
                        if (arr[0] > maxFreq
                                || !ans.equals(resp) && arr[0] == maxFreq && compareStrings(resp, ans)) {
                            ans = resp;
                            maxFreq = arr[0];
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3527, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3527,\"name\":\"findCommonResponse\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"good\",\"ok\",\"good\",\"ok\"],[\"ok\",\"bad\",\"good\",\"ok\",\"ok\"],[\"good\"],[\"bad\"]]],\"expected\":\"good\"},{\"inputs\":[[[\"good\",\"ok\",\"good\"],[\"ok\",\"bad\"],[\"bad\",\"notsure\"],[\"great\",\"good\"]]],\"expected\":\"bad\"}]}";
}
