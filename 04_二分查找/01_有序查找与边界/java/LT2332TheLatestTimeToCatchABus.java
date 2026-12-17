package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 2332 · 坐上公交的最晚时间 / The Latest Time to Catch a Bus · Medium
 * 配套笔记  ../LT_2332_二分查找_坐上公交的最晚时间.md
 * 手算样例 1（参数列表 → 参考结果）  [[10,20],[2,17,18,19],2] → 16
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1411
 * https://leetcode.cn/problems/the-latest-time-to-catch-a-bus/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2332.The%20Latest%20Time%20to%20Catch%20a%20Bus/README.md
 */
public class LT2332TheLatestTimeToCatchABus {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
        return new Method1.Solution().latestTimeCatchTheBus(buses, passengers, capacity);
    }

    /**
     * 解法 1 · 模拟
     * 要在不与他人撞车的前提下最晚到达。车辆与乘客均可达 $10^5$，须先排序再线性模拟上车。 按发车时刻依次让已到达乘客上车，记下末班剩余空位。若有空位则从末班时刻往前避开已有乘客；否则从最后上车者的时刻往前找空隙。
     * 时间复杂度 O(n log n + m log m)，空间复杂度 O(log n + log m)。其中 n 和 m 分别是公交车和乘客的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2332.The%20Latest%20Time%20to%20Catch%20a%20Bus/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
                // 先使 buses 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(buses);
                Arrays.sort(passengers);
                int j = 0, c = 0;
                for (int t : buses) {
                    c = capacity;
                    while (c > 0 && j < passengers.length && passengers[j] <= t) {
                        --c;
                        ++j;
                    }
                }
                --j;
                int ans = c > 0 ? buses[buses.length - 1] : passengers[j];
                while (j >= 0 && ans == passengers[j]) {
                    --ans;
                    --j;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2332, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2332,\"name\":\"latestTimeCatchTheBus\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,20],[2,17,18,19],2],\"expected\":16},{\"inputs\":[[20,30,10],[19,13,26,4,25,11,21],2],\"expected\":20}]}";
}
