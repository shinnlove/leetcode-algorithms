package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.inplace;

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
 * LeetCode 1184 · 公交站间的距离 / Distance Between Bus Stops · Easy
 * 配套笔记  ../LT_1184_数组与哈希_公交站间的距离.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],0,1] → 1
 * 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
 * 01_数组与哈希 / 02_数组原地处理 · 全局 #1019
 * https://leetcode.cn/problems/distance-between-bus-stops/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1184.Distance%20Between%20Bus%20Stops/README.md
 */
public class LT1184DistanceBetweenBusStops {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        return new Method1.Solution().distanceBetweenBusStops(distance, start, destination);
    }

    /**
     * 解法 1 · 模拟
     * 车站成环，两点间只有顺时针与逆时针两条弧。累加总长 $s$，再沿一侧从 $start$ 走到 $destination$ 得 $t$，另一侧为 $s-t$，取较小者。不必建图。 我们可以先统计出公交车的总行驶距离 $s$，然后模拟公交车的行驶过程，从出发点开始，每次向右移动一站，直到到达目的地为止，记录下这个过程中的行驶距离 $t$，最后返回 $t$ 和 $s - t$ 中的最小值即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 distance 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1184.Distance%20Between%20Bus%20Stops/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int distanceBetweenBusStops(int[] distance, int start, int destination) {
                int s = Arrays.stream(distance).sum();
                int n = distance.length, t = 0;
                while (start != destination) {
                    t += distance[start];
                    start = (start + 1) % n;
                }
                return Math.min(t, s - t);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1184, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1184,\"name\":\"distanceBetweenBusStops\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4],0,1],\"expected\":1},{\"inputs\":[[1,2,3,4],0,2],\"expected\":3},{\"inputs\":[[1,2,3,4],0,3],\"expected\":4}]}";
}
