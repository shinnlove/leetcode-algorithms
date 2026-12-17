package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.List;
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
 * LeetCode 599 · 两个列表的最小索引总和 / Minimum Index Sum of Two Lists · Easy
 * 配套笔记  ../LT_0599_数组与哈希_两个列表的最小索引总和.md
 * 手算样例 2（参数列表 → 参考结果）  [["Shogun","Tapioca Express","Burger King","KFC"],["KFC","Shogun","Burger King"]] → ["Shogun"]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1651
 * https://leetcode.cn/problems/minimum-index-sum-of-two-lists/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0599.Minimum%20Index%20Sum%20of%20Two%20Lists/README.md
 */
public class LT0599MinimumIndexSumOfTwoLists {
    public String[] findRestaurant(String[] list1, String[] list2) {
        return new Method1.Solution().findRestaurant(list1, list2);
    }

    /**
     * 解法 1 · 哈希表
     * 先从 list2[i] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
     * 两列表的共同字符串中，下标和最小的全部留下。对每个共同串扫描另一表求下标是 $O(nm)$。 把 $list2$ 做成「字符串 → 下标」哈希表，扫 $list1$ 时查表得到下标和。维护当前最小和，相等则追加，更小则重置答案。一次哈希后线性扫描。
     * 两组字符串数量 n,m。计入散列字符串长度时，期望时间 O(字符串总长度)，索引 O(n+m)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0599.Minimum%20Index%20Sum%20of%20Two%20Lists/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String[] findRestaurant(String[] list1, String[] list2) {
                Map<String, Integer> d = new HashMap<>();
                for (int i = 0; i < list2.length; ++i) {
                    d.put(list2[i], i);
                }
                List<String> ans = new ArrayList<>();
                int mi = 1 << 30;
                for (int i = 0; i < list1.length; ++i) {
                    if (d.containsKey(list1[i])) {
                        int j = d.get(list1[i]);
                        if (i + j < mi) {
                            mi = i + j;
                            ans.clear();
                            ans.add(list1[i]);
                        } else if (i + j == mi) {
                            ans.add(list1[i]);
                        }
                    }
                }
                return ans.toArray(new String[0]);
            }
        }
    }


    /**
     * 解法 2 · 哈希计数
     * 先从 list1[i] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
     * 时间 O(m + n), 其中 m = ／list1／ · max(／list1[i]／) and n = ／list2／ · max(／list2[i]／)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/599.%20Minimum%20Index%20Sum%20of%20Two%20Lists
     */
    public static class Method2 {
        public static class Solution {
          public String[] findRestaurant(String[] list1, String[] list2) {
            List<String> ans = new LinkedList<>();
            Map<String, Integer> restaurantToIndex = new HashMap<>();
            // 给 minSum 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
            int minSum = Integer.MAX_VALUE;

            for (int i = 0; i < list1.length; ++i)
              restaurantToIndex.put(list1[i], i);

            for (int i = 0; i < list2.length; ++i) {
              final String restaurant = list2[i];
              if (restaurantToIndex.containsKey(restaurant)) {
                final int sum = restaurantToIndex.get(restaurant) + i;
                if (sum < minSum) {
                  minSum = sum;
                  ans.clear();
                  ans.add(restaurant);
                } else if (sum == minSum) {
                  ans.add(restaurant);
                }
              }
            }

            return ans.toArray(new String[0]);
          }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0501_0600/s0599_minimum_index_sum_of_two_lists/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public String[] findRestaurant(String[] list1, String[] list2) {
                int min = 1000000;
                Map<String, Integer> hm = new HashMap<>();
                List<String> result = new ArrayList<>();
                fillMap(list1, hm);
                // find min value
                for (int i = 0; i < list2.length; i++) {
                    if (hm.containsKey(list2[i])) {
                        int value = hm.get(list2[i]) + i;
                        // a new min value was found
                        // 1. 边界自测  令 value 恰好等于 min，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if (value < min) {
                            min = value;
                            // Clean the arraylist
                            result.clear();
                            // add new min value
                            result.add(list2[i]);
                        } else if (value == min) {
                            result.add(list2[i]);
                        }
                    }
                }
                return result.toArray(new String[result.size()]);
            }

            public void fillMap(String[] a, Map<String, Integer> hm) {
                for (int i = 0; i < a.length; i++) {
                    // 2. 样例 1 中，观察本行执行后 hm 的变化（节选）  {"Shogun":0} → {"Tapioca Express":1,"Shogun":0}。
                    hm.put(a[i], i);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(599, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":599,\"name\":\"findRestaurant\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"Shogun\",\"Tapioca Express\",\"Burger King\",\"KFC\"],[\"Piatti\",\"The Grill at Torrey Pines\",\"Hungry Hunter Steakhouse\",\"Shogun\"]],\"expected\":[\"Shogun\"]},{\"inputs\":[[\"Shogun\",\"Tapioca Express\",\"Burger King\",\"KFC\"],[\"KFC\",\"Shogun\",\"Burger King\"]],\"expected\":[\"Shogun\"]},{\"inputs\":[[\"happy\",\"sad\",\"good\"],[\"sad\",\"happy\",\"good\"]],\"expected\":[\"sad\",\"happy\"]}]}";
}
