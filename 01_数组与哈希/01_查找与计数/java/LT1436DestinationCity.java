package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 1436 · 旅行终点站 / Destination City · Easy
 * 配套笔记  ../LT_1436_数组与哈希_旅行终点站.md
 * 手算样例 1（参数列表 → 参考结果）  [[["London","New York"],["New York","Lima"],["Lima","Sao Paulo"]]] → "Sao Paulo"
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1343
 * https://leetcode.cn/problems/destination-city/
 * 哈希表、哈希集合、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1436.Destination%20City/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/destination-city.md
 */
public class LT1436DestinationCity {
    public String destCity(List<List<String>> paths) {
        return new Method1.Solution().destCity(paths);
    }

    public String destCityV2(List<List<String>> paths) {
        return new Method2.Solution().destCity(paths);
    }

    public String destCityV3(List<List<String>> paths) {
        return new Method3.Solution().destCity(paths);
    }

    /**
     * 解法 1 · 哈希表
     * 路径构成一条从某城出发、终点不再出发的链。 $n≤ 100$，把所有起点放入集合，再找不在集合中的终点，即为唯一汇点。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 paths 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1436.Destination%20City/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String destCity(List<List<String>> paths) {
                Set<String> s = new HashSet<>();
                for (var p : paths) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  ["London"] → ["New York","London"] → ["New York","Lima","London"]。
                    s.add(p.get(0));
                }
                for (int i = 0;; ++i) {
                    var b = paths.get(i).get(1);
                    if (!s.contains(b)) {
                        return b;
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 哈希集合
     * Instead of checking each destination against all starting points in O(n) time, we can store all starting cities in a hash set for O(1) lookup. Any destination city that is not in the set of starting cities must be the final destination.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/destination-city.md
     */
    public static class Method2 {
        public static class Solution {
            public String destCity(List<List<String>> paths) {
                Set<String> s = new HashSet<>();
                for (List<String> p : paths) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  ["London"] → ["New York","London"] → ["New York","Lima","London"]。
                    s.add(p.get(0));
                }

                for (List<String> p : paths) {
                    if (!s.contains(p.get(1))) {
                        return p.get(1);
                    }
                }
                return "";
            }
        }
    }

    /**
     * 解法 3 · 枚举所有候选
     * The destination city is a city that appears as an endpoint but never as a starting point in any path. For each destination in the paths, we can check whether it ever appears as a starting city. The city that never starts a path is our answer.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/destination-city.md
     */
    public static class Method3 {
        public static class Solution {
            public String destCity(List<List<String>> paths) {
                for (int i = 0; i < paths.size(); i++) {
                    boolean flag = true;
                    for (int j = 0; j < paths.size(); j++) {
                        if (paths.get(i).get(1).equals(paths.get(j).get(0))) {
                            flag = false;
                            break;
                        }
                    }
                    if (flag) {
                        return paths.get(i).get(1);
                    }
                }
                return "";
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1436, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1436,\"name\":\"destCity\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"London\",\"New York\"],[\"New York\",\"Lima\"],[\"Lima\",\"Sao Paulo\"]]],\"expected\":\"Sao Paulo\"},{\"inputs\":[[[\"B\",\"C\"],[\"D\",\"B\"],[\"C\",\"A\"]]],\"expected\":\"A\"},{\"inputs\":[[[\"A\",\"Z\"]]],\"expected\":\"Z\"}]}";
}
