package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 475 · 供暖器 / Heaters · Medium
 * 04_二分查找 / 01_有序查找与边界 · 全局 #457
 * https://leetcode.cn/problems/heaters/
 * 题解实现、二分查找、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0475.Heaters/README.md
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/heaters.cpp
 */
public class LT0475Heaters {
    public int findRadius(int[] houses, int[] heaters) {
        return new Method1.Solution().findRadius(houses, heaters);
    }

    public int findRadiusV2(int[] houses, int[] heaters) {
        return new Method2.Solution().findRadius(houses, heaters);
    }

    /**
     * 解法 1 · 排序并查找最近供暖器
     * 加热器覆盖半径要覆盖所有房子，求最小半径。枚举半径再检查， $n$ 与坐标都大，但可行性关于半径单调。 排序后二分半径 $r$：双指针让每个加热器覆盖 $[h-r,h+r]$，房子落在左侧则失败，落在右侧则换下一个加热器。 房子与加热器都有序，指针只前进，一次检查是线性的。
     * 设 h、t 为房屋数和供暖器数，R 为坐标跨度。排序及二分可行性检查的保守上界 O((h+t)(log(h+t)+log(R+1)))，排序工作空间最多 O(h+t)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0475.Heaters/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findRadius(int[] houses, int[] heaters) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(houses);
                Arrays.sort(heaters);
                int left = 0, right = (int) 1e9;
                while (left < right) {
                    int mid = (left + right) >> 1;
                    if (check(houses, heaters, mid)) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }

            private boolean check(int[] houses, int[] heaters, int r) {
                int m = houses.length, n = heaters.length;
                int i = 0, j = 0;
                while (i < m) {
                    if (j >= n) {
                        return false;
                    }
                    int mi = heaters[j] - r;
                    int mx = heaters[j] + r;
                    if (houses[i] < mi) {
                        return false;
                    }
                    if (houses[i] > mx) {
                        ++j;
                    } else {
                        ++i;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 二分查找、排序
     * 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O((m + n) * logn), m is the number of the houses, n is the number of the heaters.，空间 O(1)
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_475.java
     */
    public static class Method2 {
        public static class Solution {
        // credit:
        // https://discuss.leetcode.com/topic/71460/short-and-clean-java-binary-search-solution
        public int findRadius(int[] houses, int[] heaters) {
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(heaters);
            int radius = Integer.MIN_VALUE;
            for (int house : houses) {
                int index = Arrays.binarySearch(heaters, house);
                if (index < 0) {
                    index = ~index;
                }
                int distance1 = index - 1 >= 0 ? house - heaters[index - 1] : Integer.MAX_VALUE;
                int distance2 = index < heaters.length ? heaters[index] - house : Integer.MAX_VALUE;

                radius = Math.max(radius, Math.min(distance1, distance2));
            }
            return radius;
        }

        }
    }


    /**
     * 解法 3 · 排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0401_0500/s0475_heaters/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int findRadius(int[] houses, int[] heaters) {
                int res = 0;
                int m = houses.length;
                int n = heaters.length;
                int hs = 0;
                int ht = 0;
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(houses);
                Arrays.sort(heaters);
                if (n == 1) {
                    return Math.max(Math.abs(houses[0] - heaters[0]), Math.abs(houses[m - 1] - heaters[0]));
                }
                while (hs < m && ht < n - 1) {
                    if (houses[hs] <= heaters[ht]) {
                        res = Math.max(heaters[ht] - houses[hs], res);
                        hs++;
                    } else if (houses[hs] <= heaters[ht + 1]) {
                        res =
                                Math.max(
                                        res,
                                        Math.min(houses[hs] - heaters[ht], heaters[ht + 1] - houses[hs]));
                        hs++;
                    } else {
                        ht++;
                    }
                }
                if (ht == n - 1) {
                    res = Math.max(res, houses[m - 1] - heaters[n - 1]);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(475, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":475,\"name\":\"findRadius\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],[2]],\"expected\":1},{\"inputs\":[[1,2,3,4],[1,4]],\"expected\":1},{\"inputs\":[[1,5],[2]],\"expected\":3}]}";
}
