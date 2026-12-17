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
 * LeetCode 1306 · 跳跃游戏 III / Jump Game III · Medium
 * 配套笔记  ../LT_1306_图与网格搜索_跳跃游戏_III.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,3,0,3,1,2],5] → true
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #1330
 * https://leetcode.cn/problems/jump-game-iii/
 * BFS、DFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1306.Jump%20Game%20III/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/169/c/1306.md
 */
public class LT1306JumpGameIii {
    public boolean canReach(int[] arr, int start) {
        return new Method1.Solution().canReach(arr, start);
    }

    public boolean canReachV2(int[] arr, int start) {
        return new Method2.Solution().canReach(arr, start);
    }

    /**
     * 解法 1 · BFS
     * 从 $start$ 每次跳到 $i \pm arr[i]$，询问能否到达值为 $0$ 的下标。 $n ≤ 5 × 10^4$，若对同一位置反复搜索，会在环上空转。每个下标最多进入一次队列即可判定可达性。 将问题看作有向图上的可达：出队时若值为 $0$ 则成功；否则把该格标为已访问（写入 $-1$），再把合法且未访问的两步入队。访问标记兼作剪枝，保证 $O(n)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1306.Jump%20Game%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canReach(int[] arr, int start) {
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(start);
                while (!q.isEmpty()) {
                    int i = q.poll();
                    if (arr[i] == 0) {
                        return true;
                    }
                    int x = arr[i];
                    arr[i] = -1;
                    for (int j : List.of(i + x, i - x)) {
                        if (j >= 0 && j < arr.length && arr[j] >= 0) {
                            // 样例 1 中，观察本行执行后 q 的变化（节选）  [6] → [6,4] → [4,4] → [4,1]。
                            q.offer(j);
                        }
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 以 dfs(start, arr, vis) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 用图论术语描述，问题等价于： - 给你一个 $n$ 个节点的有向图，节点编号从 $0$ 到 $n-1$。图中的边为 $i\to i+arr[i]$ 和 $i\to i-arr[i]$（如果节点存在）。 - 判断能否从起点 $start$ 出发，到达任意一个满足 $arr[i]=0$ 的节点 $i$。 从 $start$ 开始，DFS（或者 BFS）访问这张图。找到 $arr[i]=0$ 的节点 $i$ 时，返回 $true$。
     * 时间复杂度：O(n)，其中 n 是 arr 的长度。图有 O(n) 个点，O(n) 条边，DFS 需要 O(n) 的时间。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/169/c/1306.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean canReach(int[] arr, int start) {
                int n = arr.length;
                boolean[] vis = new boolean[n];
                return dfs(start, arr, vis);
            }

            private boolean dfs(int i, int[] arr, boolean[] vis) {
                if (i < 0 || i >= vis.length || vis[i]) { // 出界，或者之前访问过（没找到）
                    return false;
                }
                if (arr[i] == 0) { // 找到了
                    return true;
                }
                vis[i] = true; // 避免重复访问
                return dfs(i + arr[i], arr, vis) || dfs(i - arr[i], arr, vis);
            }
        }
    }


    /**
     * 解法 3 · 动态规划、递归
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1306_jump_game_iii/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private boolean[] dp;
            private boolean found = false;

            public boolean canReach(int[] arr, int start) {
                if (arr[start] == 0) {
                    return true;
                }
                dp = new boolean[arr.length];
                dp[start] = true;
                recurse(arr, start);
                return found;
            }

            private void recurse(int[] arr, int index) {
                if (found) {
                    return;
                }
                if (index - arr[index] >= 0 && !dp[index - arr[index]]) {
                    if (arr[index - arr[index]] == 0) {
                        found = true;
                        return;
                    }
                    dp[index - arr[index]] = true;
                    recurse(arr, index - arr[index]);
                }
                if (index + arr[index] < arr.length && !dp[index + arr[index]]) {
                    if (arr[index + arr[index]] == 0) {
                        found = true;
                        return;
                    }
                    dp[index + arr[index]] = true;
                    recurse(arr, index + arr[index]);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1306, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1306,\"name\":\"canReach\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,3,0,3,1,2],5],\"expected\":true},{\"inputs\":[[4,2,3,0,3,1,2],0],\"expected\":true},{\"inputs\":[[3,0,2,1,2],2],\"expected\":false}]}";
}
