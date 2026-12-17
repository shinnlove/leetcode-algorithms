package com.shinnlove.springall.algorithm.leetcode.prefix_13.difference;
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
 * LeetCode 1854 · 人口最多的年份 / Maximum Population Year · Easy
 * 13_前后缀与差分 / 04_差分与事件累加 · 全局 #749
 * https://leetcode.cn/problems/maximum-population-year/
 * 差分数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1854.Maximum%20Population%20Year/README.md
 */
public class LT1854MaximumPopulationYear {
    public int maximumPopulation(int[][] logs) {
        return new Method1.Solution().maximumPopulation(logs);
    }

    /**
     * 解法 1 · 差分数组
     * 求存活人数最多且最早的年份，年份仅在 $[1950,2050]$。若按年枚举再扫全部人生卒， $O(C × n)$ 虽可通过，但每次都重复计数。 值域很小，用差分数组在出生年 $+1$、死亡年 $-1$，再扫一遍前缀和即可得到每年人口。记录最大前缀及其下标，加回偏移即答案。 我们注意到，年份的范围是 $[1950,..2050]$，因此我们可以将这些年份映射到一个长度为 $101$ 的数组 $d$ 中，数组的下标表示年份减去 $1950$ 的值。 接下来遍历 $logs$，对于每个人，我们将 $d[birth_i - 1950]$ 加 $1$，将 $d[death_i - 1950]$ 减 $1$。最后遍历数组 $d$，求出前缀和的最大值，即为人口最多的年份，再加上 $1950$ 即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为数组 logs 的长度；而 C 为年份的范围大小，即 2050 - 1950 + 1 = 101。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1854.Maximum%20Population%20Year/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumPopulation(int[][] logs) {
                int[] d = new int[101];
                final int offset = 1950;
                for (int[] log : logs) {
                    int a = log[0] - offset;
                    int b = log[1] - offset;
                    ++d[a];
                    --d[b];
                }
                int s = 0, mx = 0;
                int j = 0;
                for (int i = 0; i < d.length; ++i) {
                    s += d[i];
                    if (mx < s) {
                        mx = s;
                        j = i;
                    }
                }
                return j + offset;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 代码使用散列表、有序索引。 完整实现位于本题的 Java 文件。返回处 `return maxPopYear` 给出了这一版最终取值的位置。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1854.java
     */
    public static class Method2 {
        public static class Solution {
        public int maximumPopulation(int[][] logs) {
            TreeMap<Integer, Integer> map = new TreeMap<>();
            for (int[] log : logs) {
                for (int start = log[0]; start < log[1]; start++) {
                    map.put(start, map.getOrDefault(start, 0) + 1);
                }
            }
            int maxPop = 0;
            int maxPopYear = 0;
            for (int year : map.keySet()) {
                if (map.get(year) > maxPop) {
                    maxPop = map.get(year);
                    maxPopYear = year;
                }
            }
            return maxPopYear;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1854, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1854,\"name\":\"maximumPopulation\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1993,1999],[2000,2010]]],\"expected\":1993},{\"inputs\":[[[1950,1961],[1960,1971],[1970,1981]]],\"expected\":1960}]}";
}
