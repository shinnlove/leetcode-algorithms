// LeetCode 2973 · 树中每个节点放置的金币数目 / Find Number of Coins to Place in Tree Nodes · Hard
// 配套笔记  ../LT_2973_二叉树与多叉树_树中每个节点放置的金币数目.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,1],[0,2],[0,3],[0,4],[0,5]],[1,2,3,4,5,6]] → [120,1,1,1,1,1]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1907
// https://leetcode.cn/problems/find-number-of-coins-to-place-in-tree-nodes/
// DFS + 排序、显式栈 + 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2973.Find%20Number%20of%20Coins%20to%20Place%20in%20Tree%20Nodes/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 排序
// 以 dfs(b, a) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 子树不足三个节点则放 $1$；否则放三个 $cost$ 乘积的最大值（若为负则 $0$）。乘积最大只可能来自三个最大正数，或两个最小负数配一个最大正数。子树节点可达 $n$，不能把全部 $cost$ 上传。 DFS 返回排序后的值，只保留最小两个与最大三个。合并儿子后排序截断，再算当前节点的答案。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是节点的数目。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2973.Find%20Number%20of%20Coins%20to%20Place%20in%20Tree%20Nodes/README.md
namespace method1 {
class Solution {
public:
    vector<long long> placedCoins(vector<vector<int>>& edges, vector<int>& cost) {
        int n = cost.size();
        vector<long long> ans(n, 1);
        vector<int> g[n];
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        function<vector<int>(int, int)> dfs = [&](int a, int fa) -> vector<int> {
            vector<int> res = {cost[a]};
            for (int b : g[a]) {
                if (b != fa) {
                    auto t = dfs(b, a);
                    res.insert(res.end(), t.begin(), t.end());
                }
            }
            // 直接重排 res 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            sort(res.begin(), res.end());
            int m = res.size();
            if (m >= 3) {
                long long x = 1LL * res[m - 1] * res[m - 2] * res[m - 3];
                long long y = 1LL * res[0] * res[1] * res[m - 1];
                ans[a] = max({0LL, x, y});
            }
            if (m >= 5) {
                res = {res[0], res[1], res[m - 1], res[m - 2], res[m - 3]};
            }
            return res;
        };
        dfs(0, -1);
        return ans;
    }
};
}

// 解法 2 · 显式栈 + 排序
// 子树不足三个节点则放 $1$ 枚金币，否则放置三个开销乘积的最大值，乘积为负时放 $0$。最大乘积只可能是三个最大开销，或两个最小开销配上最大开销。子树节点数可达 $n$，不能把全部开销向上传递，因此每个子树只保留最小的两个和最大的三个。沿一条链递归合并这些值时，调用深度等于节点数， $n$ 达到 $1000$ 就会超出 Python 的递归上限，而 $n$ 最大为 $2 × 10^4$。栈中保存 $(\text{节点}, \text{父节点}, \text{状态})$：状态 $0$ 先压入退出标记再压入子节点，状态 $1$ 在子列表就绪后合并、排序并截断，同时写下当前答案。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是节点的数目。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2973.Find%20Number%20of%20Coins%20to%20Place%20in%20Tree%20Nodes/README.md
namespace method2 {
class Solution {
public:
    vector<long long> placedCoins(vector<vector<int>>& edges, vector<int>& cost) {
        int n = cost.size();
        vector<vector<int>> g(n);
        for (auto& e : edges) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<long long> ans(n, 1);
        vector<vector<int>> sub(n);
        vector<array<int, 3>> stk{{0, -1, 0}};
        while (!stk.empty()) {
            auto [a, fa, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                stk.push_back({a, fa, 1});
                for (int b : g[a]) {
                    if (b != fa) {
                        stk.push_back({b, a, 0});
                    }
                }
            } else {
                vector<int> res = {cost[a]};
                for (int b : g[a]) {
                    if (b != fa) {
                        res.insert(res.end(), sub[b].begin(), sub[b].end());
                    }
                }
                // 直接重排 res 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                sort(res.begin(), res.end());
                int m = res.size();
                if (m >= 3) {
                    long long x = 1LL * res[m - 1] * res[m - 2] * res[m - 3];
                    long long y = 1LL * res[0] * res[1] * res[m - 1];
                    ans[a] = max({0LL, x, y});
                }
                if (m > 5) {
                    res = {res[0], res[1], res[m - 3], res[m - 2], res[m - 1]};
                }
                sub[a] = std::move(res);
            }
        }
        return ans;
    }
};
}

// 解法 3 · 深度优先搜索、排序
// 以 dfs(tree, v, u, cost, ans) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2973.%20Find%20Number%20of%20Coins%20to%20Place%20in%20Tree%20Nodes
namespace method3 {
class ChildCost {
 public:
  ChildCost(int cost) {
    numNodes = 1;
    if (cost > 0)
      maxPosCosts.push_back(cost);
    else
      minNegCosts.push_back(cost);
  }

  void update(ChildCost childCost) {
    numNodes += childCost.numNodes;
    ranges::copy(childCost.maxPosCosts, back_inserter(maxPosCosts));
    ranges::copy(childCost.minNegCosts, back_inserter(minNegCosts));
    ranges::sort(maxPosCosts, greater<int>());
    // 直接重排 minNegCosts 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(minNegCosts);
    maxPosCosts.resize(min(static_cast<int>(maxPosCosts.size()), 3));
    minNegCosts.resize(min(static_cast<int>(minNegCosts.size()), 2));
  }

  long maxProduct() {
    if (numNodes < 3)
      return 1;
    if (maxPosCosts.empty())
      return 0;
    long res = 0;
    if (maxPosCosts.size() == 3)
      res = static_cast<long>(maxPosCosts[0]) * maxPosCosts[1] * maxPosCosts[2];
    if (minNegCosts.size() == 2)
      res = max(res, static_cast<long>(minNegCosts[0]) * minNegCosts[1] *
                         maxPosCosts[0]);
    return res;
  }

 private:
  int numNodes;
  vector<int> maxPosCosts;
  vector<int> minNegCosts;
};

class Solution {
 public:
  vector<long long> placedCoins(vector<vector<int>>& edges, vector<int>& cost) {
    const int n = cost.size();
    vector<long long> ans(n);
    vector<vector<int>> tree(n);

    for (const vector<int>& edge : edges) {
      const int u = edge[0];
      const int v = edge[1];
      tree[u].push_back(v);
      tree[v].push_back(u);
    }

    dfs(tree, 0, /*prev=*/-1, cost, ans);
    return ans;
  }

 private:
  ChildCost dfs(const vector<vector<int>>& tree, int u, int prev,
                const vector<int>& cost, vector<long long>& ans) {
    ChildCost res(cost[u]);
    for (const int v : tree[u])
      if (v != prev)
        res.update(dfs(tree, v, u, cost, ans));
    ans[u] = res.maxProduct();
    return res;
  }
};
}

using Solution = method1::Solution;
