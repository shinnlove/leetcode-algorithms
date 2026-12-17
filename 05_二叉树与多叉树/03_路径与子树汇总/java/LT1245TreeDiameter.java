package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;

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
 * LeetCode 1245 · 树的直径 / Tree Diameter · Medium
 * 配套笔记  ../LT_1245_二叉树与多叉树_树的直径.md
 * 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2]]] → 2
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #614
 * https://leetcode.cn/problems/tree-diameter/
 * 两次 DFS、两次显式栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1245.Tree%20Diameter/README.md
 */
public class LT1245TreeDiameter {
    public int treeDiameter(int[][] edges) {
        return new Method1.Solution().treeDiameter(edges);
    }

    public int treeDiameterV2(int[][] edges) {
        return new Method2.Solution().treeDiameter(edges);
    }

    /**
     * 解法 1 · 两次 DFS
     * 以 dfs(0, -1, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 树的直径是最长简单路径。 $n ≤ 10^4$，枚举所有端点对过慢。树上任意点出发的最远点必为某条直径的一端，再从该端走最远即得直径。 两次 DFS：第一次从 $0$ 找到最远点 $a$，第二次从 $a$ 得到距离即为直径长度。树无环，DFS 与 BFS 等价于求最远点。 我们首先任选一个节点，从该节点开始进行深度优先搜索，找到距离该节点最远的节点，记为节点 $a$。然后从节点 $a$ 开始进行深度优先搜索，找到距离节点 $a$ 最远的节点，记为节点 $b$。可以证明，节点 $a$ 和节点 $b$ 之间的路径即为树的直径。 相似题目： - 1522. N 叉树的直径 🔒
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1245.Tree%20Diameter/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private int ans;
            private int a;

            public int treeDiameter(int[][] edges) {
                // 树的直径是最长简单路径。 n \le 10^4，枚举所有端点对过慢。树上任意点出发的最远点必为某条直径的一端，再从该端走最远即得直径。 两次 DFS：第一次从 0 找到最远点 a，第二次从 a 得到距离即为直径长度。树无环，DFS 与 BFS 等价于求最远点。
                int n = edges.length + 1;
                g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                dfs(0, -1, 0);
                dfs(a, -1, 0);
                return ans;
            }

            private void dfs(int i, int fa, int t) {
                for (int j : g[i]) {
                    if (j != fa) {
                        dfs(j, i, t + 1);
                    }
                }
                if (ans < t) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2。
                    ans = t;
                    a = i;
                }
            }
        }
    }

    /**
     * 解法 2 · 两次显式栈
     * 树的直径是最长简单路径的边数。 $n ≤ 10^4$，枚举所有端点对再两两求距离无法接受。从任意一点走到最远的点，一定是某条直径的一个端点，再从该端点走到最远就得到直径长度。沿一条链递归时调用深度等于节点数，长度达到 $1000$ 就会超出 Python 的递归上限。因此每次搜索用栈保存 $(\text{节点}, \text{父节点}, \text{距离})$：弹出时若距离更大就记下当前点，再把其余邻接点以距离加一压入。第一次从 $0$ 得到端点 $a$，第二次从 $a$ 得到的最远距离就是直径。 我们从节点 $0$ 出发，用显式栈找出离它最远的节点 $a$，再从 $a$ 做同样的搜索。第二次得到的最远距离就是树的直径。 栈里每个元素是 $(i, fa, t)$，表示走到节点 $i$、父节点为 $fa$、已经经过 $t$ 条边。弹出后如果 $t$ 更大，就更新最远点和答案，然后把除父节点以外的邻接点以距离 $t + 1$ 压入。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1245.Tree%20Diameter/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int treeDiameter(int[][] edges) {
                // 树的直径是最长简单路径的边数。 n \le 10^4，枚举所有端点对再两两求距离无法接受。从任意一点走到最远的点，一定是某条直径的一个端点，再从该端点走到最远就得到直径长度。沿一条链递归时调用深度等于节点数，长度达到 1000 就会超出 Python 的递归上限。因此每次搜索用栈保存 (节点, 父节点, 距离)：弹出时若距离更大就记下当前点，再把其余邻接点以距离加一压入。第一次从 0 得到端点 a，第二次从 a 得到的最远距离就是直径。
                int n = edges.length + 1;
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : edges) {
                    int a = e[0], b = e[1];
                    g[a].add(b);
                    g[b].add(a);
                }
                int node = farthest(g, 0)[0];
                return farthest(g, node)[1];
            }

            private int[] farthest(List<Integer>[] g, int start) {
                int ans = 0, node = start;
                Deque<int[]> stk = new ArrayDeque<>();
                stk.push(new int[] {start, -1, 0});
                while (!stk.isEmpty()) {
                    int[] cur = stk.pop();
                    int i = cur[0], fa = cur[1], t = cur[2];
                    // 1. 边界自测  令 ans 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (ans < t) {
                        ans = t;
                        // 2. 样例 1 中，观察本行执行后 node 的变化（节选）  2 → 0 → 1。
                        node = i;
                    }
                    for (int j : g[i]) {
                        if (j != fa) {
                            stk.push(new int[] {j, i, t + 1});
                        }
                    }
                }
                return new int[] {node, ans};
            }
        }
    }


    /**
     * 解法 3 · 哈希集合、层次、队列
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1245.java
     */
    public static class Method3 {
        public static class Solution {
        /**
         * One of the key to solving this problem is:
         * 1. handle the input, it's a 2-d array, so build an adjancy list;
         * 2. also realize it could be N-ary tree instead of binary tree
         * <p>
         * Following the hints:
         * 1. we could start from any node to do BFS, find the furthest node it can find, call it node B;
         * 2. then start BFS from node B, find the furthest node it can reach, call it node C
         * 3. The distance between B and C is the tree's diameter
         */
        public int treeDiameter(int[][] edges) {
            List<List<Integer>> adjList = new ArrayList<>();
            int n = edges.length;
            for (int i = 0; i <= n; i++) {
                // 1. 样例 1 中，观察本行执行后 adjList 的变化（节选）  [[]] → [[],[]] → [[],[],[]]。
                adjList.add(new ArrayList<>());
            }
            for (int[] edge : edges) {
                adjList.get(edge[0]).add(edge[1]);
                adjList.get(edge[1]).add(edge[0]);
            }
            int[] result1 = bfs(0, adjList);
            int[] result2 = bfs(result1[0], adjList);
            return result2[1];
        }

        //we return an array which consists of two elements only: the 1st one is the node where the BFS could travel the furthest to, the 2nd element is the distance
        //the reason we write it this way is so that we can reuse this BFS method.
        private int[] bfs(int startNode, List<List<Integer>> adjList) {
            Queue<Integer> queue = new ArrayDeque<>();
            queue.offer(startNode);
            int distance = -1;
            Set<Integer> visited = new HashSet<>();
            visited.add(startNode);
            int[] result = new int[2];
            while (!queue.isEmpty()) {
                // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                int size = queue.size();
                for (int i = 0; i < size; i++) {
                    Integer curr = queue.poll();
                    for (int next : adjList.get(curr)) {
                        if (visited.add(next)) {
                            queue.offer(next);
                        }
                    }
                    if (i == 0) {
                        result[0] = curr;
                    }
                }
                distance++;
            }
            result[1] = distance;
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1245, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1245,\"name\":\"treeDiameter\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[0,1],[0,2]]],\"expected\":2},{\"inputs\":[[[0,1],[1,2],[2,3],[1,4],[4,5]]],\"expected\":4}]}";
}
