// LeetCode 851 · 喧闹和富有 / Loud and Rich · Medium
// 配套笔记  ../LT_0851_图与网格搜索_喧闹和富有.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,0],[2,1],[3,1],[3,7],[4,3],[5,3],[6,3]],[3,2,5,4,6,1,7,0]] → [5,5,2,5,4,5,6,7]
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #1163
// https://leetcode.cn/problems/loud-and-rich/
// DFS、DFS、记忆化
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0851.Loud%20and%20Rich/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/851.%20Loud%20and%20Rich
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 在「更富有」构成的 DAG 上，每人要找自己及所有更富者中最安静的人。 $n≤ 500$，对每个人做一次搜索会重复走同一子图。 建从穷人指向富人的边，记忆化 DFS：答案先取自己，再与所有更富邻居的答案比安静值。每个点只算一次，再按编号输出。
// 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 和 n 分别为 richer 数组和 quiet 数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0851.Loud%20and%20Rich/README.md
namespace method1 {
class Solution {
public:
    vector<int> loudAndRich(vector<vector<int>>& richer, vector<int>& quiet) {
        int n = quiet.size();
        vector<vector<int>> g(n);
        for (auto& r : richer) {
            g[r[1]].push_back(r[0]);
        }
        vector<int> ans(n, -1);
        function<void(int)> dfs = [&](int i) {
            if (ans[i] != -1) {
                return;
            }
            ans[i] = i;
            for (int j : g[i]) {
                dfs(j);
                if (quiet[ans[j]] < quiet[ans[i]]) {
                    ans[i] = ans[j];
                }
            }
        };
        for (int i = 0; i < n; ++i) {
            dfs(i);
        }
        return ans;
    }
};
}

// 解法 2 · DFS、记忆化
// 以 dfs(graph, i, quiet, ans) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(／V／ + ／E／), 其中 ／V／ = ／quiet／ and ／E／ = ／richer／，空间 O(／V／ + ／E／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/851.%20Loud%20and%20Rich
namespace method2 {
class Solution {
 public:
  vector<int> loudAndRich(vector<vector<int>>& richer, vector<int>& quiet) {
    const int n = quiet.size();
    vector<int> ans(n, -1);
    vector<vector<int>> graph(n);

    for (const vector<int>& r : richer) {
      const int u = r[1];
      const int v = r[0];
      graph[u].push_back(v);
    }

    for (int i = 0; i < n; ++i)
      dfs(graph, i, quiet, ans);

    return ans;
  }

 private:
  int dfs(const vector<vector<int>>& graph, int u, const vector<int>& quiet,
          vector<int>& ans) {
    if (ans[u] != -1)
      return ans[u];

    ans[u] = u;

    for (const int v : graph[u]) {
      const int res = dfs(graph, v, quiet, ans);
      if (quiet[res] < quiet[ans[u]])
        ans[u] = res;
    }

    return ans[u];
  }
};
}

using Solution = method1::Solution;
