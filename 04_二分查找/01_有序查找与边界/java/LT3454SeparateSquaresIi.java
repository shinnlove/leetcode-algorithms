package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 3454 · 分割正方形 II / Separate Squares II · Hard
 * 配套笔记  ../LT_3454_二分查找_分割正方形_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,0,1],[2,2,1]]] → 1.0
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1467
 * https://leetcode.cn/problems/separate-squares-ii/
 * 扫描线
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3454.Separate%20Squares%20II/README.md
 */
public class LT3454SeparateSquaresIi {
    public double separateSquares(int[][] squares) {
        return new Method1.Solution().separateSquares(squares);
    }

    /**
     * 解法 1 · 扫描线
     * 与 I 相同要平分面积，但正方形重叠，简单把每个正方形切入面积相加会重复计算。总面积上界升到 $10^{15}$。 重叠并面积要用扫描线：按 $y$ 排序水平边，用线段树维护当前被覆盖的 $x$ 轴长度。 相邻两条扫描线之间的矩形高度乘以树上的覆盖长度，得到并面积随 $y$ 的前缀。再在这些段上二分（或直接扫）找到面积过半的高度。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是正方形的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3454.Separate%20Squares%20II/README.md
     */
    public static class Method1 {
        public static class Node {
            int l, r, cnt, length;
        }

        public static class SegmentTree {
            private Node[] tr;
            private int[] nums;

            public SegmentTree(int[] nums) {
                this.nums = nums;
                int n = nums.length - 1;
                tr = new Node[n << 2];
                for (int i = 0; i < tr.length; ++i) {
                    tr[i] = new Node();
                }
                build(1, 0, n - 1);
            }

            private void build(int u, int l, int r) {
                tr[u].l = l;
                tr[u].r = r;
                if (l != r) {
                    // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                    int mid = (l + r) >> 1;
                    build(u << 1, l, mid);
                    build(u << 1 | 1, mid + 1, r);
                }
            }

            public void modify(int u, int l, int r, int k) {
                if (tr[u].l >= l && tr[u].r <= r) {
                    tr[u].cnt += k;
                } else {
                    int mid = (tr[u].l + tr[u].r) >> 1;
                    if (l <= mid) {
                        modify(u << 1, l, r, k);
                    }
                    if (r > mid) {
                        modify(u << 1 | 1, l, r, k);
                    }
                }
                pushup(u);
            }

            private void pushup(int u) {
                if (tr[u].cnt > 0) {
                    tr[u].length = nums[tr[u].r + 1] - nums[tr[u].l];
                } else if (tr[u].l == tr[u].r) {
                    tr[u].length = 0;
                } else {
                    tr[u].length = tr[u << 1].length + tr[u << 1 | 1].length;
                }
            }

            public int query() {
                return tr[1].length;
            }
        }

        public static class Solution {
            public double separateSquares(int[][] squares) {
                Set<Integer> xs = new HashSet<>();
                List<int[]> segs = new ArrayList<>();
                for (int[] sq : squares) {
                    // 2. 样例 1 中，观察本行执行后 x1 的变化（节选）  0 → 2。
                    int x1 = sq[0], y1 = sq[1], l = sq[2];
                    int x2 = x1 + l, y2 = y1 + l;
                    xs.add(x1);
                    xs.add(x2);
                    segs.add(new int[] {y1, x1, x2, 1});
                    segs.add(new int[] {y2, x1, x2, -1});
                }
                segs.sort(Comparator.comparingInt(a -> a[0]));
                int[] st = new int[xs.size()];
                int i = 0;
                for (int x : xs) {
                    st[i++] = x;
                }
                // 3. 先使 st 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(st);
                SegmentTree tree = new SegmentTree(st);
                Map<Integer, Integer> d = new HashMap<>(st.length);
                for (i = 0; i < st.length; i++) {
                    d.put(st[i], i);
                }
                double area = 0.0;
                int y0 = 0;
                for (int[] s : segs) {
                    int y = s[0], x1 = s[1], x2 = s[2], k = s[3];
                    area += (double) (y - y0) * tree.query();
                    tree.modify(1, d.get(x1), d.get(x2) - 1, k);
                    y0 = y;
                }
                double target = area / 2.0;
                area = 0.0;
                y0 = 0;
                for (int[] s : segs) {
                    int y = s[0], x1 = s[1], x2 = s[2], k = s[3];
                    double t = (double) (y - y0) * tree.query();
                    if (area + t >= target) {
                        return y0 + (target - area) / tree.query();
                    }
                    area += t;
                    tree.modify(1, d.get(x1), d.get(x2) - 1, k);
                    y0 = y;
                }
                return 0.0;
            }
        }
    }


