package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 1396 · 设计地铁系统 / Design Underground System · Medium
 * 配套笔记  ../LT_1396_数据结构设计_设计地铁系统.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1777
 * https://leetcode.cn/problems/design-underground-system/
 * 哈希表、Two 哈希表 + Hashing、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1396.Design%20Underground%20System/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-underground-system.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1396.%20Design%20Underground%20System
 */
public class LT1396DesignUndergroundSystem {
    /**
     * 解法 1 · 哈希表
     * 进站、出站、查询两站平均耗时，均需 $O(1)$。用 $id$ 映射到进站时刻与站名；出站时把耗时累加到 $(start,end)$ 对应的（总时间，次数）。查询即相除。
     * 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 为乘客的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1396.Design%20Underground%20System/README.md
     */
    public static class Method1 {
        public static class UndergroundSystem {
            private Map<Integer, Integer> ts = new HashMap<>();
            private Map<Integer, String> names = new HashMap<>();
            private Map<String, int[]> d = new HashMap<>();

            public UndergroundSystem() {
            }

            public void checkIn(int id, String stationName, int t) {
                // 样例 1 中，观察本行执行后 ts 的变化（节选）  {45:3} → {32:8,45:3} → {32:8,27:10,45:3} → {32:8,10:24,27:10,45:3}。
                ts.put(id, t);
                names.put(id, stationName);
            }

            public void checkOut(int id, String stationName, int t) {
                String key = names.get(id) + "-" + stationName;
                int[] v = d.getOrDefault(key, new int[2]);
                v[0] += t - ts.get(id);
                v[1]++;
                d.put(key, v);
            }

            public double getAverageTime(String startStation, String endStation) {
                String key = startStation + "-" + endStation;
                int[] v = d.get(key);
                return (double) v[0] / v[1];
            }
        }

        /**
         * Your UndergroundSystem object will be instantiated and called as such:
         * UndergroundSystem obj = new UndergroundSystem();
         * obj.checkIn(id,stationName,t);
         * obj.checkOut(id,stationName,t);
         * double param_3 = obj.getAverageTime(startStation,endStation);
         */
    }

    /**
     * 解法 2 · Two 哈希表 + Hashing
     * The previous approach uses string concatenation to create route keys, which can be slow for long station names. By computing a hash value for each route instead of concatenating strings, we can achieve faster lookups. Using double hashing (two different hash functions) reduces collision probability while maintaining `O(1)` average lookup time.
     * 时间: 空间: O(n + N ^ 2)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-underground-system.md
     */
    public static class Method2 {
        public static class UndergroundSystem {
            private static final int MOD1 = 768258391, MOD2 = 685683731;
            private static final int BASE1 = 37, BASE2 = 31;
            private Map<Integer, Pair<String, Integer>> checkInMap;
            private Map<Long, long[]> routeMap;

            public UndergroundSystem() {
                checkInMap = new HashMap<>();
                routeMap = new HashMap<>();
            }

            private long getHash(String s1, String s2) {
                long h1 = 0, h2 = 0, p1 = 1, p2 = 1;
                String combined = s1 + "," + s2;

                for (char c : combined.toCharArray()) {
                    // 样例 1 中，观察本行执行后 h1 的变化（节选）  -20 → 165 → 34390 → 1047450。
                    h1 = (h1 + (c - 96) * p1) % MOD1;
                    h2 = (h2 + (c - 96) * p2) % MOD2;
                    p1 = (p1 * BASE1) % MOD1;
                    p2 = (p2 * BASE2) % MOD2;
                }
                return (h1 << 32) | h2;
            }

            public void checkIn(int id, String startStation, int t) {
                checkInMap.put(id, new Pair<>(startStation, t));
            }

            public void checkOut(int id, String endStation, int t) {
                Pair<String, Integer> checkInData = checkInMap.get(id);
                long routeHash = getHash(checkInData.getKey(), endStation);
                routeMap.putIfAbsent(routeHash, new long[]{0, 0});
                long[] data = routeMap.get(routeHash);
                data[0] += (t - checkInData.getValue());
                data[1]++;
            }

            public double getAverageTime(String startStation, String endStation) {
                long routeHash = getHash(startStation, endStation);
                long[] data = routeMap.get(routeHash);
                return (double) data[0] / data[1];
            }
        }
    }

    /**
     * 解法 3 · 哈希计数
     * 时间 O(1)，空间 O(／passengers／ + ／stations／^2)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1396.%20Design%20Underground%20System
     */
    public static class Method3 {
        public static class CheckIn {
          public String stationName;
          public int time;
          public CheckIn(String stationName, int time) {
            this.stationName = stationName;
            this.time = time;
          }
        }

        public static class CheckOut {
          public int numTrips;
          public int totalTime;
          public CheckOut(int numTrips, int totalTime) {
            this.numTrips = numTrips;
            this.totalTime = totalTime;
          }
        }

        public static class UndergroundSystem {
          public void checkIn(int id, String stationName, int t) {
            checkIns.put(id, new CheckIn(stationName, t));
          }

          public void checkOut(int id, String stationName, int t) {
            final CheckIn checkIn = checkIns.get(id);
            checkIns.remove(id);
            final String route = checkIn.stationName + "->" + stationName;
            checkOuts.putIfAbsent(route, new CheckOut(0, 0));
            ++checkOuts.get(route).numTrips;
            checkOuts.get(route).totalTime += t - checkIn.time;
          }

          public double getAverageTime(String startStation, String endStation) {
            final CheckOut checkOut = checkOuts.get(startStation + "->" + endStation);
            return checkOut.totalTime / (double) checkOut.numTrips;
          }

          private Map<Integer, CheckIn> checkIns = new HashMap<>();  // {id: (stationName, time)}
          private Map<String, CheckOut> checkOuts = new HashMap<>(); // {route: (numTrips, totalTime)}
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1396, new Class<?>[]{Method1.UndergroundSystem.class, Method2.UndergroundSystem.class, Method3.UndergroundSystem.class}, CASES);
    }

    private static final String CASES = "{\"id\":1396,\"name\":\"UndergroundSystem\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"UndergroundSystem\",\"checkIn\",\"checkIn\",\"checkIn\",\"checkOut\",\"checkOut\",\"checkOut\",\"getAverageTime\",\"getAverageTime\",\"checkIn\",\"getAverageTime\",\"checkOut\",\"getAverageTime\"],[[],[45,\"Leyton\",3],[32,\"Paradise\",8],[27,\"Leyton\",10],[45,\"Waterloo\",15],[27,\"Waterloo\",20],[32,\"Cambridge\",22],[\"Paradise\",\"Cambridge\"],[\"Leyton\",\"Waterloo\"],[10,\"Leyton\",24],[\"Leyton\",\"Waterloo\"],[10,\"Waterloo\",38],[\"Leyton\",\"Waterloo\"]]],\"expected\":[null,null,null,null,null,null,null,14.0,11.0,null,11.0,null,12.0]},{\"inputs\":[[\"UndergroundSystem\",\"checkIn\",\"checkOut\",\"getAverageTime\",\"checkIn\",\"checkOut\",\"getAverageTime\",\"checkIn\",\"checkOut\",\"getAverageTime\"],[[],[10,\"Leyton\",3],[10,\"Paradise\",8],[\"Leyton\",\"Paradise\"],[5,\"Leyton\",10],[5,\"Paradise\",16],[\"Leyton\",\"Paradise\"],[2,\"Leyton\",21],[2,\"Paradise\",30],[\"Leyton\",\"Paradise\"]]],\"expected\":[null,null,null,5.0,null,null,5.5,null,null,6.66667]}]}";
}
