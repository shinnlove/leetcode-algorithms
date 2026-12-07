package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 1024 · 视频拼接 / Video Stitching · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #1230
 * https://leetcode.cn/problems/video-stitching/
 * 贪心、排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1024.Video%20Stitching/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1024.%20Video%20Stitching
 */
public class LT1024VideoStitching {
    public int videoStitching(int[][] clips, int time) {
        return new Method1.Solution().videoStitching(clips, time);
    }

    public int videoStitchingV2(int[][] clips, int time) {
        return new Method2.Solution().videoStitching(clips, time);
    }

    /**
     * 解法 1 · 贪心
     * 区间数量与时间上界均不超过 $100$，枚举子集可以覆盖 $[0,time]$，但子集数为指数。同一起点只需保留右端最远的片段，问题化成「从当前位置能跳到的最远覆盖」。 这与跳跃游戏相同：记下每个起点的最远终点 $last[i]$，从左扫描维护当前可达 $mx$；若 $mx$ 停在 $i$，则无法前进。每越过上一段的右端 $pre$ 就增加一段。 一遍扫描得到最少片段数，或在断开时返回 $-1$。
     * 时间复杂度 O(n+m)，空间复杂度 O(m)。其中 n 和 m 分别是数组 clips 的长度和 time 的值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1024.Video%20Stitching/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int videoStitching(int[][] clips, int time) {
                int[] last = new int[time];
                for (var e : clips) {
                    int a = e[0], b = e[1];
                    if (a < time) {
                        last[a] = Math.max(last[a], b);
                    }
                }
                int ans = 0, mx = 0, pre = 0;
                for (int i = 0; i < time; ++i) {
                    mx = Math.max(mx, last[i]);
                    if (mx <= i) {
                        return -1;
                    }
                    if (pre == i) {
                        ++ans;
                        pre = mx;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 时间 O(nlog n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1024.%20Video%20Stitching
     */
    public static class Method2 {
        public static class Solution {
          public int videoStitching(int[][] clips, int time) {
            int ans = 0;
            int end = 0;
            int farthest = 0;

            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            Arrays.sort(clips, Comparator.comparingInt(clip -> clip[0]));

            int i = 0;
            while (farthest < time) {
              while (i < clips.length && clips[i][0] <= end)
                farthest = Math.max(farthest, clips[i++][1]);
              if (end == farthest)
                return -1;
              ++ans;
              end = farthest;
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1024, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1024,\"name\":\"videoStitching\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,2],[4,6],[8,10],[1,9],[1,5],[5,9]],10],\"expected\":3},{\"inputs\":[[[0,1],[1,2]],5],\"expected\":-1},{\"inputs\":[[[0,1],[6,8],[0,2],[5,6],[0,4],[0,3],[6,7],[1,3],[4,7],[1,4],[2,5],[2,6],[3,4],[4,5],[5,7],[6,9]],9],\"expected\":3}]}";
}
