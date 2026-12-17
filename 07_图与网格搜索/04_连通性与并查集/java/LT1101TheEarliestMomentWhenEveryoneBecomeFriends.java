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
 * LeetCode 1101 · 彼此熟识的最早时间 / The Earliest Moment When Everyone Become Friends · Medium
 * 配套笔记  ../LT_1101_图与网格搜索_彼此熟识的最早时间.md
 * 手算样例 2（参数列表 → 参考结果）  [[[0,2,0],[1,0,1],[3,0,3],[4,1,2],[7,3,1]],4] → 3
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1555
 * https://leetcode.cn/problems/the-earliest-moment-when-everyone-become-friends/
 * 排序 + 并查集、题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1101.The%20Earliest%20Moment%20When%20Everyone%20Become%20Friends/README.md
 */
public class LT1101TheEarliestMomentWhenEveryoneBecomeFriends {
    public int earliestAcq(int[][] logs, int n) {
        return new Method1.Solution().earliestAcq(logs, n);
    }

    public int earliestAcqV2(int[][] logs, int n) {
        return new Method2.Solution().earliestAcq(logs, n);
    }

    /**
     * 解法 1 · 排序 + 并查集
     * 问题等价于求最早时刻使 $n$ 人落在同一连通块。日志按时间乱序给出，因此须先按时间戳排序再依次处理。 每次结交若两人尚属不同集合，则用并查集合并并把连通块计数减一；查找与合并均可摊到近常数。计数减至 $1$ 时全体已互通，返回该条日志的时间；若扫完仍多于一块则返回 $-1$。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为日志的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1101.The%20Earliest%20Moment%20When%20Everyone%20Become%20Friends/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public int earliestAcq(int[][] logs, int n) {
                Arrays.sort(logs, (a, b) -> a[0] - b[0]);
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                for (int[] log : logs) {
                    int t = log[0], x = log[1], y = log[2];
                    if (find(x) == find(y)) {
                        continue;
                    }
                    p[find(x)] = find(y);
                    if (--n == 1) {
                        return t;
                    }
                }
                return -1;
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · 并查集与排序
     * 方法一将路径压缩写在主循环里，未按集合大小合并。方法二抽出带路径压缩与按大小合并的 `UnionFind`，`union` 仅在真正合并时返回真，主过程只维护连通块个数。判定「全体成为朋友」的时机与方法一相同，树高更受控。
     * n 个顶点、m 条边，先排序后并查集合并。O(m log(m+1)+mα(n)) 时间，O(m+n) 辅助上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1101.The%20Earliest%20Moment%20When%20Everyone%20Become%20Friends/README.md
     */
    public static class Method2 {
        public static class UnionFind {
            private int[] p;
            private int[] size;

            public UnionFind(int n) {
                p = new int[n];
                size = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int x) {
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
                // 2. 样例 1 中，观察本行执行后 pa 的变化（节选）  0 → 3 → 2 → 1。
                int pa = find(a), pb = find(b);
                if (pa == pb) {
                    return false;
                }
                if (size[pa] > size[pb]) {
                    p[pb] = pa;
                    size[pa] += size[pb];
                } else {
                    p[pa] = pb;
                    size[pb] += size[pa];
                }
                return true;
            }
        }

        public static class Solution {
            public int earliestAcq(int[][] logs, int n) {
                Arrays.sort(logs, (a, b) -> a[0] - b[0]);
                UnionFind uf = new UnionFind(n);
                for (int[] log : logs) {
                    int t = log[0], x = log[1], y = log[2];
                    if (uf.union(x, y) && --n == 1) {
                        return t;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1101, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1101,\"name\":\"earliestAcq\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[20190101,0,1],[20190104,3,4],[20190107,2,3],[20190211,1,5],[20190224,2,4],[20190301,0,3],[20190312,1,2],[20190322,4,5]],6],\"expected\":20190301},{\"inputs\":[[[0,2,0],[1,0,1],[3,0,3],[4,1,2],[7,3,1]],4],\"expected\":3}]}";
}
