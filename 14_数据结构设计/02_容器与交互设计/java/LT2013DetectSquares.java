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
 * LeetCode 2013 · 检测正方形 / Detect Squares · Medium
 * 配套笔记  ../LT_2013_数据结构设计_检测正方形.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #712
 * https://leetcode.cn/problems/detect-squares/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2013.Detect%20Squares/README.md
 */
public class LT2013DetectSquares {
    /**
     * 解法 1 · 哈希表
     * 总调用 $≤ 5000$，坐标在 $[0,1000]$。每次 $count$ 若枚举全部三点组合，最坏偏慢且实现繁琐。轴对齐正方形由一条水平边唯一确定另外两点。 用 $cnt[x][y]$ 记录重点。对查询 $(x_1,y_1)$，枚举已有横坐标 $x_2 \ne x_1$，边长 $d=x_2-x_1$，则上下两个正方形的另外两点坐标随之确定。 方案数为对应三个位置计数的乘积。 $add$ 为 $O(1)$， $count$ 对横坐标线性。 我们可以用一个哈希表 $cnt$ 维护所有点的信息，其中 $cnt[x][y]$ 表示点 $(x, y)$ 的个数。 当调用 $add(x, y)$ 方法时，我们将 $cnt[x][y]$ 的值加 $1$。 当调用 $count(x_1, y_1)$ 方法时，我们需要获取另外的三个点，构成一个轴对齐正方形。
     * 时间复杂度方面，调用 add(x, y) 方法的时间复杂度为 O(1)，调用 count(x_1, y_1) 方法的时间复杂度为 O(n)；空间复杂度为 O(n)。其中 n 为数据流中的点的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2013.Detect%20Squares/README.md
     */
    public static class Method1 {
        public static class DetectSquares {
            private Map<Integer, Map<Integer, Integer>> cnt = new HashMap<>();

            public DetectSquares() {
            }

            public void add(int[] point) {
                // 总调用 \le 5000，坐标在 [0,1000]。每次 count 若枚举全部三点组合，最坏偏慢且实现繁琐。轴对齐正方形由一条水平边唯一确定另外两点。 用 cnt[x][y] 记录重点。对查询 (x_1,y_1)，枚举已有横坐标 x_2 \ne x_1，边长 d=x_2-x_1，则上下两个正方形的另外两点坐标随之确定。 方案数为对应三个位置计数的乘积。 add 为 O(1)， count 对横坐标线性。
                int x = point[0], y = point[1];
                // 1. 只有第一次遇到键 x 才创建并写入 cnt，后续操作都复用同一份值。
                cnt.computeIfAbsent(x, k -> new HashMap<>()).merge(y, 1, Integer::sum);
            }

            public int count(int[] point) {
                // 2. 样例 1 中，观察本行执行后 x1 的变化（节选）  11 → 14 → 11。
                int x1 = point[0], y1 = point[1];
                if (!cnt.containsKey(x1)) {
                    return 0;
                }
                int ans = 0;
                for (Map.Entry<Integer,Map<Integer,Integer>> e : cnt.entrySet()) {
                    int x2 = e.getKey();
                    if (x2 != x1) {
                        int d = x2 - x1;
                        Map<Integer,Integer> cnt1 = cnt.get(x1);
                        Map<Integer,Integer> cnt2 = e.getValue();
                        // 3. 查 cnt2 时，键 y1 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        ans += cnt2.getOrDefault(y1, 0) * cnt1.getOrDefault(y1 + d, 0)
                            * cnt2.getOrDefault(y1 + d, 0);
                        ans += cnt2.getOrDefault(y1, 0) * cnt1.getOrDefault(y1 - d, 0)
                            * cnt2.getOrDefault(y1 - d, 0);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2013, new Class<?>[]{Method1.DetectSquares.class}, CASES);
    }

    private static final String CASES = "{\"id\":2013,\"name\":\"DetectSquares\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"DetectSquares\",\"add\",\"add\",\"add\",\"count\",\"count\",\"add\",\"count\"],[[],[[3,10]],[[11,2]],[[3,2]],[[11,10]],[[14,8]],[[11,2]],[[11,10]]]],\"expected\":[null,null,null,null,1,0,null,2]}]}";
}
