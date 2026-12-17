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
 * LeetCode 1466 · 重新规划路线 / Reorder Routes to Make All Paths Lead to the City Zero · Medium
 * 配套笔记  ../LT_1466_图与网格搜索_重新规划路线.md
 * 建双向可达结构，同时记录原边方向的改动成本。
 * 手算样例 1（参数列表 → 参考结果）  [6,[[0,1],[1,3],[2,3],[4,0],[4,5]]] → 3
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #211
 * https://leetcode.cn/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/
 * DFS、BFS、显式栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1466.Reorder%20Routes%20to%20Make%20All%20Paths%20Lead%20to%20the%20City%20Zero/README.md
 */
public class LT1466ReorderRoutesToMakeAllPathsLeadToTheCityZero {
    public int minReorder(int n, int[][] connections) {
        return new Method1.Solution().minReorder(n, connections);
    }

    public int minReorderV2(int n, int[][] connections) {
        return new Method2.Solution().minReorder(n, connections);
    }

    public int minReorderV3(int n, int[][] connections) {
        return new Method3.Solution().minReorder(n, connections);
    }

    /**
     * 解法 1 · DFS
     * 以 dfs(0, -1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 忽略方向后是一棵树，要把所有边改成指向 $0$。从 $0$ 向外走时，沿原方向离开的边必须翻转。建图时正向记代价 $1$、反向记 $0$，DFS 累加代价。 题目给定的路线图中有 $n$ 个节点和 $n-1$ 条边，如果我们忽略边的方向，那么这 $n$ 个节点构成了一棵树。而题目需要我们改变某些边的方向，使得每个节点都能到达节点 $0$。 我们不妨考虑从节点 $0$ 出发，到达其他所有节点。方向与题目描述相反，意味着我们在构建图的时候，对于有向边 $[a, b]$，我们应该视为有向边 $[b, a]$。也即是说，如果要从 $a$ 到 $b$，我们需要变更一次方向；如果要从 $b$ 到 $a$，则不需要变更方向。 接下来，我们只需要从节点 $0$ 出发，搜索其他所有节点，过程中，如果遇到需要变更方向的边，则累加一次变更方向的次数。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是题目中节点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1466.Reorder%20Routes%20to%20Make%20All%20Paths%20Lead%20to%20the%20City%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<int[]>[] g;

            public int minReorder(int n, int[][] connections) {
                // 忽略方向后是一棵树，要把所有边改成指向 0。从 0 向外走时，沿原方向离开的边必须翻转。建图时正向记代价 1、反向记 0，DFS 累加代价。
                g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : connections) {
                    int a = e[0], b = e[1];
                    g[a].add(new int[] {b, 1});
                    g[b].add(new int[] {a, 0});
                }
                return dfs(0, -1);
            }

            private int dfs(int a, int fa) {
                int ans = 0;
                for (int[] e : g[a]) {
                    int b = e[0], c = e[1];
                    if (b != fa) {
                        // 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 1 → 2 → 1。
                        ans += c + dfs(b, a);
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · BFS
     * 方法一递归遍历同一张邻接表，沿途累计需要改向的边。道路连成一条链时，调用深度等于结点数。广搜从 $0$ 按层向外，第一次见到邻点时加上边权，访问顺序与递归不同。 我们可以使用广度优先搜索的方法，从节点 $0$ 出发，搜索其他所有节点，过程中，如果遇到需要变更方向的边，则累加一次变更方向的次数。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是题目中节点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1466.Reorder%20Routes%20to%20Make%20All%20Paths%20Lead%20to%20the%20City%20Zero/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minReorder(int n, int[][] connections) {
                // 方法一递归遍历同一张邻接表，沿途累计需要改向的边。道路连成一条链时，调用深度等于结点数。广搜从 0 按层向外，第一次见到邻点时加上边权，访问顺序与递归不同。
                List<int[]>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : connections) {
                    int a = e[0], b = e[1];
                    g[a].add(new int[] {b, 1});
                    g[b].add(new int[] {a, 0});
                }
                Deque<Integer> q = new ArrayDeque<>();
                q.offer(0);
                boolean[] vis = new boolean[n];
                // 1. 记录已访问的位置 0。若其他路径也能到达这里，需要判断标记的有效期。
                vis[0] = true;
                int ans = 0;
                while (!q.isEmpty()) {
                    int a = q.poll();
                    for (int[] e : g[a]) {
                        int b = e[0], c = e[1];
                        if (!vis[b]) {
                            // 2. 记录已访问的位置 b。若其他路径也能到达这里，需要判断标记的有效期。
                            vis[b] = true;
                            q.offer(b);
                            // 3. 本轮对 ans 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
                            ans += c;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 显式栈
     * 忽略方向后这是一棵树。从 $0$ 向外走时，沿原方向离开的边必须翻转。 $n$ 可以到 $5× 10^4$。一条链上第一次递归总是走向唯一的孩子，深度就是 $n$，会超出默认递归上限。 每条树边的代价在离开父节点时就已经确定，不必等子树返回后再相加。 因此用显式栈从 $0$ 遍历。弹出节点后，对每个不是父节点的邻点加上边权并压栈。正向边权为 $1$，反向边权为 $0$。 题目给定的路线图中有 $n$ 个节点和 $n-1$ 条边，如果我们忽略边的方向，那么这 $n$ 个节点构成了一棵树。而题目需要我们改变某些边的方向，使得每个节点都能到达节点 $0$。 我们不妨考虑从节点 $0$ 出发，到达其他所有节点。方向与题目描述相反，意味着我们在构建图的时候，对于有向边 $[a, b]$，我们应该视为有向边 $[b, a]$。也即是说，如果要从 $a$ 到 $b$，我们需要变更一次方向；如果要从 $b$ 到 $a$，则不需要变更方向。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是题目中节点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1466.Reorder%20Routes%20to%20Make%20All%20Paths%20Lead%20to%20the%20City%20Zero/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int minReorder(int n, int[][] connections) {
                // 忽略方向后这是一棵树。从 0 向外走时，沿原方向离开的边必须翻转。 n 可以到 5\times 10^4。一条链上第一次递归总是走向唯一的孩子，深度就是 n，会超出默认递归上限。 每条树边的代价在离开父节点时就已经确定，不必等子树返回后再相加。 因此用显式栈从 0 遍历。弹出节点后，对每个不是父节点的邻点加上边权并压栈。正向边权为 1，反向边权为 0。
                List<int[]>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : connections) {
                    int a = e[0], b = e[1];
                    g[a].add(new int[] {b, 1});
                    g[b].add(new int[] {a, 0});
                }
                int ans = 0;
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {0, -1});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int a = cur[0], fa = cur[1];
                    for (int[] e : g[a]) {
                        int b = e[0], c = e[1];
                        if (b != fa) {
                            // 本轮对 ans 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
                            ans += c;
                            stk.push(new int[] {b, a});
                        }
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1466, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1466,\"name\":\"minReorder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6,[[0,1],[1,3],[2,3],[4,0],[4,5]]],\"expected\":3},{\"inputs\":[5,[[1,0],[1,2],[3,2],[3,4]]],\"expected\":2},{\"inputs\":[3,[[1,0],[2,0]]],\"expected\":0}]}";
}
