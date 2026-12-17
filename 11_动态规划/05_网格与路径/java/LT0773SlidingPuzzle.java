package com.shinnlove.springall.algorithm.leetcode.dp_11.grid;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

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
 * LeetCode 773 · 滑动谜题 / Sliding Puzzle · Hard
 * 配套笔记  ../LT_0773_动态规划_滑动谜题.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,0,5]]] → 1
 * 自测  先推一个只有一行的输入，检查起点与第一条边的处理，避免从不存在的相邻位置转移。
 * 11_动态规划 / 05_网格与路径 · 全局 #1095
 * https://leetcode.cn/problems/sliding-puzzle/
 * BFS、A* 算法
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0773.Sliding%20Puzzle/README.md
 */
public class LT0773SlidingPuzzle {
    public int slidingPuzzle(int[][] board) {
        return new Method1.Solution().slidingPuzzle(board);
    }

    public int slidingPuzzleV2(int[][] board) {
        return new Method2.Solution().slidingPuzzle(board);
    }

    /**
     * 解法 1 · BFS
     * $2× 3$ 棋盘状态只有 $720$ 种，空格四向滑动求最少步数，即无权最短路。把局面编成六字符便于入队去重。 每次还原棋盘、找到 $0$ 的位置、交换生成邻居。第一次到达 `123450` 的层数即答案，搜完则无解。
     * 状态数 S≤6!。BFS O(S·6) 时间与空间；优先队列 A* 的时间上界 O(S log S·6)，状态与队列 O(S·6)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0773.Sliding%20Puzzle/README.md
     */
    public static class Method1 {
        public static class Solution {
            private String[] t = new String[6];
            private int[][] board;

            public int slidingPuzzle(int[][] board) {
                this.board = board;
                String start = gets();
                String end = "123450";
                if (end.equals(start)) {
                    return 0;
                }
                Set<String> vis = new HashSet<>();
                Deque<String> q = new ArrayDeque<>();
                q.offer(start);
                vis.add(start);
                int ans = 0;
                while (!q.isEmpty()) {
                    ++ans;
                    for (int n = q.size(); n > 0; --n) {
                        String x = q.poll();
                        setb(x);
                        for (String y : next()) {
                            if (y.equals(end)) {
                                return ans;
                            }
                            if (!vis.contains(y)) {
                                vis.add(y);
                                q.offer(y);
                            }
                        }
                    }
                }
                return -1;
            }

            private String gets() {
                for (int i = 0; i < 2; ++i) {
                    for (int j = 0; j < 3; ++j) {
                        t[i * 3 + j] = String.valueOf(board[i][j]);
                    }
                }
                return String.join("", t);
            }

            private void setb(String s) {
                for (int i = 0; i < 2; ++i) {
                    for (int j = 0; j < 3; ++j) {
                        board[i][j] = s.charAt(i * 3 + j) - '0';
                    }
                }
            }

            private int[] find0() {
                for (int i = 0; i < 2; ++i) {
                    for (int j = 0; j < 3; ++j) {
                        if (board[i][j] == 0) {
                            return new int[] {i, j};
                        }
                    }
                }
                return new int[] {0, 0};
            }

            private List<String> next() {
                int[] p = find0();
                int i = p[0], j = p[1];
                int[] dirs = {-1, 0, 1, 0, -1};
                List<String> res = new ArrayList<>();
                for (int k = 0; k < 4; ++k) {
                    int x = i + dirs[k];
                    int y = j + dirs[k + 1];
                    if (x >= 0 && x < 2 && y >= 0 && y < 3) {
                        swap(i, j, x, y);
                        // 样例 1 中，观察本行执行后 res 的变化（节选）  ["103425"] → ["103425","123450"] → ["103425","123450","123045"]。
                        res.add(gets());
                        swap(i, j, x, y);
                    }
                }
                return res;
            }

            private void swap(int i, int j, int x, int y) {
                int t = board[i][j];
                board[i][j] = board[x][y];
                board[x][y] = t;
            }
        }
    }

