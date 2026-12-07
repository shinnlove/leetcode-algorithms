package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.List;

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
 * LeetCode 1743 · 从相邻元素对还原数组 / Restore the Array From Adjacent Pairs · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1086
 * https://leetcode.cn/problems/restore-the-array-from-adjacent-pairs/
 * 哈希表、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1743.Restore%20the%20Array%20From%20Adjacent%20Pairs/README.md
 */
public class LT1743RestoreTheArrayFromAdjacentPairs {
    public int[] restoreArray(int[][] adjacentPairs) {
        return new Method1.Solution().restoreArray(adjacentPairs);
    }

    public int[] restoreArrayV2(int[][] adjacentPairs) {
        return new Method2.Solution().restoreArray(adjacentPairs);
    }

    /**
     * 解法 1 · 哈希表
     * 相邻对构成一条路径图，两端度数为 $1$。从任一端点沿邻接顺序走即可还原。 建无向邻接表，找到度为 $1$ 的点作为 $ans[0]$，其唯一邻居为 $ans[1]$。之后每个位置取邻居中不等于再前一个的那个。
     * 时间复杂度 O(n)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1743.Restore%20the%20Array%20From%20Adjacent%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] restoreArray(int[][] adjacentPairs) {
                int n = adjacentPairs.length + 1;
                Map<Integer, List<Integer>> g = new HashMap<>();
                for (int[] e : adjacentPairs) {
                    int a = e[0], b = e[1];
                    g.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
                    g.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
                }
                int[] ans = new int[n];
                for (Map.Entry<Integer, List<Integer>> entry : g.entrySet()) {
                    if (entry.getValue().size() == 1) {
                        ans[0] = entry.getKey();
                        ans[1] = entry.getValue().get(0);
                        break;
                    }
                }
                for (int i = 2; i < n; ++i) {
                    List<Integer> v = g.get(ans[i - 1]);
                    ans[i] = v.get(1) == ans[i - 2] ? v.get(0) : v.get(1);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 方法一按线性邻接递推。也可用 DFS 从度为 $1$ 的端点沿边深入，访问顺序即为还原数组，适合写成递归。
     * n 个元素形成一条路径。建邻接表并沿路径访问，期望时间 O(n)，空间 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1743.Restore%20the%20Array%20From%20Adjacent%20Pairs/README.md
     */
    public static class Method2 {
        public static class Solution {
            private Map<Integer, List<Integer>> g = new HashMap<>();
            private int[] ans;

            public int[] restoreArray(int[][] adjacentPairs) {
                for (var e : adjacentPairs) {
                    int a = e[0], b = e[1];
                    g.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
                    g.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
                }
                int n = adjacentPairs.length + 1;
                ans = new int[n];
                for (var e : g.entrySet()) {
                    if (e.getValue().size() == 1) {
                        dfs(e.getKey(), 1000000, 0);
                        break;
                    }
                }
                return ans;
            }

            private void dfs(int i, int fa, int k) {
                ans[k++] = i;
                for (int j : g.get(i)) {
                    if (j != fa) {
                        dfs(j, i, k);
                    }
                }
            }
        }
    }


    /**
     * 解法 3 · 哈希表、哈希集合
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1743.java
     */
    public static class Method3 {
        public static class Solution {
        public int[] restoreArray(int[][] adjacentPairs) {
            Map<Integer, Integer> map = new HashMap<>();
            Map<Integer, List<Integer>> map2 = new HashMap<>();
            for (int[] pair : adjacentPairs) {
                int num1 = pair[0];
                int num2 = pair[1];
                map.put(num1, map.getOrDefault(num1, 0) + 1);
                map.put(num2, map.getOrDefault(num2, 0) + 1);
                if (!map2.containsKey(num1)) {
                    map2.put(num1, new ArrayList<>());
                }
                map2.get(num1).add(num2);
                if (!map2.containsKey(num2)) {
                    map2.put(num2, new ArrayList<>());
                }
                map2.get(num2).add(num1);
            }
            int first = Integer.MAX_VALUE;
            for (int key : map.keySet()) {
                if (map.get(key) == 1) {
                    first = key;
                    break;
                }
            }
            int[] original = new int[map.size()];
            Set<Integer> set = new HashSet<>();
            original[0] = first;
            set.add(first);
            for (int i = 1; i < map.size(); i++) {
                int prev = original[i - 1];
                List<Integer> connected = map2.get(prev);
                for (int conn : connected) {
                    if (set.add(conn)) {
                        original[i] = conn;
                        break;
                    }
                }
            }
            return original;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1743, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1743,\"name\":\"restoreArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,1],[3,4],[3,2]]],\"expected\":[1,2,3,4]},{\"inputs\":[[[4,-2],[1,4],[-3,1]]],\"expected\":[-2,4,1,-3]},{\"inputs\":[[[100000,-100000]]],\"expected\":[100000,-100000]}]}";
}
