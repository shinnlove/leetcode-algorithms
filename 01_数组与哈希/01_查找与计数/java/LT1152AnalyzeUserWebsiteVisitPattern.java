package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.ArrayList;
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
 * LeetCode 1152 · 用户网站访问行为分析 / Analyze User Website Visit Pattern · Medium
 * 配套笔记  ../LT_1152_数组与哈希_用户网站访问行为分析.md
 * 手算样例 2（参数列表 → 参考结果）  [["ua","ua","ua","ub","ub","ub"],[1,2,3,4,5,6],["a","b","a","a","b","c"]] → ["a","b","a"]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1042
 * https://leetcode.cn/problems/analyze-user-website-visit-pattern/
 * 哈希表 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1152.Analyze%20User%20Website%20Visit%20Pattern/README.md
 */
public class LT1152AnalyzeUserWebsiteVisitPattern {
    public List<String> mostVisitedPattern(String[] username, int[] timestamp, String[] website) {
        return new Method1.Solution().mostVisitedPattern(username, timestamp, website);
    }

    /**
     * 解法 1 · 哈希表 + 排序
     * 模式按时间顺序的三元组计，同一用户的相同三元组只贡献一次，再在用户间累加。先按时间排序并按用户收集访问序列，对每人枚举有序三下标得到去重三元组，用计数器统计后按次数降序、字典序升序取第一条。 我们先用哈希表 $d$ 记录每个用户访问的网站，然后遍历 $d$，对于每个用户，我们枚举其访问的所有三元组，统计去重三元组的出现次数，最后遍历所有三元组，返回出现次数最多的、字典序最小的三元组。
     * 时间复杂度 O(n^3)，空间复杂度 O(n^3)。其中 n 是 username 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1152.Analyze%20User%20Website%20Visit%20Pattern/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> mostVisitedPattern(String[] username, int[] timestamp, String[] website) {
                // 模式按时间顺序的三元组计，同一用户的相同三元组只贡献一次，再在用户间累加。先按时间排序并按用户收集访问序列，对每人枚举有序三下标得到去重三元组，用计数器统计后按次数降序、字典序升序取第一条。
                Map<String, List<Node>> d = new HashMap<>();
                int n = username.length;
                for (int i = 0; i < n; ++i) {
                    // 1. 样例 1 中，观察本行执行后 user 的变化（节选）  "joe" → "joe" → "joe" → "james"。
                    String user = username[i];
                    int ts = timestamp[i];
                    String site = website[i];
                    // 2. 只有第一次遇到键 user 才创建并写入 d，后续操作都复用同一份值。
                    d.computeIfAbsent(user, k -> new ArrayList<>()).add(new Node(user, ts, site));
                }
                Map<String, Integer> cnt = new HashMap<>();
                for (List<Node> sites : d.values()) {
                    int m = sites.size();
                    Set<String> s = new HashSet<>();
                    if (m > 2) {
                        Collections.sort(sites, (a, b) -> a.ts - b.ts);
                        for (int i = 0; i < m - 2; ++i) {
                            // 3. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                            for (int j = i + 1; j < m - 1; ++j) {
                                for (int k = j + 1; k < m; ++k) {
                                    s.add(sites.get(i).site + "," + sites.get(j).site + ","
                                        + sites.get(k).site);
                                }
                            }
                        }
                    }
                    for (String t : s) {
                        // 4. 查 cnt 时，键 t 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        cnt.put(t, cnt.getOrDefault(t, 0) + 1);
                    }
                }
                int mx = 0;
                String t = "";
                for (Map.Entry<String,Integer> e : cnt.entrySet()) {
                    if (mx < e.getValue() || (mx == e.getValue() && e.getKey().compareTo(t) < 0)) {
                        mx = e.getValue();
                        t = e.getKey();
                    }
                }
                return Arrays.asList(t.split(","));
            }
        }

        public static class Node {
            String user;
            int ts;
            String site;

            Node(String user, int ts, String site) {
                this.user = user;
                this.ts = ts;
                this.site = site;
            }
        }
    }


    /**
     * 解法 2 · 哈希表、哈希集合
     * 按操作计，时间 O(L+H log(M+1)+K)。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1152.java
     */
    public static class Method2 {
        public static class Solution {
        public List<String> mostVisitedPattern(
                String[] username, int[] timestamp, String[] website) {
            Map<String, TreeMap<Integer, String>> userToSiteMap = new HashMap<>();
            for (int i = 0; i < username.length; i++) {
                if (!userToSiteMap.containsKey(username[i])) {
                    userToSiteMap.put(username[i], new TreeMap<>());
                }
                TreeMap<Integer, String> timeToSiteMap = userToSiteMap.get(username[i]);
                timeToSiteMap.put(timestamp[i], website[i]);
                userToSiteMap.put(username[i], timeToSiteMap);
            }
            Map<String, Integer> sequenceCountMap = new HashMap<>();
            for (String user : userToSiteMap.keySet()) {
                TreeMap<Integer, String> timeToSiteMap = userToSiteMap.get(user);
                if (timeToSiteMap.size() < 3) {
                    continue;
                } else {
                    List<Integer> times = new ArrayList<>();
                    for (int time : timeToSiteMap.keySet()) {
                        // 1. 样例 1 中，观察本行执行后 times 的变化（节选）  [1] → [1,2] → [1,2,3] → [4]。
                        times.add(time);
                    }
                    List<String> allSequences = formAllSequences(times, timeToSiteMap);
                    Set<String> encounteredSequence = new HashSet<>();
                    for (String sequence : allSequences) {
                        if (encounteredSequence.add(sequence)) {
                            sequenceCountMap.put(
                                    // 2. 查 sequenceCountMap 时，键 sequence 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                                    sequence, sequenceCountMap.getOrDefault(sequence, 0) + 1);
                        }
                    }
                }
            }
            List<String> mostVisitedPattern = new ArrayList<>();
            int count = 0;
            String result = null;
            for (String sequence : sequenceCountMap.keySet()) {
                if (sequenceCountMap.get(sequence) > count) {
                    result = sequence;
                    count = sequenceCountMap.get(sequence);
                } else if (count == sequenceCountMap.get(sequence)) {
                    if (sequence.compareTo(result) < 0) {
                        result = sequence;
                    }
                }
            }
            for (String site : result.split("->")) {
                mostVisitedPattern.add(site);
            }
            return mostVisitedPattern;
        }

        private List<String> formAllSequences(
                List<Integer> times, TreeMap<Integer, String> timeToSiteMap) {
            List<String> result = new ArrayList<>();
            for (int i = 0; i < times.size() - 2; i++) {
                // 3. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                for (int j = i + 1; j < times.size() - 1; j++) {
                    for (int k = j + 1; k < times.size(); k++) {
                        result.add(
                                timeToSiteMap.get(times.get(i))
                                        + "->"
                                        + timeToSiteMap.get(times.get(j))
                                        + "->"
                                        + timeToSiteMap.get(times.get(k)));
                    }
                }
            }
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1152, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1152,\"name\":\"mostVisitedPattern\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"joe\",\"joe\",\"joe\",\"james\",\"james\",\"james\",\"james\",\"mary\",\"mary\",\"mary\"],[1,2,3,4,5,6,7,8,9,10],[\"home\",\"about\",\"career\",\"home\",\"cart\",\"maps\",\"home\",\"home\",\"about\",\"career\"]],\"expected\":[\"home\",\"about\",\"career\"]},{\"inputs\":[[\"ua\",\"ua\",\"ua\",\"ub\",\"ub\",\"ub\"],[1,2,3,4,5,6],[\"a\",\"b\",\"a\",\"a\",\"b\",\"c\"]],\"expected\":[\"a\",\"b\",\"a\"]}]}";
}
