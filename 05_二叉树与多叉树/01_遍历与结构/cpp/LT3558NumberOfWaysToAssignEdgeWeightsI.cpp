// LeetCode 3558 · 给边赋权值的方案数 I / Number of Ways to Assign Edge Weights I · Medium
// 配套笔记  ../LT_3558_二叉树与多叉树_给边赋权值的方案数_I.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2]]] → 1
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1482
// https://leetcode.cn/problems/number-of-ways-to-assign-edge-weights-i/
// DFS + 数学、显式栈 + 数学、BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3558.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3558.%20Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 数学
// 以 dfs(j, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 从 $1$ 到最深叶子的路径有 $d$ 条边，每条赋 $1$ 或 $2$，代价为奇数当且仅当有奇数条 $1$。其余边任意。 从 $d$ 条中选奇数条的方案数为 $2^{d-1}$（ $d=0$ 时为 $0$）。DFS 求深度后快速幂即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3558.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I/README.md
namespace method1 {
class Solution {
public:
    int assignEdgeWeights(vector<vector<int>>& edges) {
        int n = edges.size() + 1;
        vector<vector<int>> g(n + 1);

        for (auto& e : edges) {
            int u = e[0];
            int v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }

        auto dfs = [&](this auto&& dfs, int i, int fa) -> int {
            int res = 0;
            for (int j : g[i]) {
                if (j != fa) {
                    // res 是滚动维护的历史最大值。新候选 dfs(j, i) + 1 不能改进时保留原值。
                    res = max(res, dfs(j, i) + 1);
                }
            }
            return res;
        };

        return pow(2, dfs(1, 0) - 1, 1000000007);
    }

private:
    long long pow(long long a, int n, int mod) {
        long long res = 1;
        while (n > 0) {
            if (n & 1) {
                res = res * a % mod;
            }
            a = a * a % mod;
            n >>= 1;
        }
        return res;
    }
};
}

// 解法 2 · 显式栈 + 数学
// 从 $1$ 到最深叶子的路径有 $d$ 条边，每条赋 $1$ 或 $2$，代价为奇数当且仅当有奇数条 $1$。其余边任意。从 $d$ 条中选奇数条的方案数为 $2^{d-1}$（ $d = 0$ 时为 $0$）。 $n ≤ 10^5$。从根递归进入孩子，链上的调用深度就是 $n$，会超出递归栈。这条深度只是根到某点的边数，兄弟的访问顺序不影响最大值。 因此用显式栈保存 $(\text{节点}, \text{父节点}, \text{深度})$。弹出时更新最大深度，并把父节点以外的邻居以深度加一压入。得到 $d$ 后再对 $2^{d-1}$ 做快速幂。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3558.Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I/README.md
namespace method2 {
class Solution {
public:
    int assignEdgeWeights(vector<vector<int>>& edges) {
        int n = edges.size() + 1;
        vector<vector<int>> g(n + 1);
        for (auto& e : edges) {
            int u = e[0];
            int v = e[1];
            g[u].push_back(v);
            g[v].push_back(u);
        }
        int d = 0;
        vector<array<int, 3>> stk{{1, 0, 0}};
        while (!stk.empty()) {
            auto [i, fa, dep] = stk.back();
            stk.pop_back();
            // d 是滚动维护的历史最大值。新候选 dep 不能改进时保留原值。
            d = max(d, dep);
            for (int j : g[i]) {
                if (j != fa) {
                    stk.push_back({j, i, dep + 1});
                }
            }
        }
        return pow(2, d - 1, 1000000007);
    }

private:
    long long pow(long long a, int n, int mod) {
        long long res = 1;
        while (n > 0) {
            if (n & 1) {
                res = res * a % mod;
            }
            a = a * a % mod;
            n >>= 1;
        }
        return res;
    }
};
}

// 解法 3 · BFS
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3558.%20Number%20of%20Ways%20to%20Assign%20Edge%20Weights%20I
namespace method3 {
class Solution {
 public:
  int assignEdgeWeights(vector<vector<int>>& edges) {
    const int n = edges.size() + 1;
    vector<vector<int>> graph(n + 1);

    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      graph[u].push_back(v);
      graph[v].push_back(u);
    }

    queue<int> q{{1}};
    vector<bool> seen(n + 1);
    // 1. 记录已访问的位置 1。若其他路径也能到达这里，需要判断标记的有效期。
    seen[1] = true;
    int step = 0;

    for (step = 0; !q.empty(); ++step)
      // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
      for (int sz = q.size(); sz > 0; --sz) {
        const int u = q.front();
        q.pop();
        for (const int v : graph[u])
          if (!seen[v]) {
            q.push(v);
            // 3. 记录已访问的位置 v。若其他路径也能到达这里，需要判断标记的有效期。
            seen[v] = true;
          }
      }

    return step > 0 ? modPow(2, step - 2) : 0;
  }

 private:
  static constexpr int kMod = 1'000'000'007;

  long modPow(long x, long n) {
    if (n == 0)
      return 1;
    if (n % 2 == 1)
      return x * modPow(x % kMod, (n - 1)) % kMod;
    return modPow(x * x % kMod, (n / 2)) % kMod;
  }
};
}

using Solution = method1::Solution;
