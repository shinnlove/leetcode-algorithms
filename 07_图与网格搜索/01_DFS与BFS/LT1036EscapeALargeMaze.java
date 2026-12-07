package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;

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
 * LeetCode 1036 · 逃离大迷宫 / Escape a Large Maze · Hard
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1734
 * https://leetcode.cn/problems/escape-a-large-maze/
 * DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1036.Escape%20a%20Large%20Maze/README.md
 */
public class LT1036EscapeALargeMaze {
    public boolean isEscapePossible(int[][] blocked, int[] source, int[] target) {
        return new Method1.Solution().isEscapePossible(blocked, source, target);
    }

    /**
     * 解法 1 · DFS
     * 网格为 $10^6× 10^6$，不能建图。障碍至多 $200$ 个，它们围住的区域面积不超过 $|blocked|^2/2$，因此从一点出发只要走到足够多的格子，就说明没有被围死。 分别从起点与终点做深度优先：碰到对方则通路存在；访问数超过该上界则已绕出包围。两侧都能走出去（或相遇）才算可逃。 障碍放入集合以便 $O(1)$ 判断，搜索空间与障碍规模的平方同阶。
     * 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 是被封锁的区域的大小，本题中 m ≤ ／blocked／^2 / 2 = 200^2 / 2 = 20000。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1036.Escape%20a%20Large%20Maze/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final int n = (int) 1e6;
            private int m;
            private Set<Long> s = new HashSet<>();
            private final int[] dirs = {-1, 0, 1, 0, -1};

            public boolean isEscapePossible(int[][] blocked, int[] source, int[] target) {
                for (var b : blocked) {
                    s.add(f(b[0], b[1]));
                }
                m = blocked.length * blocked.length / 2;
                int sx = source[0], sy = source[1];
                int tx = target[0], ty = target[1];
                return dfs(sx, sy, tx, ty, new HashSet<>()) && dfs(tx, ty, sx, sy, new HashSet<>());
            }

            private boolean dfs(int sx, int sy, int tx, int ty, Set<Long> vis) {
                if (vis.size() > m) {
                    return true;
                }
                for (int k = 0; k < 4; ++k) {
                    int x = sx + dirs[k], y = sy + dirs[k + 1];
                    if (x >= 0 && x < n && y >= 0 && y < n) {
                        if (x == tx && y == ty) {
                            return true;
                        }
                        long key = f(x, y);
                        if (!s.contains(key) && vis.add(key) && dfs(x, y, tx, ty, vis)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            private long f(int i, int j) {
                return (long) i * n + j;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1036, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1036,\"name\":\"isEscapePossible\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[1,0]],[0,0],[0,2]],\"expected\":false},{\"inputs\":[[],[0,0],[999999,999999]],\"expected\":true}]}";
}
