// LeetCode 1168 · 水资源分配优化 / Optimize Water Distribution in a Village · Hard
// 配套笔记  ../LT_1168_图与网格搜索_水资源分配优化.md
// 手算样例 1（参数列表 → 参考结果）  [3,[1,2,2],[[1,2,1],[2,3,1]]] → 3
// 自测  有多条等权边时，换用其中另一条边后，先检查是否仍然连通，再比较总权重。
// 07_图与网格搜索 / 05_生成树与关键边 · 全局 #1981
// https://leetcode.cn/problems/optimize-water-distribution-in-a-village/
// Kruskal 算法（最小生成树）、题解实现、堆
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1168.Optimize%20Water%20Distribution%20in%20a%20Village/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1168.%20Optimize%20Water%20Distribution%20in%20a%20Village
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Kruskal 算法（最小生成树）
// 每座房屋可自建井或经管道连到已有水源。引入虚点 $0$，建井视为 $0$ 到该房屋的边，问题化为 $n+1$ 个点的最小生成树。边按费用排序后用并查集合并，连通块从 $n$ 减到 $0$（虚点与 $n$ 座房屋已全连通）即得最小费用。
// 时间复杂度 O((m + n) log (m + n))，空间复杂度 O(m + n)。其中 m 和 n 分别是 pipes 数组和 wells 数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1168.Optimize%20Water%20Distribution%20in%20a%20Village/README.md
namespace method1 {
class Solution {
public:
    int minCostToSupplyWater(int n, vector<int>& wells, vector<vector<int>>& pipes) {
        for (int i = 0; i < n; ++i) {
            pipes.push_back({0, i + 1, wells[i]});
        }
        sort(pipes.begin(), pipes.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[2] < b[2];
        });
        int p[n + 1];
        iota(p, p + n + 1, 0);
        function<int(int)> find = [&](int x) {
            if (p[x] != x) {
                // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                p[x] = find(p[x]);
            }
            return p[x];
        };
        int ans = 0;
        for (const auto& x : pipes) {
            int pa = find(x[0]), pb = find(x[1]);
            if (pa == pb) {
                continue;
            }
            p[pa] = pb;
            // 2. 本轮对 ans 的贡献是 x[2]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += x[2];
            if (--n == 0) {
                break;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 并查集与排序
// 方法一将并查集内联。方法二抽出按大小合并的 `UnionFind`，`union` 回报是否真正合并，主循环只累加费用并计数。构图与 Kruskal 顺序不变。
// n 个顶点、m 条边，先排序后并查集合并。O(m log(m+1)+mα(n)) 时间，O(m+n) 辅助上界。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1168.Optimize%20Water%20Distribution%20in%20a%20Village/README.md
namespace method2 {
class UnionFind {
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    bool unite(int a, int b) {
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

    int find(int x) {
        if (p[x] != x) {
            // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    int minCostToSupplyWater(int n, vector<int>& wells, vector<vector<int>>& pipes) {
        for (int i = 0; i < n; ++i) {
            pipes.push_back({0, i + 1, wells[i]});
        }
        sort(pipes.begin(), pipes.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[2] < b[2];
        });
        UnionFind uf(n + 1);
        int ans = 0;
        for (const auto& x : pipes) {
            if (uf.unite(x[0], x[1])) {
                // 2. 本轮对 ans 的贡献是 x[2]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += x[2];
                if (--n == 0) {
                    break;
                }
            }
        }
        return ans;
    }
};
}

// 解法 3 · 堆
// 时间 O((／V／ + ／E／)log (／V／ + ／E／))，空间 O(／V／ + ／E／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1168.%20Optimize%20Water%20Distribution%20in%20a%20Village
namespace method3 {
class Solution {
 public:
  int minCostToSupplyWater(int n, vector<int>& wells,
                           vector<vector<int>>& pipes) {
    int ans = 0;
    using P = pair<int, int>;
    vector<vector<P>> graph(n + 1);
    // 1. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
    priority_queue<P, vector<P>, greater<>> minHeap;  // (d, u)

    for (const vector<int>& pipe : pipes) {
      const int u = pipe[0];
      const int v = pipe[1];
      const int w = pipe[2];
      graph[u].emplace_back(v, w);
      graph[v].emplace_back(u, w);
    }

    // Connect virtual 0 with nodes 1 to n.
    for (int i = 0; i < n; ++i) {
      graph[0].emplace_back(i + 1, wells[i]);
      minHeap.emplace(wells[i], i + 1);
    }

    unordered_set<int> mst{{0}};

    while (mst.size() < n + 1) {
      const auto [d, u] = minHeap.top();
      minHeap.pop();
      if (mst.contains(u))
        continue;
      // Add the new vertex.
      mst.insert(u);
      // 2. 本轮对 ans 的贡献是 d。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += d;
      // Expand if possible.
      for (const auto [v, w] : graph[u])
        if (!mst.contains(v))
          minHeap.emplace(w, v);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
