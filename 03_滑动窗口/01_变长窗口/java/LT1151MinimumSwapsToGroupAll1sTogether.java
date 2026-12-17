package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 1151 · 最少交换次数来组合所有的 1 / Minimum Swaps to Group All 1's Together · Medium
 * 配套笔记  ../LT_1151_滑动窗口_最少交换次数来组合所有的_1.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,1,0,1]] → 1
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1682
 * https://leetcode.cn/problems/minimum-swaps-to-group-all-1s-together/
 * 滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1151.Minimum%20Swaps%20to%20Group%20All%201%27s%20Together/README.md
 */
public class LT1151MinimumSwapsToGroupAll1sTogether {
    public int minSwaps(int[] data) {
        return new Method1.Solution().minSwaps(data);
    }

    /**
     * 解法 1 · 滑动窗口
     * 全部 $1$ 最终要落入某一长度为 $k$ 的窗口， $k$ 为数组中 $1$ 的个数。窗口内 $0$ 的个数即需交换进来的 $1$ 的个数，等价于 $k$ 减窗口内 $1$ 的个数。滑动统计最大窗内 $1$ 数，答案为 $k$ 减该最大值。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1151.Minimum%20Swaps%20to%20Group%20All%201%27s%20Together/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minSwaps(int[] data) {
                int k = 0;
                for (int v : data) {
                    k += v;
                }
                int t = 0;
                for (int i = 0; i < k; ++i) {
                    t += data[i];
                }
                int mx = t;
                for (int i = k; i < data.length; ++i) {
                    t += data[i];
                    t -= data[i - k];
                    // mx 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                    mx = Math.max(mx, t);
                }
                return k - mx;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1151, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1151,\"name\":\"minSwaps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,1,0,1]],\"expected\":1},{\"inputs\":[[0,0,0,1,0]],\"expected\":0},{\"inputs\":[[1,0,1,0,1,0,0,1,1,0,1]],\"expected\":3},{\"inputs\":[[1,0,1,0,1,0,1,1,1,0,1,0,0,1,1,1,0,0,1,1,1,0,1,0,1,1,0,0,0,1,1,1,1,0,0,1]],\"expected\":8}]}";
}
