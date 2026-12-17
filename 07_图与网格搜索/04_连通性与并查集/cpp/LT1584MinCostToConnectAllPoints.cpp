// LeetCode 1584 · 连接所有点的最小费用 / Min Cost to Connect All Points · Medium
// 配套笔记  ../LT_1584_图与网格搜索_连接所有点的最小费用.md
// 求所有点连通的最小总边权，是 MST 而非单源最短路。
// 手算样例 1（参数列表 → 参考结果）  [[[0,0],[2,2],[3,10],[5,2],[7,0]]] → 20
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #365
// https://leetcode.cn/problems/min-cost-to-connect-all-points/
// 朴素 Prim 算法、Kruskal 算法
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1584.Min%20Cost%20to%20Connect%20All%20Points/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 朴素 Prim 算法
// 用曼哈顿距离连接全部点，求最小生成树。点数 $n≤ 1000$，完全图有 $O(n^2)$ 条边，适合稠密图算法。 朴素 Prim：维护每个点到当前树的距离，每次选未访问的最近顶点加入，并用它更新其余点。 $n$ 轮、每轮扫 $n$ 个点，时间为 $O(n^2)$。 我们定义一个数组 $dist$，其中 $dist[i]$ 表示点 $i$ 到当前生成树的距离，初始时 $dist[0] = 0$，其余均为 $+\infty$，定义一个数组 $vis$，其中 $vis[i]$ 表示点 $i$ 是否在生成树中，初始时所有点均不在生成树中，定义一个二维数组 $g$，其中 $g[i][j]$ 表示点 $i$ 到点 $j$ 的距离，那么我们的目标是将所有点都加入到生成树中，且总费用最小。 我们每次从不在生成树中的点中选取一个距离最小的点 $i$，将点 $i$ 加入到生成树中，并将 $i$ 到其它点的距离更新到 $dist$ 数组中，直到所有点都在生成树中为止。
// 该算法适用于稠密图，时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1584.Min%20Cost%20to%20Connect%20All%20Points/README.md
namespace method1 {
class Solution {
public:
    int minCostConnectPoints(vector<vector<int>>& points) {
        int n = points.size();
        int g[n][n];
        for (int i = 0; i < n; ++i) {
            int x1 = points[i][0], y1 = points[i][1];
            // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < n; ++j) {
                int x2 = points[j][0], y2 = points[j][1];
                int t = abs(x1 - x2) + abs(y1 - y2);
                g[i][j] = t;
                g[j][i] = t;
            }
        }
        int dist[n];
        bool vis[n];
        memset(dist, 0x3f, sizeof(dist));
        memset(vis, false, sizeof(vis));
        dist[0] = 0;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int j = -1;
            for (int k = 0; k < n; ++k) {
                if (!vis[k] && (j == -1 || dist[k] < dist[j])) {
                    j = k;
                }
            }
            // 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
            vis[j] = true;
            ans += dist[j];
            for (int k = 0; k < n; ++k) {
                if (!vis[k]) {
                    dist[k] = min(dist[k], g[j][k]);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · Kruskal 算法
// Prim 始终维护切边，实现依赖邻接矩阵。Kruskal 则把全部边按权排序，用并查集按序加边，连通时即停。边数为 $O(n^2)$，排序占主导，适合希望按边处理的写法。 我们先将所有边按照长度由小到大进行排序，循环遍历每条边，逐个加入到图中，当所有点达到一个连通状态时，退出循环，返回此时的总费用即可。
// 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为边的数量，本题中 m = n^2。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1584.Min%20Cost%20to%20Connect%20All%20Points/README.md
namespace method2 {
class Solution {
public:
    vector<int> p;

    int minCostConnectPoints(vector<vector<int>>& points) {
        int n = points.size();
        vector<vector<int>> g;
        for (int i = 0; i < n; ++i) {
            int x1 = points[i][0], y1 = points[i][1];
            // 1. 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < n; ++j) {
                int x2 = points[j][0], y2 = points[j][1];
                g.push_back({abs(x1 - x2) + abs(y1 - y2), i, j});
            }
        }
        // 2. 直接重排 g 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(g.begin(), g.end());
        p.resize(n);
        for (int i = 0; i < n; ++i) p[i] = i;
        int ans = 0;
        for (auto& e : g) {
            int cost = e[0], i = e[1], j = e[2];
            if (find(i) == find(j)) continue;
            p[find(i)] = find(j);
            // 3. 本轮对 ans 的贡献是 cost。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cost;
            if (--n == 1) return ans;
        }
        return 0;
    }

    int find(int x) {
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }
};
}

// 解法 3 · 并查集、哈希集合、栈
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/min-cost-to-connect-all-points.cpp
namespace method3 {
// Time:  O(n^2)
// Space: O(n)

class Solution {
public:
    int minCostConnectPoints(vector<vector<int>>& points) {
        int result = 0, u = 0;  // we can start from any node as u
        vector<int> dist(size(points), numeric_limits<int>::max());
        unordered_set<int> lookup;
        for (int i = 0; i < size(points) - 1; ++i) {
            int x0 = points[u][0], y0 = points[u][1];
            lookup.emplace(u);
            for (int v = 0; v < size(points); ++v) {
                if (lookup.count(v)) {
                    continue;
                }
                dist[v] = min(dist[v], abs(points[v][0] - x0) + abs(points[v][1] - y0));
            }
            int val = numeric_limits<int>::max();
            for (int v = 0; v < size(dist); ++v) {
                // 边界自测  令 dist[v] 恰好等于 val，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (dist[v] < val) {
                    val = dist[v];
                    u = v;
                }
            }
            dist[u] = numeric_limits<int>::max();  // used
            result += val;
        }
        return result;
    }
};
}

using Solution = method1::Solution;
