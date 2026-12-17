package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.answer;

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
 * LeetCode 3733 · 完成所有送货任务的最少时间 / Minimum Time to Complete All Deliveries · Medium
 * 配套笔记  ../LT_3733_二分查找_完成所有送货任务的最少时间.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,1],[2,3]] → 5
 * 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
 * 04_二分查找 / 02_答案二分 · 全局 #1360
 * https://leetcode.cn/problems/minimum-time-to-complete-all-deliveries/
 * 二分最短时间与最小公倍数
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-time-to-complete-all-deliveries.cpp
 */
public class LT3733MinimumTimeToCompleteAllDeliveries {
    public long minimumTime(int[] d,int[] r) {
        return new Method1.Solution().minimumTime(d, r);
    }

    /**
     * 解法 1 · 二分最短时间与最小公倍数
     * T 小时能由第 i 架无人机使用 T−⌊T/r[i]⌋ 小时。还要满足两台至少一台可用的总时段足以完成两个订单数之和。三个条件同时成立才可收缩右边界。
     * 时间 O(logr + logd)，空间 O(1)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-time-to-complete-all-deliveries.cpp
     */
    public static class Method1 {
        public static class Solution {
            private long gcd(long a,long b) { while(b!=0){long v=a%b;a=b;b=v;} return a; }
            public long minimumTime(int[] d,int[] r){
                long common=(long) r[0]/gcd(r[0],r[1])*r[1],lo=0,hi=2L*((long)d[0]+d[1]);
                // 1. 当 lo 和 hi 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
                while(lo<hi){
                    long t=lo+(hi-lo)/2;
                    // 2. 样例 1 中，观察本行执行后 enough 的变化（节选）  false → true → true。
                    boolean enough=t-t/r[0]>=d[0] && t-t/r[1]>=d[1] && t-t/common>=(long)d[0]+d[1];
                    if(enough) hi=t; else lo=t+1;
                }
                return lo;
            }
        }
    }


    /**
     * 解法 2 · 二分查找
     * 按操作计，时间 O(L+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3733_minimum_time_to_complete_all_deliveries/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private boolean isPossible(long k, long n1, long n2, int p1, int p2, long lVal) {
                // 1. 样例 1 中，观察本行执行后 kP1 的变化（节选）  4 → 2 → 2。
                long kP1 = k / p1;
                long kP2 = k / p2;
                long kL = k / lVal;
                long s1 = kP2 - kL;
                long s2 = kP1 - kL;
                long sB = k - kP1 - kP2 + kL;
                long w1 = Math.max(0L, n1 - s1);
                long w2 = Math.max(0L, n2 - s2);
                return (w1 + w2) <= sB;
            }

            private long findGcd(long a, long b) {
                long x = a;
                long y = b;
                while (y != 0) {
                    long temp = y;
                    y = x % y;
                    x = temp;
                }
                return x;
            }

            public long minimumTime(int[] d, int[] r) {
                long n1 = d[0];
                long n2 = d[1];
                int p1 = r[0];
                int p2 = r[1];
                long g = findGcd(p1, p2);
                long l = (long) p1 * p2 / g;
                long lo = n1 + n2;
                long hi = (n1 + n2) * Math.max(p1, p2);
                long res = hi;
                while (lo <= hi) {
                    // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    long mid = lo + (hi - lo) / 2;
                    if (isPossible(mid, n1, n2, p1, p2, l)) {
                        res = mid;
                        hi = mid - 1;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        lo = mid + 1;
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3733, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3733,\"name\":\"minimumTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,1],[2,3]],\"expected\":5},{\"inputs\":[[1,3],[2,2]],\"expected\":7},{\"inputs\":[[2,1],[3,4]],\"expected\":3}]}";
}
