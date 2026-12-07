package com.shinnlove.springall.algorithm.leetcode.graph_07.mst;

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
 * LeetCode 1168 · 水资源分配优化 / Optimize Water Distribution in a Village · Hard
 * 07_图与网格搜索 / 05_生成树与关键边 · 全局 #1981
 * https://leetcode.cn/problems/optimize-water-distribution-in-a-village/
 * Kruskal 算法（最小生成树）、题解实现、堆
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1168.Optimize%20Water%20Distribution%20in%20a%20Village/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1168.%20Optimize%20Water%20Distribution%20in%20a%20Village
 */
public class LT1168OptimizeWaterDistributionInAVillage {
    public int minCostToSupplyWater(int n, int[] wells, int[][] pipes) {
        return new Method1.Solution().minCostToSupplyWater(n, wells, pipes);
    }

    public int minCostToSupplyWaterV2(int n, int[] wells, int[][] pipes) {
        return new Method2.Solution().minCostToSupplyWater(n, wells, pipes);
    }

    public int minCostToSupplyWaterV3(int n, int[] wells, int[][] pipes) {
        return new Method3.Solution().minCostToSupplyWater(n, wells, pipes);
    }

    /**
     * 解法 1 · Kruskal 算法（最小生成树）
     * 每座房屋可自建井或经管道连到已有水源。引入虚点 $0$，建井视为 $0$ 到该房屋的边，问题化为 $n+1$ 个点的最小生成树。边按费用排序后用并查集合并，连通块从 $n$ 减到 $0$（虚点与 $n$ 座房屋已全连通）即得最小费用。
     * 时间复杂度 O((m + n) log (m + n))，空间复杂度 O(m + n)。其中 m 和 n 分别是 pipes 数组和 wells 数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1168.Optimize%20Water%20Distribution%20in%20a%20Village/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;

            public int minCostToSupplyWater(int n, int[] wells, int[][] pipes) {
                int[][] nums = Arrays.copyOf(pipes, pipes.length + n);
                for (int i = 0; i < n; i++) {
                    nums[pipes.length + i] = new int[] {0, i + 1, wells[i]};
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums, (a, b) -> a[2] - b[2]);
                p = new int[n + 1];
                for (int i = 0; i <= n; i++) {
                    p[i] = i;
                }
                int ans = 0;
                for (var x : nums) {
                    int a = x[0], b = x[1], c = x[2];
                    int pa = find(a), pb = find(b);
                    if (pa != pb) {
                        p[pa] = pb;
                        ans += c;
                        if (--n == 0) {
                            return ans;
                        }
                    }
                }
                return ans;
            }

            private int find(int x) {
                if (p[x] != x) {
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 2 · 并查集与排序
     * 方法一将并查集内联。方法二抽出按大小合并的 `UnionFind`，`union` 回报是否真正合并，主循环只累加费用并计数。构图与 Kruskal 顺序不变。
     * n 个顶点、m 条边，先排序后并查集合并。O(m log(m+1)+mα(n)) 时间，O(m+n) 辅助上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1168.Optimize%20Water%20Distribution%20in%20a%20Village/README.md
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
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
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
            public int minCostToSupplyWater(int n, int[] wells, int[][] pipes) {
                int[][] nums = Arrays.copyOf(pipes, pipes.length + n);
                for (int i = 0; i < n; i++) {
                    nums[pipes.length + i] = new int[] {0, i + 1, wells[i]};
                }
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums, (a, b) -> a[2] - b[2]);
                UnionFind uf = new UnionFind(n + 1);
                int ans = 0;
                for (var x : nums) {
                    int a = x[0], b = x[1], c = x[2];
                    // 合并的是两个代表元；连通分量的计数只在它们原先不同时变化。
                    if (uf.union(a, b)) {
                        ans += c;
                        if (--n == 0) {
                            break;
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 堆
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 O((／V／ + ／E／)log (／V／ + ／E／))，空间 O(／V／ + ／E／)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1168.%20Optimize%20Water%20Distribution%20in%20a%20Village
     */
    public static class Method3 {
        public static class Solution {
          public int minCostToSupplyWater(int n, int[] wells, int[][] pipes) {
            int ans = 0;
            List<Pair<Integer, Integer>>[] graph = new List[n + 1];
            Queue<Pair<Integer, Integer>> minHeap =
                new PriorityQueue<>(Comparator.comparingInt(Pair::getKey)); // (d, u)

            for (int i = 0; i <= n; ++i)
              graph[i] = new ArrayList<>();

            for (int[] pipe : pipes) {
              final int u = pipe[0];
              final int v = pipe[1];
              final int w = pipe[2];
              graph[u].add(new Pair<>(v, w));
              graph[v].add(new Pair<>(u, w));
            }

            // Connect virtual 0 with nodes 1 to n.
            for (int i = 0; i < n; ++i) {
              graph[0].add(new Pair<>(i + 1, wells[i]));
              minHeap.offer(new Pair<>(wells[i], i + 1));
            }

            Set<Integer> mst = new HashSet<>(Arrays.asList(0));

            while (mst.size() < n + 1) {
              final int d = minHeap.peek().getKey();
              // 取出当前优先级最高的候选，后续更新可能产生新的候选。
              final int u = minHeap.poll().getValue();
              if (mst.contains(u))
                continue;
              // Add the new vertex.
              mst.add(u);
              ans += d;
              // Expand if possible.
              for (Pair<Integer, Integer> pair : graph[u]) {
                final int v = pair.getKey();
                final int w = pair.getValue();
                if (!mst.contains(v))
                  minHeap.offer(new Pair<>(w, v));
              }
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1168, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1168,\"name\":\"minCostToSupplyWater\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3,[1,2,2],[[1,2,1],[2,3,1]]],\"expected\":3},{\"inputs\":[2,[1,1],[[1,2,1]]],\"expected\":2}]}";
}
