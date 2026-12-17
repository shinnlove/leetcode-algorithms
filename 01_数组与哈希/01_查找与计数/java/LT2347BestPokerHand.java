package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.Set;
import java.util.HashSet;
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
 * LeetCode 2347 · 最好的扑克手牌 / Best Poker Hand · Easy
 * 配套笔记  ../LT_2347_数组与哈希_最好的扑克手牌.md
 * 手算样例 1（参数列表 → 参考结果）  [[13,2,3,1,9],["a","a","a","a","a"]] → "Flush"
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1807
 * https://leetcode.cn/problems/best-poker-hand/
 * 计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2347.Best%20Poker%20Hand/README.md
 */
public class LT2347BestPokerHand {
    public String bestHand(int[] ranks, char[] suits) {
        return new Method1.Solution().bestHand(ranks, suits);
    }

    /**
     * 解法 1 · 计数
     * 五张牌判定同花、三条、对子或高牌，按优先级只返回一种。牌数固定，计数即可。 先看花色是否全同；再用点数频次判断是否存在 $≥ 3$ 或恰好 $2$。都不满足则为高牌。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 ranks 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2347.Best%20Poker%20Hand/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String bestHand(int[] ranks, char[] suits) {
                boolean flush = true;
                for (int i = 1; i < 5 && flush; ++i) {
                    flush = suits[i] == suits[i - 1];
                }
                if (flush) {
                    return "Flush";
                }
                int[] cnt = new int[14];
                boolean pair = false;
                for (int x : ranks) {
                    if (++cnt[x] == 3) {
                        return "Three of a Kind";
                    }
                    pair = pair || cnt[x] == 2;
                }
                return pair ? "Pair" : "High Card";
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2301_2400/s2347_best_poker_hand/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public String bestHand(int[] ranks, char[] suits) {
                HashMap<Character, Integer> map = new HashMap<>();
                for (char suit : suits) {
                    if (map.containsKey(suit)) {
                        // 样例 1 中，观察本行执行后 map 的变化（节选）  {a:2} → {a:3} → {a:4} → {a:5}。
                        map.put(suit, map.get(suit) + 1);
                        if (map.get(suit) == 5) {
                            return "Flush";
                        }
                    } else {
                        map.put(suit, 1);
                    }
                }
                String s = "";
                HashMap<Integer, Integer> map2 = new HashMap<>();
                for (int rank : ranks) {
                    if (map2.containsKey(rank)) {
                        map2.put(rank, map2.get(rank) + 1);
                        if (map2.get(rank) == 2) {
                            s = "Pair";
                        } else if (map2.get(rank) == 3) {
                            s = "Three of a Kind";
                            return s;
                        }
                    } else {
                        map2.put(rank, 1);
                    }
                }
                return s.isEmpty() ? "High Card" : s;
            }
        }
    }

    /**
     * 解法 3 · 哈希表、哈希集合
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2347.java
     */
    public static class Method3 {
        public static class Solution {
        public String bestHand(int[] ranks, char[] suits) {
            Set<Character> set = new HashSet<>();
            for (char c : suits) {
                set.add(c);
            }
            if (set.size() == 1) {
                return "Flush";
            }
            Map<Integer, Integer> map = new HashMap<>();
            for (int i : ranks) {
                // 查 map 时，键 i 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(i, map.getOrDefault(i, 0) + 1);
            }
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue() >= 3) {
                    return "Three of a Kind";
                }
            }
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue() == 2) {
                    return "Pair";
                }
            }
            return "High Card";
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2347, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2347,\"name\":\"bestHand\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[13,2,3,1,9],[\"a\",\"a\",\"a\",\"a\",\"a\"]],\"expected\":\"Flush\"},{\"inputs\":[[4,4,2,4,4],[\"d\",\"a\",\"a\",\"b\",\"c\"]],\"expected\":\"Three of a Kind\"},{\"inputs\":[[10,10,2,12,9],[\"a\",\"b\",\"c\",\"a\",\"d\"]],\"expected\":\"Pair\"}]}";
}