    /**
     * 解法 2 · A* 算法
     * 全状态 BFS 已经很小。先用逆序对奇偶剪掉不可达局面，再用曼哈顿距离作可采纳启发，优先扩展更接近目标的状态。 堆键为 $f+dist$，终点首次出堆即为最短路。
     * 状态数 S≤6!。BFS O(S·6) 时间与空间；优先队列 A* 的时间上界 O(S log S·6)，状态与队列 O(S·6)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0773.Sliding%20Puzzle/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int m = 2;
            private int n = 3;

            public int slidingPuzzle(int[][] board) {
                String start = "";
                String end = "123450";
                String seq = "";
                for (int i = 0; i < m; ++i) {
                    for (int j = 0; j < n; ++j) {
                        // 1. 样例 1 中，观察本行执行后 start 的变化（节选）  "1" → "12" → "123" → "1234"。
                        start += board[i][j];
                        if (board[i][j] != 0) {
                            seq += board[i][j];
                        }
                    }
                }
                if (!check(seq)) {
                    return -1;
                }
                PriorityQueue<Pair<Integer, String>> q
                    = new PriorityQueue<>(Comparator.comparingInt(Pair::getKey));
                Map<String, Integer> dist = new HashMap<>();
                dist.put(start, 0);
                q.offer(new Pair<>(f(start), start));
                int[] dirs = {-1, 0, 1, 0, -1};
                while (!q.isEmpty()) {
                    String state = q.poll().getValue();
                    int step = dist.get(state);
                    if (end.equals(state)) {
                        return step;
                    }
                    int p1 = state.indexOf("0");
                    int i = p1 / n, j = p1 % n;
                    char[] s = state.toCharArray();
                    for (int k = 0; k < 4; ++k) {
                        int x = i + dirs[k], y = j + dirs[k + 1];
                        if (x >= 0 && x < m && y >= 0 && y < n) {
                            int p2 = x * n + y;
                            swap(s, p1, p2);
                            String next = String.valueOf(s);
                            if (!dist.containsKey(next) || dist.get(next) > step + 1) {
                                dist.put(next, step + 1);
                                q.offer(new Pair<>(step + 1 + f(next), next));
                            }
                            swap(s, p1, p2);
                        }
                    }
                }
                return -1;
            }

            private void swap(char[] arr, int i, int j) {
                char t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
            }

            // 2. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
            private int f(String s) {
                int ans = 0;
                for (int i = 0; i < m * n; ++i) {
                    if (s.charAt(i) != '0') {
                        int num = s.charAt(i) - '1';
                        ans += Math.abs(i / n - num / n) + Math.abs(i % n - num % n);
                    }
                }
                return ans;
            }

            private boolean check(String s) {
                int n = s.length();
                int cnt = 0;
                for (int i = 0; i < n; ++i) {
                    // 3. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; ++j) {
                        if (s.charAt(i) > s.charAt(j)) {
                            ++cnt;
                        }
                    }
                }
                return cnt % 2 == 0;
            }
        }
    }


    /**
     * 解法 3 · 哈希集合、队列
     * 与首解相比，省去递归调用。 用队列保存当前待处理的节点或状态，出队后再扩展下一批。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_773.java
     */
    public static class Method3 {
        public static class Solution {
        public int slidingPuzzle(int[][] board) {
            String target = "123450";
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 3; j++) {
                    sb.append(board[i][j]);
                }
            }
            Queue<String> q = new LinkedList<>();
            String start = sb.toString();
            q.offer(start);
            Set<String> visited = new HashSet<>();
            visited.add(start);
            // since there are only 6 cells, we just use 0 through 5 to represent the positions:
            // 0, 1, 2
            // 3, 4, 5
            // the swap positions, go from left to right, top to bottom
            // swap[index] means the possible positions to swap when '0' is at position index
            int[][] swap =
                    new int[][] {
                        {1, 3},
                        {0, 4, 2},
                        {1, 5},
                        {0, 4},
                        {3, 1, 5},
                        {2, 4}
                    };
            int level = 0;
            while (!q.isEmpty()) {
                // 样例 1 中，观察本行执行后 size 的变化（节选）  1 → 3。
                int size = q.size();
                for (int i = 0; i < size; i++) {
                    String curr = q.poll();
                    if (curr.equals(target)) {
                        return level;
                    }
                    int index = curr.indexOf('0');
                    for (int swapIndex : swap[index]) {
                        sb.setLength(0);
                        sb.append(curr);

                        // swap
                        sb.setCharAt(index, curr.charAt(swapIndex));
                        sb.setCharAt(swapIndex, '0');

                        String path = sb.toString();
                        if (!visited.add(path)) {
                            continue;
                        }
                        q.offer(path);
                    }
                }
                level++;
            }
            return -1;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(773, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":773,\"name\":\"slidingPuzzle\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[4,0,5]]],\"expected\":1},{\"inputs\":[[[1,2,3],[5,4,0]]],\"expected\":-1},{\"inputs\":[[[4,1,2],[5,0,3]]],\"expected\":5}]}";
}
