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
 * LeetCode 855 · 考场就座 / Exam Room · Medium
 * 配套笔记  ../LT_0855_数据结构设计_考场就座.md
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #1400
 * https://leetcode.cn/problems/exam-room/
 * 有序集合 + 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0855.Exam%20Room/README.md
 */
public class LT0855ExamRoom {
    /**
     * 解法 1 · 有序集合 + 哈希表
     * 每次在最大化「到最近已坐者距离」的位置入座，离开则腾空。若每次扫描全部座位， $n$ 与操作次数都会偏大。关键是维护空区间，入座只分裂当前最优区间。 有序集合按「区间能提供的距离、左端点」排序，哈希表记下每个端点的左右邻居。入座取堆顶区间中点（端点区间坐到 $0$ 或 $n-1$），离开则合并两侧区间。
     * 时间复杂度 O(log n)，空间复杂度 O(n)。其中 n 为考场的座位数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0855.Exam%20Room/README.md
     */
    public static class Method1 {
        public static class ExamRoom {
            private TreeSet<int[]> ts = new TreeSet<>((a, b) -> {
                int d1 = dist(a), d2 = dist(b);
                return d1 == d2 ? a[0] - b[0] : d2 - d1;
            });
            private Map<Integer, Integer> left = new HashMap<>();
            private Map<Integer, Integer> right = new HashMap<>();
            private int n;

            public ExamRoom(int n) {
                this.n = n;
                add(new int[] {-1, n});
            }

            public int seat() {
                int[] s = ts.first();
                int p = (s[0] + s[1]) >> 1;
                if (s[0] == -1) {
                    p = 0;
                } else if (s[1] == n) {
                    p = n - 1;
                }
                del(s);
                add(new int[] {s[0], p});
                add(new int[] {p, s[1]});
                return p;
            }

            public void leave(int p) {
                int l = left.get(p), r = right.get(p);
                del(new int[] {l, p});
                del(new int[] {p, r});
                add(new int[] {l, r});
            }

            private int dist(int[] s) {
                // 样例 1 中，观察本行执行后 l 的变化（节选）  -1 → -1 → -1 → -1。
                int l = s[0], r = s[1];
                return l == -1 || r == n ? r - l - 1 : (r - l) >> 1;
            }

            private void add(int[] s) {
                ts.add(s);
                left.put(s[1], s[0]);
                right.put(s[0], s[1]);
            }

            private void del(int[] s) {
                ts.remove(s);
                left.remove(s[1]);
                right.remove(s[0]);
            }
        }

        /**
         * Your ExamRoom object will be instantiated and called as such:
         * ExamRoom obj = new ExamRoom(n);
         * int param_1 = obj.seat();
         * obj.leave(p);
         */
    }

    public static void main(String[] args) {
        ExampleRunner.run(855, new Class<?>[]{Method1.ExamRoom.class}, CASES);
    }

    private static final String CASES = "{\"id\":855,\"name\":\"ExamRoom\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"ExamRoom\",\"seat\",\"seat\",\"seat\",\"seat\",\"leave\",\"seat\"],[[10],[],[],[],[],[4],[]]],\"expected\":[null,0,9,4,2,null,5]}]}";
}
