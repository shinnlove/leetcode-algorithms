// LeetCode 2925 · 在树上执行操作以后得到的最大分数 / Maximum Score After Applying Operations on a Tree · Medium
// 配套笔记  ../LT_2925_动态规划_在树上执行操作以后得到的最大分数.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2],[0,3],[2,4],[4,5]],[5,2,5,2,1,1]] → 11
// 自测  用一棵叶子树或长度为 1 的区间开始，分清局部子问题的返回值和整个问题的目标。
// 11_动态规划 / 07_区间与树形DP · 全局 #1802
// https://leetcode.cn/problems/maximum-score-after-applying-operations-on-a-tree/
// 树形 DP、树形 DP + 显式栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2925.Maximum%20Score%20After%20Applying%20Operations%20on%20a%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 树形 DP
// 以 dfs(j, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 树上每条根到叶的路径必须留下至少一个未选节点，其余节点值可计入得分。若直接枚举每个点选或不选，需保证所有路径约束，状态过多。树形 DP 把约束收束到子树：要么不选根，则子树可全选；要么选根，则每个子树内部仍须各自留下一个未选点。 $dfs$ 返回子树总和以及「满足路径约束的最大选取」。叶子只能不选自身才能留下未选点，故第二维为 $0$。非叶取 $max(values[i]+b, a)$，其中 $a$ 为子树全和、 $b$ 为子树均已合法。答案是根的第二维。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2925.Maximum%20Score%20After%20Applying%20Operations%20on%20a%20Tree/README.md
namespace method1 {
class Solution {
public:
    long long maximumScoreAfterOperations(vector<vector<int>>& edges, vector<int>& values) {
        int n = values.size();
        vector<int> g[n];
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].emplace_back(b);
            g[b].emplace_back(a);
        }
        using ll = long long;
        function<pair<ll, ll>(int, int)> dfs = [&](int i, int fa) -> pair<ll, ll> {
            ll a = 0, b = 0;
            bool leaf = true;
            for (int j : g[i]) {
                if (j != fa) {
                    auto [aa, bb] = dfs(j, i);
                    a += aa;
                    b += bb;
                    leaf = false;
                }
            }
            if (leaf) {
                return {values[i], 0LL};
            }
            return {values[i] + a, max(values[i] + b, a)};
        };
        auto [_, b] = dfs(0, -1);
        return b;
    }
};
}

// 解法 2 · 树形 DP + 显式栈
// 每条从根到叶子的路径都必须留下至少一个未选节点，其余节点的值可以计入得分。若对每个节点分别枚举选或不选，还要同时满足全部路径约束，状态规模随路径数增长，在 $n ≤ 2 × 10^4$ 时无法承受。把决策收束到子树之后，当前节点不选则各子树可以整棵取走，当前节点选中则每个子树内部仍须各自合法；这两种选择只依赖子树全和与合法得分，与子节点的处理顺序无关。沿一条链递归填写这对数值时，调用深度等于节点数，会超出 Python 的递归上限。因此栈中保存 $(\text{节点}, \text{父节点}, \text{状态})$：状态 $0$ 先压入退出标记再压入子节点，状态 $1$ 在子结果就绪后写入当前节点。叶子的第二维为 $0$，非叶取 $max(values[i]+b, a)$，答案是根的第二维。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2925.Maximum%20Score%20After%20Applying%20Operations%20on%20a%20Tree/README.md
namespace method2 {
class Solution {
public:
    long long maximumScoreAfterOperations(vector<vector<int>>& edges, vector<int>& values) {
        int n = values.size();
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].emplace_back(b);
            g[b].emplace_back(a);
        }
        using ll = long long;
        vector<pair<ll, ll>> sub(n);
        vector<array<int, 3>> stk{{0, -1, 0}};
        while (!stk.empty()) {
            auto [i, fa, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                stk.push_back({i, fa, 1});
                for (int j : g[i]) {
                    if (j != fa) {
                        stk.push_back({j, i, 0});
                    }
                }
            } else {
                ll a = 0, b = 0;
                bool leaf = true;
                for (int j : g[i]) {
                    if (j != fa) {
                        leaf = false;
                        a += sub[j].first;
                        b += sub[j].second;
                    }
                }
                if (leaf) {
                    sub[i] = {values[i], 0};
                } else {
                    sub[i] = {values[i] + a, max(values[i] + b, a)};
                }
            }
        }
        return sub[0].second;
    }
};
}

// 解法 3 · 深度优先搜索
// 以 dfs(tree, v, u, values) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2925.%20Maximum%20Score%20After%20Applying%20Operations%20on%20a%20Tree
namespace method3 {
class Solution {
 public:
  long long maximumScoreAfterOperations(vector<vector<int>>& edges,
                                        vector<int>& values) {
    vector<vector<int>> tree(values.size());

    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      tree[u].push_back(v);
      tree[v].push_back(u);
    }

    return accumulate(values.begin(), values.end(), 0L) -
           dfs(tree, 0, /*prev=*/-1, values);
  }

 private:
  // Returns the minimum of sum to be reduced.
  long dfs(const vector<vector<int>>& tree, int u, int prev,
           const vector<int>& values) {
    if (u > 0 && tree[u].size() == 1)
      // 需要交出的状态是 values[u]。从这一格反推，检查最小输入时是否已经填入了正确初值。
      return values[u];
    long childrenSum = 0;
    for (const int v : tree[u])
      if (v != prev)
        childrenSum += dfs(tree, v, u, values);
    return min(childrenSum, static_cast<long>(values[u]));
  }
};
}

using Solution = method1::Solution;
