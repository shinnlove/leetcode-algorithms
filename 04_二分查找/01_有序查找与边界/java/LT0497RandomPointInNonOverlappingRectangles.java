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
 * LeetCode 497 · 非重叠矩形中的随机点 / Random Point in Non-overlapping Rectangles · Medium
 * 配套笔记  ../LT_0497_二分查找_非重叠矩形中的随机点.md
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1642
 * https://leetcode.cn/problems/random-point-in-non-overlapping-rectangles/
 * 前缀和 + 二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0497.Random%20Point%20in%20Non-overlapping%20Rectangles/README.md
 */
public class LT0497RandomPointInNonOverlappingRectangles {
    /**
     * 解法 1 · 前缀和 + 二分查找
     * 在若干不重叠矩形的整数点上均匀采样。若先等概率选矩形再选点，小矩形被抽中的机会过大。 按格子数做前缀和，在 $[1,total]$ 上均匀取 $v$，二分定位矩形，再在该矩形内均匀取整点。 前缀和把「按面积加权」变成一次二分。矩形不重叠保证每个整点只属于一个矩形。
     * R 个互不重叠矩形。面积前缀和建表 O(R)，每次在累计面积中二分 O(log(R+1))，表占 O(R)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0497.Random%20Point%20in%20Non-overlapping%20Rectangles/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] s;
            private int[][] rects;
            private Random random = new Random();

            public Solution(int[][] rects) {
                int n = rects.length;
                s = new int[n + 1];
                for (int i = 0; i < n; ++i) {
                    s[i + 1] = s[i] + (rects[i][2] - rects[i][0] + 1) * (rects[i][3] - rects[i][1] + 1);
                }
                this.rects = rects;
            }

            public int[] pick() {
                int n = rects.length;
                int v = 1 + random.nextInt(s[n]);
                int left = 0, right = n;
                while (left < right) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (left + right) >> 1;
                    if (s[mid] >= v) {
                        // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                        right = mid;
                    } else {
                        // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                        left = mid + 1;
                    }
                }
                int[] rect = rects[left - 1];
                return new int[] {rect[0] + random.nextInt(rect[2] - rect[0] + 1),
                    rect[1] + random.nextInt(rect[3] - rect[1] + 1)};
            }
        }

        /**
         * Your Solution object will be instantiated and called as such:
         * Solution obj = new Solution(rects);
         * int[] param_1 = obj.pick();
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(497, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":497,\"name\":\"Solution\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"Solution\",\"pick\",\"pick\",\"pick\",\"pick\",\"pick\"],[[[[-2,-2,1,1],[2,2,4,6]]],[],[],[],[],[]]],\"expected\":[null,[1,-2],[1,-1],[-1,-2],[-2,-2],[0,0]]}]}";
}
