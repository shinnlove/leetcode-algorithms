// LeetCode 2492 · 两个城市间路径的最小分数 / Minimum Score of a Path Between Two Cities · Medium
// 配套笔记  ../LT_2492_图与网格搜索_两个城市间路径的最小分数.md
// 手算样例 1（参数列表 → 参考结果）  [4,[[1,2,9],[2,3,6],[2,4,5],[1,4,7]]] → 5
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1255
// https://leetcode.cn/problems/minimum-score-of-a-path-between-two-cities/
// DFS、BFS、显式栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2492.Minimum%20Score%20of%20a%20Path%20Between%20Two%20Cities/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 边可重复走， $1$ 与 $n$ 连通，路径分数是所经边的最小权。任意 $1$– $n$ 路径都能走到同一连通块的每条边，故答案是该连通块的最小边权。 从 $1$ 做 DFS，经过每条边时更新最小值。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2492.Minimum%20Score%20of%20a%20Path%20Between%20Two%20Cities/README.md
namespace method1 {
class Solution {
public:
    int minScore(int n, vector<vector<int>>& roads) {
        vector<vector<pair<int, int>>> g(n + 1);
        for (auto& e : roads) {
            int a = e[0], b = e[1], w = e[2];
            g[a].push_back({b, w});
            g[b].push_back({a, w});
        }

        vector<bool> vis(n + 1, false);
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = INT_MAX;

        auto dfs = [&](this auto&& dfs, int a) -> void {
            // 2. 记录已访问的位置 a。若其他路径也能到达这里，需要判断标记的有效期。
            vis[a] = true;
            for (auto& [b, w] : g[a]) {
                // 3. ans 是滚动维护的历史最小值。新候选 w 不能改进时保留原值。
                ans = min(ans, w);
                if (!vis[b]) {
                    dfs(b);
                }
            }
        };

        dfs(1);
        return ans;
    }
};
}

// 解法 2 · BFS
// 方法一用递归遍历 $1$ 所在连通块并维护最小边权。道路连成一条链时，调用深度等于结点数。同一访问集合也可以改成队列，按层扩展。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2492.Minimum%20Score%20of%20a%20Path%20Between%20Two%20Cities/README.md
namespace method2 {
class Solution {
public:
    int minScore(int n, vector<vector<int>>& roads) {
        vector<vector<pair<int, int>>> g(n + 1);
        for (auto& e : roads) {
            int a = e[0], b = e[1], w = e[2];
            g[a].push_back({b, w});
            g[b].push_back({a, w});
        }

        vector<bool> vis(n + 1, false);
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = INT_MAX;
        queue<int> q{{1}};
        // 2. 记录已访问的位置 1。若其他路径也能到达这里，需要判断标记的有效期。
        vis[1] = true;

        while (!q.empty()) {
            // 3. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int k = q.size(); k; --k) {
                int a = q.front();
                q.pop();
                for (auto [b, w] : g[a]) {
                    ans = min(ans, w);
                    if (!vis[b]) {
                        vis[b] = true;
                        q.push(b);
                    }
                }
            }
        }
        return ans;
    }
};
}

// 解法 3 · 显式栈
// 边可重复走， $1$ 与 $n$ 连通，路径分数是所经边的最小权。任意 $1$–$n$ 路径都能走到同一连通块的每条边，故答案是该连通块的最小边权。 $n ≤ 10^5$，从 $1$ 递归走进连通块，链上的调用深度就是 $n$，会超出递归栈。 显式栈从 $1$ 出发。弹出城市时若尚未访问，则用它的每条边更新最小值，并把未访问的邻居入栈。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2492.Minimum%20Score%20of%20a%20Path%20Between%20Two%20Cities/README.md
namespace method3 {
class Solution {
public:
    int minScore(int n, vector<vector<int>>& roads) {
        vector<vector<pair<int, int>>> g(n + 1);
        for (auto& e : roads) {
            int a = e[0], b = e[1], w = e[2];
            g[a].push_back({b, w});
            g[b].push_back({a, w});
        }
        vector<char> vis(n + 1);
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int ans = INT_MAX;
        vector<int> stk{1};
        while (!stk.empty()) {
            int a = stk.back();
            stk.pop_back();
            if (vis[a]) {
                continue;
            }
            // 2. 记录已访问的位置 a。若其他路径也能到达这里，需要判断标记的有效期。
            vis[a] = 1;
            for (auto& [b, w] : g[a]) {
                // 3. ans 是滚动维护的历史最小值。新候选 w 不能改进时保留原值。
                ans = min(ans, w);
                if (!vis[b]) {
                    stk.push_back(b);
                }
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
