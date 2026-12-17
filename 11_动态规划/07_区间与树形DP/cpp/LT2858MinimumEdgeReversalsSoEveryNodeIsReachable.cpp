// LeetCode 2858 · 可以到达每一个节点的最少边反转次数 / Minimum Edge Reversals So Every Node Is Reachable · Hard
// 配套笔记  ../LT_2858_动态规划_可以到达每一个节点的最少边反转次数.md
// 手算样例 1（参数列表 → 参考结果）  [4,[[2,0],[2,1],[1,3]]] → [1,1,0,2]
// 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
// 11_动态规划 / 07_区间与树形DP · 全局 #1654
// https://leetcode.cn/problems/minimum-edge-reversals-so-every-node-is-reachable/
// 树形 DP、换根 + 显式栈、DFS、记忆化、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2858.Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2858.%20Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 树形 DP
// 以 dfs(j, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 以每个结点为根，统计把整棵树定向为自己可达所需的最少翻边。先以 $0$ 为根 DFS，把逆边计入 $ans[0]$；换根时沿边走一步，答案增减 $1$ 或 $-1$，一次再 DFS 即可得到全部根的答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2858.Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable/README.md
namespace method1 {
class Solution {
public:
    vector<int> minEdgeReversals(int n, vector<vector<int>>& edges) {
        vector<pair<int, int>> g[n];
        vector<int> ans(n);
        for (auto& e : edges) {
            int x = e[0], y = e[1];
            g[x].emplace_back(y, 1);
            g[y].emplace_back(x, -1);
        }
        function<void(int, int)> dfs = [&](int i, int fa) {
            for (auto& [j, k] : g[i]) {
                if (j != fa) {
                    ans[0] += k < 0;
                    dfs(j, i);
                }
            }
        };
        function<void(int, int)> dfs2 = [&](int i, int fa) {
            for (auto& [j, k] : g[i]) {
                if (j != fa) {
                    ans[j] = ans[i] + k;
                    dfs2(j, i);
                }
            }
        };
        dfs(0, -1);
        dfs2(0, -1);
        return ans;
    }
};
}

// 解法 2 · 换根 + 显式栈
// 以每个结点为根，统计把整棵树定向为从该点可达所需的最少翻边。 $n ≤ 10^5$，对每个根各搜一次是 $O(n^2)$；从 $0$ 递归统计逆边，链上的调用深度就是 $n$，会超出递归栈。 先把有向边 $x \to y$ 记成从 $x$ 走向 $y$ 的权 $1$、从 $y$ 走回 $x$ 的权 $-1$。以 $0$ 为根时，走向孩子的权为负就说明这条边背离根，需要翻一次。换根走到孩子 $j$ 时，答案变成 $ans[i] + k$：权 $1$ 表示原来顺着走、换根后要翻，权 $-1$ 表示原来要翻、换根后不用再翻。 两次遍历都用显式栈，从父节点走向孩子。第一次只累加根 $0$ 的逆边，第二次按上面的增量写下每个新根。栈里保存 $(\text{节点}, \text{父节点})$，父节点的答案写好之后再处理孩子。
// 时间复杂度 O(n)，空间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2858.Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable/README.md
namespace method2 {
class Solution {
public:
    vector<int> minEdgeReversals(int n, vector<vector<int>>& edges) {
        vector<vector<pair<int, int>>> g(n);
        vector<int> ans(n);
        for (auto& e : edges) {
            int x = e[0], y = e[1];
            g[x].emplace_back(y, 1);
            g[y].emplace_back(x, -1);
        }
        vector<pair<int, int>> stk{{0, -1}};
        while (!stk.empty()) {
            auto [i, fa] = stk.back();
            stk.pop_back();
            for (auto& [j, k] : g[i]) {
                if (j != fa) {
                    ans[0] += k < 0;
                    stk.emplace_back(j, i);
                }
            }
        }
        stk.emplace_back(0, -1);
        while (!stk.empty()) {
            auto [i, fa] = stk.back();
            stk.pop_back();
            for (auto& [j, k] : g[i]) {
                if (j != fa) {
                    ans[j] = ans[i] + k;
                    stk.emplace_back(j, i);
                }
            }
        }
        return ans;
    }
};
}

// 解法 3 · DFS、记忆化、动态规划
// 以 dfs(graph, 0, seen, ans) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2858.%20Minimum%20Edge%20Reversals%20So%20Every%20Node%20Is%20Reachable
namespace method3 {
class Solution {
 public:
  vector<int> minEdgeReversals(int n, vector<vector<int>>& edges) {
    vector<int> ans(n);
    vector<vector<pair<int, bool>>> graph(n);
    vector<bool> seen(n);

    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      graph[u].emplace_back(v, /*isForward=*/true);
      graph[v].emplace_back(u, /*isForward=*/false);
    }

    vector<int> mem(n, -1);
    ans[0] = minEdgeReversals(graph, 0, seen, mem);
    seen = vector<bool>(n);
    dfs(graph, 0, seen, ans);
    return ans;
  }

 private:
  // Returns the minimum number of edge reversals so node u can reach every
  // node in its subtree.
  int minEdgeReversals(const vector<vector<pair<int, bool>>>& graph, int u,
                       vector<bool>& seen, vector<int>& mem) {
    if (mem[u] != -1)
      // 需要交出的状态是 mem[u]。从这一格反推，检查最小输入时是否已经填入了正确初值。
      return mem[u];
    int res = 0;
    seen[u] = true;
    for (const auto& [v, isForward] : graph[u]) {
      if (seen[v])
        continue;
      seen[v] = true;
      res += minEdgeReversals(graph, v, seen, mem) + (isForward ? 0 : 1);
    }
    return mem[u] = res;
  }

  void dfs(const vector<vector<pair<int, bool>>>& graph, int u,
           vector<bool>& seen, vector<int>& ans) {
    seen[u] = true;
    for (const auto& [v, isForward] : graph[u]) {
      if (seen[v])
        continue;
      seen[v] = true;
      ans[v] = ans[u] + (isForward ? 1 : -1);
      dfs(graph, v, seen, ans);
    }
  }
};
}

using Solution = method1::Solution;
