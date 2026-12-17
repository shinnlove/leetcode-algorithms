package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.TreeMap;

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
 * LeetCode 2363 · 合并相似的物品 / Merge Similar Items · Easy
 * 配套笔记  ../LT_2363_数组与哈希_合并相似的物品.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,1],[4,5],[3,8]],[[3,1],[1,5]]] → [[1,6],[3,9],[4,5]]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1992
 * https://leetcode.cn/problems/merge-similar-items/
 * 哈希表或数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2363.Merge%20Similar%20Items/README.md
 */
public class LT2363MergeSimilarItems {
    public List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
        return new Method1.Solution().mergeSimilarItems(items1, items2);
    }

    /**
     * 解法 1 · 哈希表或数组
     * 两份清单按价值合并重量。价值范围与长度均不超过 $1000$，哈希累计后排序即可。 遍历两份 $(value,weight)$ 累加到计数器，再按价值升序输出键值对。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是 items1 和 items2 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2363.Merge%20Similar%20Items/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
                int[] cnt = new int[1010];
                for (var x : items1) {
                    cnt[x[0]] += x[1];
                }
                for (var x : items2) {
                    cnt[x[0]] += x[1];
                }
                List<List<Integer>> ans = new ArrayList<>();
                for (int i = 0; i < cnt.length; ++i) {
                    if (cnt[i] > 0) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  [[1,6]] → [[1,6],[3,9]] → [[1,6],[3,9],[4,5]]。
                        ans.add(List.of(i, cnt[i]));
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2363.java
     */
    public static class Method2 {
        public static class Solution {
        public List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
            List<List<Integer>> result = new ArrayList<>();
            TreeMap<Integer, Integer> map = new TreeMap<>();
            for (int[] item : items1) {
                // 1. 查 map 时，键 item[0] 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                map.put(item[0], map.getOrDefault(item[0], 0) + item[1]);
            }
            for (int[] item : items2) {
                // 2. 样例 1 中，观察本行执行后 map 的变化（节选）  {1:1,3:9,4:5} → {1:6,3:9,4:5}。
                map.put(item[0], map.getOrDefault(item[0], 0) + item[1]);
            }
            for (int key : map.keySet()) {
                result.add(new ArrayList<>(Arrays.asList(key, map.get(key))));
            }
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2363, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2363,\"name\":\"mergeSimilarItems\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,1],[4,5],[3,8]],[[3,1],[1,5]]],\"expected\":[[1,6],[3,9],[4,5]]},{\"inputs\":[[[1,1],[3,2],[2,3]],[[2,1],[3,2],[1,3]]],\"expected\":[[1,4],[2,4],[3,4]]},{\"inputs\":[[[1,3],[2,2]],[[7,1],[2,2],[1,4]]],\"expected\":[[1,7],[2,4],[7,1]]}]}";
}
