// LeetCode 3310 · 移除可疑的方法 / Remove Methods From Project · Medium
// 配套笔记  ../LT_3310_图与网格搜索_移除可疑的方法.md
// 手算样例 1（参数列表 → 参考结果）  [4,1,[[1,2],[0,1],[3,2]]] → [0,1,2,3]
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1344
// https://leetcode.cn/problems/remove-methods-from-project/
// 两次 DFS、两次显式栈、BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3310.Remove%20Methods%20From%20Project/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3310.%20Remove%20Methods%20From%20Project
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 两次 DFS
// 以 dfs(j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 从 $k$ 沿调用边可达的方法是可疑的，但不能删除仍被干净方法调用的节点，否则会误伤整块可达代码。图规模允许线性遍历。 第一次沿有向边从 $k$ 标记可疑闭包。第二次从所有尚未标记的点出发，沿无向边把被干净方法触及的节点撤销标记。 两次遍历后仍保持可疑的方法才真正删除，其余下标即为答案。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别表示方法数量和调用关系数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3310.Remove%20Methods%20From%20Project/README.md
namespace method1 {
class Solution {
public:
    vector<int> remainingMethods(int n, int k, vector<vector<int>>& invocations) {
        vector<bool> suspicious(n);
        vector<bool> vis(n);
        vector<int> f[n];
        vector<int> g[n];
        for (const auto& e : invocations) {
            int a = e[0], b = e[1];
            f[a].push_back(b);
            f[b].push_back(a);
            g[a].push_back(b);
        }
        auto dfs = [&](this auto&& dfs, int i) -> void {
            suspicious[i] = true;
            for (int j : g[i]) {
                if (!suspicious[j]) {
                    dfs(j);
                }
            }
        };
        dfs(k);
        auto dfs2 = [&](this auto&& dfs2, int i) -> void {
            // 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = true;
            for (int j : f[i]) {
                if (!vis[j]) {
                    suspicious[j] = false;
                    dfs2(j);
                }
            }
        };
        for (int i = 0; i < n; ++i) {
            if (!suspicious[i] && !vis[i]) {
                dfs2(i);
            }
        }
        vector<int> ans;
        for (int i = 0; i < n; ++i) {
            if (!suspicious[i]) {
                ans.push_back(i);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 两次显式栈
// 从 $k$ 沿调用边可达的方法是可疑的，但不能删除仍被干净方法调用的节点。 $n ≤ 10^5$，图上线性遍历即可。 从 $k$ 递归走进被调方法，链上的调用深度就是 $n$，会超出递归栈。可疑集合和后来被撤销的集合都只取决于可达性，与邻居顺序无关。 因此两次都改用显式栈。第一次沿有向边从 $k$ 标记可疑闭包，入栈时打标记。第二次从所有尚未标记的点出发，沿无向边把被干净方法触及的节点撤销标记。两次之后仍可疑的方法删除，其余下标即为答案。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别表示方法数量和调用关系数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3310.Remove%20Methods%20From%20Project/README.md
namespace method2 {
class Solution {
public:
    vector<int> remainingMethods(int n, int k, vector<vector<int>>& invocations) {
        vector<vector<int>> f(n), g(n);
        for (const auto& e : invocations) {
            int a = e[0], b = e[1];
            f[a].push_back(b);
            f[b].push_back(a);
            g[a].push_back(b);
        }
        vector<char> suspicious(n), vis(n);
        suspicious[k] = 1;
        vector<int> stk{k};
        while (!stk.empty()) {
            int i = stk.back();
            stk.pop_back();
            for (int j : g[i]) {
                if (!suspicious[j]) {
                    suspicious[j] = 1;
                    stk.push_back(j);
                }
            }
        }
        for (int i = 0; i < n; ++i) {
            if (suspicious[i] || vis[i]) {
                continue;
            }
            // 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = 1;
            stk.push_back(i);
            while (!stk.empty()) {
                int u = stk.back();
                stk.pop_back();
                for (int j : f[u]) {
                    if (!vis[j]) {
                        suspicious[j] = 0;
                        // 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[j] = 1;
                        stk.push_back(j);
                    }
                }
            }
        }
        vector<int> ans;
        for (int i = 0; i < n; ++i) {
            if (!suspicious[i]) {
                ans.push_back(i);
            }
        }
        return ans;
    }
};
}

// 解法 3 · BFS
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3310.%20Remove%20Methods%20From%20Project
namespace method3 {
class Solution {
 public:
  vector<int> remainingMethods(int n, int k, vector<vector<int>>& invocations) {
    vector<int> ans;
    vector<vector<int>> graph(n);

    for (const vector<int>& invocation : invocations) {
      const int u = invocation[0];
      const int v = invocation[1];
      graph[u].push_back(v);
    }

    queue<int> q{{k}};
    vector<bool> seen(n);
    // 1. 记录已访问的位置 k。若其他路径也能到达这里，需要判断标记的有效期。
    seen[k] = true;

    while (!q.empty())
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

    for (int u = 0; u < n; ++u) {
      if (seen[u])
        continue;
      for (const int v : graph[u])
        if (seen[v]) {
          ans.resize(n);
          iota(ans.begin(), ans.end(), 0);
          return ans;
        }
      ans.push_back(u);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;
