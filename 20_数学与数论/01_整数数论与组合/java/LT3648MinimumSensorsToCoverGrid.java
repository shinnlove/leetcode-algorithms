package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 3648 · 覆盖网格的最少传感器数目 / Minimum Sensors to Cover Grid · Medium
 * 配套笔记  ../LT_3648_数学与数论_覆盖网格的最少传感器数目.md
 * 手算样例 1（参数列表 → 参考结果）  [5,5,1] → 4
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #1318
 * https://leetcode.cn/problems/minimum-sensors-to-cover-grid/
 * 分块覆盖与向上取整
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-sensors-to-cover-grid.cpp
 */
public class LT3648MinimumSensorsToCoverGrid {
    public int minSensors(int n,int m,int k) {
        return new Method1.Solution().minSensors(n, m, k);
    }

    /**
     * 解法 1 · 分块覆盖与向上取整
     * 每个传感器最多覆盖边长 2k+1 的方块。两轴分别取上整，相距一个完整边长的采样点给出相同的下界。
     * 时间 O(1)，空间 O(1)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-sensors-to-cover-grid.cpp
     */
    public static class Method1 {
        public static class Solution {
            public int minSensors(int n,int m,int k){
                int side=2*k+1;
                return ((n+side-1)/side)*((m+side-1)/side);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3648, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3648,\"name\":\"minSensors\",\"systemdesign\":false,\"examples\":[{\"inputs\":[5,5,1],\"expected\":4},{\"inputs\":[2,2,2],\"expected\":1}]}";
}