    /**
     * 解法 2 · 二分查找、排序、线段树、计数表
     * 把区间分成左右子段，更新后从子段合并回父区间。搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1)+B log(M+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键），B 为对随机访问序列的二分次数，M 为最大搜索范围。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3454_separate_squares_ii/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings("java:S1210")
        public static class Solution {
            private static class Event implements Comparable<Event> {
                double y;
                int x1;
                int x2;
                int type;

                Event(double y, int x1, int x2, int type) {
                    this.y = y;
                    this.x1 = x1;
                    this.x2 = x2;
                    this.type = type;
                }

                public int compareTo(Event other) {
                    return Double.compare(this.y, other.y);
                }
            }

            private static class Segment {
                double y1;
                double y2;
                double unionX;
                double cumArea;

                Segment(double y1, double y2, double unionX, double cumArea) {
                    this.y1 = y1;
                    this.y2 = y2;
                    this.unionX = unionX;
                    this.cumArea = cumArea;
                }
            }

            private static class SegmentTree {
                int[] count;
                double[] len;
                int n;
                int[] x;

                SegmentTree(int[] x) {
                    this.x = x;
                    n = x.length - 1;
                    count = new int[4 * n];
                    len = new double[4 * n];
                }

                void update(int idx, int l, int r, int ql, int qr, int val) {
                    if (qr < l || ql > r) {
                        return;
                    }
                    if (ql <= l && r <= qr) {
                        count[idx] += val;
                    } else {
                        // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                        int mid = (l + r) / 2;
                        update(2 * idx + 1, l, mid, ql, qr, val);
                        update(2 * idx + 2, mid + 1, r, ql, qr, val);
                    }
                    if (count[idx] > 0) {
                        len[idx] = x[r + 1] - (double) x[l];
                    } else {
                        if (l == r) {
                            len[idx] = 0;
                        } else {
                            len[idx] = len[2 * idx + 1] + len[2 * idx + 2];
                        }
                    }
                }

                void update(int ql, int qr, int val) {
                    update(0, 0, n - 1, ql, qr, val);
                }

                double query() {
                    return len[0];
                }
            }

            public double separateSquares(int[][] squares) {
                int n = squares.length;
                Event[] events = new Event[2 * n];
                int idx = 0;
                List<Integer> xList = new ArrayList<>();
                for (int[] s : squares) {
                    int x = s[0];
                    int y = s[1];
                    int l = s[2];
                    // 2. 样例 1 中，观察本行执行后 x2 的变化（节选）  1 → 3。
                    int x2 = x + l;
                    int y2 = y + l;
                    events[idx++] = new Event(y, x, x2, 1);
                    events[idx++] = new Event(y2, x, x2, -1);
                    xList.add(x);
                    xList.add(x2);
                }
                // 3. 先使 events 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(events);
                int m = xList.size();
                int[] xCords = new int[m];
                for (int i = 0; i < m; i++) {
                    xCords[i] = xList.get(i);
                }
                // 4. 先使 xCords 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(xCords);
                int uniqueCount = 0;
                for (int i = 0; i < m; i++) {
                    if (i == 0 || xCords[i] != xCords[i - 1]) {
                        xCords[uniqueCount++] = xCords[i];
                    }
                }
                int[] x = Arrays.copyOf(xCords, uniqueCount);
                SegmentTree segTree = new SegmentTree(x);
                List<Segment> segments = new ArrayList<>();
                double cumArea = 0.0;
                double lastY = events[0].y;
                int iEvent = 0;
                while (iEvent < events.length) {
                    double currentY = events[iEvent].y;
                    double delta = currentY - lastY;
                    if (delta > 0) {
                        double unionX = segTree.query();
                        segments.add(new Segment(lastY, currentY, unionX, cumArea));
                        cumArea += unionX * delta;
                    }
                    while (iEvent < events.length && events[iEvent].y == currentY) {
                        Event e = events[iEvent];
                        int left = Arrays.binarySearch(x, e.x1);
                        int right = Arrays.binarySearch(x, e.x2);
                        if (left < right) {
                            segTree.update(left, right - 1, e.type);
                        }
                        iEvent++;
                    }
                    lastY = currentY;
                }
                double totalArea = cumArea;
                double target = totalArea / 2.0;
                double answer;
                for (Segment seg : segments) {
                    double segArea = seg.unionX * (seg.y2 - seg.y1);
                    if (seg.cumArea + segArea >= target) {
                        double needed = target - seg.cumArea;
                        answer = seg.y1 + needed / seg.unionX;
                        return answer;
                    }
                }
                return lastY;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3454, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3454,\"name\":\"separateSquares\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,0,1],[2,2,1]]],\"expected\":1.0},{\"inputs\":[[[0,0,2],[1,1,1]]],\"expected\":1.0}]}";
}
