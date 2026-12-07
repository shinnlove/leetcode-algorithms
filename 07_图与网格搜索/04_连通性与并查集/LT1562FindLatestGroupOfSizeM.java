package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 1562 · 查找大小为 M 的最新分组 / Find Latest Group of Size M · Medium
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1792
 * https://leetcode.cn/problems/find-latest-group-of-size-m/
 * 并查集、动态维护区间端点的长度
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1562.Find%20Latest%20Group%20of%20Size%20M/README.md
 */
public class LT1562FindLatestGroupOfSizeM {
    public int findLatestStep(int[] arr, int m) {
        return new Method1.Solution().findLatestStep(arr, m);
    }

    public int findLatestStepV2(int[] arr, int m) {
        return new Method2.Solution().findLatestStep(arr, m);
    }

    /**
     * 解法 1 · 并查集
     * 按 $arr$ 的顺序把 $0$ 变成 $1$，求最后一次出现长度为 $m$ 的连续 $1$ 段的时刻。 $n≤ 10^5$，每步重建全串不可行。 $m=n$ 时整段一次填满，答案为 $n$。 并查集维护当前 $1$ 连通块的大小。新点与左或右已填邻居合并前，若邻居块长度恰为 $m$，则该时刻仍有一段长度为 $m$（即将被合并破坏），记下步骤。合并后更新块大小。
     * 时间复杂度 O(n log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1562.Find%20Latest%20Group%20of%20Size%20M/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;
            private int[] size;

            public int findLatestStep(int[] arr, int m) {
                int n = arr.length;
                if (m == n) {
                    return n;
                }
                boolean[] vis = new boolean[n];
                p = new int[n];
                size = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    size[i] = 1;
                }
                int ans = -1;
                for (int i = 0; i < n; ++i) {
                    int v = arr[i] - 1;
                    if (v > 0 && vis[v - 1]) {
                        if (size[find(v - 1)] == m) {
                            ans = i;
                        }
                        // 合并的是两个代表元；连通分量的计数只在它们原先不同时变化。
                        union(v, v - 1);
                    }
                    if (v < n - 1 && vis[v + 1]) {
                        if (size[find(v + 1)] == m) {
                            ans = i;
                        }
                        union(v, v + 1);
                    }
                    vis[v] = true;
                }
                return ans;
            }

            private int find(int x) {
                if (p[x] != x) {
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            private void union(int a, int b) {
                int pa = find(a), pb = find(b);
                if (pa == pb) {
                    return;
                }
                p[pa] = pb;
                size[pb] += size[pa];
            }
        }
    }

    /**
     * 解法 2 · 动态维护区间端点的长度
     * 并查集查找带来额外对数因子，而合并只发生在区间端点。在每个 $1$ 段的左右端记下长度，新点根据左右邻居的端点长度拼出新段，并写回新端点。判断与更新都是 $O(1)$，总时间线性。
     * 时间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1562.Find%20Latest%20Group%20of%20Size%20M/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int findLatestStep(int[] arr, int m) {
                int n = arr.length;
                if (m == n) {
                    return n;
                }
                int[] cnt = new int[n + 2];
                int ans = -1;
                for (int i = 0; i < n; ++i) {
                    int v = arr[i];
                    int l = cnt[v - 1], r = cnt[v + 1];
                    if (l == m || r == m) {
                        ans = i;
                    }
                    cnt[v - l] = l + r + 1;
                    cnt[v + r] = l + r + 1;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1562, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1562,\"name\":\"findLatestStep\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1,2,4],1],\"expected\":4},{\"inputs\":[[3,1,5,4,2],2],\"expected\":-1},{\"inputs\":[[1],1],\"expected\":1},{\"inputs\":[[2,1],2],\"expected\":2}]}";
}
