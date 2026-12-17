package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Objects;
import java.util.List;
import java.util.PriorityQueue;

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
 * LeetCode 675 · 为高尔夫比赛砍树 / Cut Off Trees for Golf Event · Hard
 * 配套笔记  ../LT_0675_堆与TopK_为高尔夫比赛砍树.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[0,0,4],[7,6,5]]] → 6
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1855
 * https://leetcode.cn/problems/cut-off-trees-for-golf-event/
 * BFS + 优先队列（A\* 算法）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0675.Cut%20Off%20Trees%20for%20Golf%20Event/README.md
 */
public class LT0675CutOffTreesForGolfEvent {
    public int cutOffTree(List<List<Integer>> forest) {
        return new Method1.Solution().cutOffTree(forest);
    }

    /**
     * 解法 1 · BFS + 优先队列（A\* 算法）
     * 必须按树高递增砍完，高度互异。总路程是相邻目标之间最短路之和。网格可达 $50× 50$，朴素 BFS 多次尚可，障碍多时可用估价加速。 先收集并按高度排序，再对相邻两点做 A*：堆键为已走路程加曼哈顿估价。终点首次出堆即最短；不可达返回 $-1$。
     * n 个格子、t 棵树。先排序 O(t log t)，随后做 t 段最短路。A* 堆搜索保守 O(tn log(n+1)) 时间，辅助 O(n+t)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0675.Cut%20Off%20Trees%20for%20Golf%20Event/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] dist = new int[3600];
            private List<List<Integer>> forest;
            private int m;
            private int n;

            public int cutOffTree(List<List<Integer>> forest) {
                this.forest = forest;
                m = forest.size();
                n = forest.get(0).size();
                List<int[]> trees = new ArrayList<>();
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        if (forest.get(i).get(j) > 1) {
                            trees.add(new int[] {forest.get(i).get(j), i * n + j});
                        }
                    }
                }
                trees.sort(Comparator.comparingInt(a -> a[0]));
                int ans = 0;
                int start = 0;
                for (int[] tree : trees) {
                    // 1. 样例 1 中，观察本行执行后 end 的变化（节选）  1 → 2 → 5 → 8。
                    int end = tree[1];
                    int t = bfs(start, end);
                    if (t == -1) {
                        return -1;
                    }
                    // 2. 本轮对 ans 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += t;
                    start = end;
                }
                return ans;
            }

            private int bfs(int start, int end) {
                PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
                q.offer(new int[] {f(start, end), start});
                Arrays.fill(dist, Integer.MAX_VALUE);
                dist[start] = 0;
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    int state = q.poll()[1];
                    if (state == end) {
                        return dist[state];
                    }
                    for (int k = 0; k < 4; ++k) {
                        int x = state / n + dirs[k];
                        int y = state % n + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n && forest.get(x).get(y) > 0) {
                            if (dist[x * n + y] > dist[state] + 1) {
                                dist[x * n + y] = dist[state] + 1;
                                q.offer(new int[] {dist[x * n + y] + f(x * n + y, end), x * n + y});
                            }
                        }
                    }
                }
                return -1;
            }

            private int f(int start, int end) {
                int a = start / n;
                int b = start % n;
                int c = end / n;
                int d = end % n;
                return Math.abs(a - c) + Math.abs(b - d);
            }
        }
    }


    /**
     * 解法 2 · 优先队列、队列
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0675_cut_off_trees_for_golf_event/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            private int r = 0;
            private int c = 0;

            public int cutOffTree(List<List<Integer>> forest) {
                PriorityQueue<Integer> pq = new PriorityQueue<>();

                for (List<Integer> integers : forest) {
                    for (int v : integers) {
                        // 1. 边界自测  令 v 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
                        if (v > 1) {
                            pq.add(v);
                        }
                    }
                }
                int steps = 0;
                while (!pq.isEmpty()) {
                    int count = minSteps(forest, pq.poll());
                    if (count == -1) {
                        return -1;
                    }
                    steps += count;
                }
                return steps;
            }

            private int minSteps(List<List<Integer>> forest, int target) {
                int steps = 0;
                int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
                boolean[][] visited = new boolean[forest.size()][forest.get(0).size()];
                Queue<int[]> q = new LinkedList<>();
                q.add(new int[] {this.r, this.c});
                visited[r][c] = true;
                while (!q.isEmpty()) {
                    // 2. 样例 1 中，观察本行执行后 qsize 的变化（节选）  1 → 1 → 1 → 2。
                    int qsize = q.size();
                    for (int i = 0; i < qsize; i++) {
                        int[] curr = q.poll();
                        if (forest.get(Objects.requireNonNull(curr)[0]).get(curr[1]) == target) {
                            this.r = curr[0];
                            this.c = curr[1];
                            return steps;
                        }
                        for (int k = 0; k < 4; k++) {
                            int[] dir = dirs[k];
                            int nr = dir[0] + curr[0];
                            int nc = dir[1] + curr[1];

                            if (nr < 0
                                    || nr == visited.length
                                    || nc < 0
                                    || nc == visited[0].length
                                    || visited[nr][nc]
                                    || forest.get(nr).get(nc) == 0) {
                                continue;
                            }
                            q.add(new int[] {nr, nc});
                            visited[nr][nc] = true;
                        }
                    }
                    steps++;
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(675, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":675,\"name\":\"cutOffTree\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[0,0,4],[7,6,5]]],\"expected\":6},{\"inputs\":[[[1,2,3],[0,0,0],[7,6,5]]],\"expected\":-1},{\"inputs\":[[[2,3,4],[0,0,5],[8,7,6]]],\"expected\":6}]}";
}
