// LeetCode 802 · 找到最终的安全状态 / Find Eventual Safe States · Medium
// 配套笔记  ../LT_0802_图与网格搜索_找到最终的安全状态.md
// 从终止节点反向删边，识别不会走入环的安全点。
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3],[5],[0],[5],[],[]]] → [2,4,5,6]
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #434
// https://leetcode.cn/problems/find-eventual-safe-states/
// 拓扑排序、DFS + 三色标记法、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0802.Find%20Eventual%20Safe%20States/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/802.%20Find%20Eventual%20Safe%20States
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 拓扑排序
// 最终安全点是出发后必然进入出度为 $0$ 的结点、且途中不进入环的点。对每个点沿出边搜索是否能走到环，会在同一条链上重复遍历。 将边反向后，原图出度变为入度。从入度为 $0$ 的点做拓扑删除，能被删掉的点恰好是无法走到环的点，亦即安全点。 $n≤ 10^4$ 时一次线性遍历即可。 出度为零的点是安全的，如果一个点只能到达安全的点，那么它同样是安全的，所以问题转换成了拓扑排序。 我们可以将图中所有边反向，得到一个反图，然后在反图上运行拓扑排序。
// 时间复杂度 O(n+m)。其中 n 表示图中的点数， m 表示图中的边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0802.Find%20Eventual%20Safe%20States/README.md
namespace method1 {
class Solution {
public:
    vector<int> eventualSafeNodes(vector<vector<int>>& graph) {
        int n = graph.size();
        vector<int> indeg(n);
        vector<vector<int>> rg(n);
        queue<int> q;
        for (int i = 0; i < n; ++i) {
            for (int j : graph[i]) rg[j].push_back(i);
            indeg[i] = graph[i].size();
            if (indeg[i] == 0) q.push(i);
        }
        while (!q.empty()) {
            int i = q.front();
            q.pop();
            for (int j : rg[i])
                // 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                if (--indeg[j] == 0) q.push(j);
        }
        vector<int> ans;
        for (int i = 0; i < n; ++i)
            if (indeg[i] == 0) ans.push_back(i);
        return ans;
    }
};
}

// 解法 2 · DFS + 三色标记法
// 以 dfs(i, graph) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 拓扑排序需要建反图并维护入度。若希望沿原图直接判定，可用三色标记做一次 DFS：访问中的灰色表示当前路径成环，递归结束后标为黑色表示从该点出发皆安全。 空间上不再需要反图，答案由「该点 DFS 返回真」筛出，复杂度同为线性。 若起始节点位于一个环内，或者能到达一个环，则该节点不是安全的。否则，该节点是安全的。 - 白色（用 0 表示）：该节点尚未被访问； - 灰色（用 1 表示）：该节点位于递归栈中，或者在某个环上； - 黑色（用 2 表示）：该节点搜索完毕，是一个安全节点。
// 时间复杂度 O(n+m)。其中 n 表示图中的点数， m 表示图中的边数。 辅助空间 O(n+m)，含图结构、状态和队列/递归栈。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0802.Find%20Eventual%20Safe%20States/README.md
namespace method2 {
class Solution {
public:
    vector<int> color;

    vector<int> eventualSafeNodes(vector<vector<int>>& graph) {
        int n = graph.size();
        color.assign(n, 0);
        vector<int> ans;
        for (int i = 0; i < n; ++i)
            if (dfs(i, graph)) ans.push_back(i);
        return ans;
    }

    bool dfs(int i, vector<vector<int>>& g) {
        if (color[i]) return color[i] == 2;
        color[i] = 1;
        for (int j : g[i])
            if (!dfs(j, g)) return false;
        color[i] = 2;
        return true;
    }
};
}

// 解法 3 · 位运算
// 时间 O(／V／ + ／E／)，空间 O(／V／ + ／E／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/802.%20Find%20Eventual%20Safe%20States
namespace method3 {
enum class State { kInit, kVisiting, kVisited };

class Solution {
 public:
  vector<int> eventualSafeNodes(vector<vector<int>>& graph) {
    vector<int> ans;
    vector<State> states(graph.size());

    for (int i = 0; i < graph.size(); ++i)
      if (!hasCycle(graph, i, states))
        ans.push_back(i);

    return ans;
  }

 private:
  bool hasCycle(const vector<vector<int>>& graph, int u,
                vector<State>& states) {
    if (states[u] == State::kVisiting)
      return true;
    if (states[u] == State::kVisited)
      return false;
    states[u] = State::kVisiting;
    for (const int v : graph[u])
      if (hasCycle(graph, v, states))
        return true;
    states[u] = State::kVisited;
    return false;
  }
};
}

using Solution = method1::Solution;
