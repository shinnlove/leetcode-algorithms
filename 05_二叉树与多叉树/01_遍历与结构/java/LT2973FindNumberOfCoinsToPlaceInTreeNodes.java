package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;
import java.util.List;
import java.util.Comparator;
import java.util.ArrayList;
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
 * LeetCode 2973 · 树中每个节点放置的金币数目 / Find Number of Coins to Place in Tree Nodes · Hard
 * 配套笔记  ../LT_2973_二叉树与多叉树_树中每个节点放置的金币数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2],[0,3],[0,4],[0,5]],[1,2,3,4,5,6]] → [120,1,1,1,1,1]
 * 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1907
 * https://leetcode.cn/problems/find-number-of-coins-to-place-in-tree-nodes/
 * DFS + 排序、显式栈 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2973.Find%20Number%20of%20Coins%20to%20Place%20in%20Tree%20Nodes/README.md
 */
public class LT2973FindNumberOfCoinsToPlaceInTreeNodes {
    public long[] placedCoins(int[][] edges, int[] cost) {
        return new Method1.Solution().placedCoins(edges, cost);
    }

    public long[] placedCoinsV2(int[][] edges, int[] cost) {
        return new Method2.Solution().placedCoins(edges, cost);
    }

    /**
     * 解法 1 · DFS + 排序
     * 以 dfs(0, -1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 子树不足三个节点则放 $1$；否则放三个 $cost$ 乘积的最大值（若为负则 $0$）。乘积最大只可能来自三个最大正数，或两个最小负数配一个最大正数。子树节点可达 $n$，不能把全部 $cost$ 上传。 DFS 返回排序后的值，只保留最小两个与最大三个。合并儿子后排序截断，再算当前节点的答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是节点的数目。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2973.Find%20Number%20of%20Coins%20to%20Place%20in%20Tree%20Nodes/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] cost;
            private List<Integer>[] g;
            private long[] ans;

            public long[] placedCoins(int[][] edges, int[] cost) {
                int n = cost.length;
                this.cost = cost;
                ans = new long[n];
                g = new List[n];
                Arrays.fill(ans, 1);
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                dfs(0, -1);
                return ans;
            }

            private List<Integer> dfs(int a, int fa) {
                List<Integer> res = new ArrayList<>();
                // 样例 1 中，观察本行执行后 res 的变化（节选）  [1] → [2] → [3] → [4]。
                res.add(cost[a]);
                for (int b : g[a]) {
                    if (b != fa) {
                        res.addAll(dfs(b, a));
                    }
                }
                Collections.sort(res);
                int m = res.size();
                if (m >= 3) {
                    long x = (long) res.get(m - 1) * res.get(m - 2) * res.get(m - 3);
                    long y = (long) res.get(0) * res.get(1) * res.get(m - 1);
                    ans[a] = Math.max(0, Math.max(x, y));
                }
                if (m >= 5) {
                    res = List.of(res.get(0), res.get(1), res.get(m - 3), res.get(m - 2), res.get(m - 1));
                }
                return res;
            }
        }
    }

    /**
     * 解法 2 · 显式栈 + 排序
     * 子树不足三个节点则放 $1$ 枚金币，否则放置三个开销乘积的最大值，乘积为负时放 $0$。最大乘积只可能是三个最大开销，或两个最小开销配上最大开销。子树节点数可达 $n$，不能把全部开销向上传递，因此每个子树只保留最小的两个和最大的三个。沿一条链递归合并这些值时，调用深度等于节点数， $n$ 达到 $1000$ 就会超出 Python 的递归上限，而 $n$ 最大为 $2 × 10^4$。栈中保存 $(\text{节点}, \text{父节点}, \text{状态})$：状态 $0$ 先压入退出标记再压入子节点，状态 $1$ 在子列表就绪后合并、排序并截断，同时写下当前答案。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是节点的数目。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2973.Find%20Number%20of%20Coins%20to%20Place%20in%20Tree%20Nodes/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long[] placedCoins(int[][] edges, int[] cost) {
                int n = cost.length;
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, i -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                long[] ans = new long[n];
                Arrays.fill(ans, 1);
                List<Integer>[] sub = new List[n];
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {0, -1, 0});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int a = cur[0], fa = cur[1], state = cur[2];
                    if (state == 0) {
                        stk.push(new int[] {a, fa, 1});
                        for (int b : g[a]) {
                            if (b != fa) {
                                stk.push(new int[] {b, a, 0});
                            }
                        }
                    } else {
                        List<Integer> res = new ArrayList<>();
                        // 1. 样例 1 中，观察本行执行后 res 的变化（节选）  [6] → [5] → [4] → [3]。
                        res.add(cost[a]);
                        for (int b : g[a]) {
                            if (b != fa) {
                                res.addAll(sub[b]);
                            }
                        }
                        Collections.sort(res);
                        int m = res.size();
                        // 2. 边界自测  令 m 恰好等于 3，仍会进入这一分支。若改变比较符号，最小反例是什么？
                        if (m >= 3) {
                            long x = (long) res.get(m - 1) * res.get(m - 2) * res.get(m - 3);
                            long y = (long) res.get(0) * res.get(1) * res.get(m - 1);
                            ans[a] = Math.max(0, Math.max(x, y));
                        }
                        if (m > 5) {
                            res = new ArrayList<>(List.of(
                                res.get(0), res.get(1), res.get(m - 3), res.get(m - 2), res.get(m - 1)));
                        }
                        sub[a] = res;
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 优先队列、动态规划、队列
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2901_3000/s2973_find_number_of_coins_to_place_in_tree_nodes/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private long[] result;

            public long[] placedCoins(int[][] edges, int[] cost) {
                int n = cost.length;
                List<List<Integer>> g = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 g 的变化（节选）  [[]] → [[],[]] → [[],[],[]] → [[],[],[],[]]。
                    g.add(new ArrayList<>());
                }
                for (int[] e : edges) {
                    g.get(e[0]).add(e[1]);
                    g.get(e[1]).add(e[0]);
                }
                result = new long[n];
                dp(g, cost, 0, -1);
                return result;
            }

            private static class PQX {
                PriorityQueue<Integer> min;
                PriorityQueue<Integer> max;
            }

            private PQX dp(List<List<Integer>> g, int[] cost, int i, int p) {
                // 2. 边界自测  令 i 恰好等于 g.size()，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (i >= g.size()) {
                    PQX pqx = new PQX();
                    pqx.max = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
                    pqx.min = new PriorityQueue<>(Comparator.comparingInt(a -> a));
                    return pqx;
                }
                List<Integer> next = g.get(i);
                PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
                PriorityQueue<Integer> pq2 = new PriorityQueue<>(Comparator.comparingInt(a -> a));
                if (cost[i] > 0) {
                    pq.add(cost[i]);
                } else {
                    pq2.add(cost[i]);
                }
                for (int ne : next) {
                    if (ne != p) {
                        PQX r = dp(g, cost, ne, i);
                        while (!r.min.isEmpty()) {
                            int a = r.min.poll();
                            pq2.add(a);
                        }
                        while (!r.max.isEmpty()) {
                            int a = r.max.poll();
                            pq.add(a);
                        }
                    }
                }
                if (pq.size() + pq2.size() < 3) {
                    result[i] = 1;
                } else {
                    int a = !pq.isEmpty() ? pq.poll() : 0;
                    int b = !pq.isEmpty() ? pq.poll() : 0;
                    int c = !pq.isEmpty() ? pq.poll() : 0;
                    int aa = !pq2.isEmpty() ? pq2.poll() : 0;
                    int bb = !pq2.isEmpty() ? pq2.poll() : 0;
                    result[i] = Math.max(0, (long) a * b * c);
                    result[i] = Math.max(result[i], Math.max(0, (long) a * aa * bb));
                    pq = new PriorityQueue<>((x, y) -> Integer.compare(y, x));
                    pq.add(a);
                    pq.add(b);
                    pq.add(c);
                    pq2 = new PriorityQueue<>(Comparator.comparingInt(x -> x));
                    pq2.add(aa);
                    pq2.add(bb);
                }
                PQX pqx = new PQX();
                pqx.min = pq2;
                pqx.max = pq;
                return pqx;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2973, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2973,\"name\":\"placedCoins\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[0,2],[0,3],[0,4],[0,5]],[1,2,3,4,5,6]],\"expected\":[120,1,1,1,1,1]},{\"inputs\":[[[0,1],[0,2],[1,3],[1,4],[1,5],[2,6],[2,7],[2,8]],[1,4,2,3,5,7,8,-4,2]],\"expected\":[280,140,32,1,1,1,1,1,1]},{\"inputs\":[[[0,1],[0,2]],[1,2,-2]],\"expected\":[0,1,1]}]}";
}
