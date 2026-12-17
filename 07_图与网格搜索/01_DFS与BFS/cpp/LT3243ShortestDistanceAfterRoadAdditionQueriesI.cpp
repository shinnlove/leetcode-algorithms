// LeetCode 3243 · 新增道路查询后的最短距离 I / Shortest Distance After Road Addition Queries I · Medium
// 配套笔记  ../LT_3243_图与网格搜索_新增道路查询后的最短距离_I.md
// 手算样例 1（参数列表 → 参考结果）  [5,[[2,4],[0,2],[0,4]]] → [3,2,1]
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #1564
// https://leetcode.cn/problems/shortest-distance-after-road-addition-queries-i/
// BFS、按节点编号做 DAG 最短路、增量传播发生改善的距离
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3243.Shortest%20Distance%20After%20Road%20Addition%20Queries%20I/README.md
// 本版依据题面独立实现
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 初始为链 $0\to 1\to…\to n-1$，每次加一条向前的边后问 $0$ 到 $n-1$ 的最短路。 $n,q≤ 500$，每次重新最短路可以接受。 边权为 $1$，BFS 即可。加边后从 $0$ 再搜一层，把距离写入答案。总时间 $O(q(n+q))$。
// 时间复杂度 O(q(n + q))，空间复杂度 O(n + q)。其中 n 和 q 分别为城市数量和查询数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3243.Shortest%20Distance%20After%20Road%20Addition%20Queries%20I/README.md
namespace method1 {
class Solution {
public:
    vector<int> shortestDistanceAfterQueries(int n, vector<vector<int>>& queries) {
        vector<int> g[n];
        for (int i = 0; i < n - 1; ++i) {
            g[i].push_back(i + 1);
        }
        auto bfs = [&](int i) -> int {
            queue<int> q{{i}};
            vector<bool> vis(n);
            // 1. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
            vis[i] = true;
            for (int d = 0;; ++d) {
                // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
                for (int k = q.size(); k; --k) {
                    int u = q.front();
                    q.pop();
                    if (u == n - 1) {
                        return d;
                    }
                    for (int v : g[u]) {
                        if (!vis[v]) {
                            // 3. 记录已访问的位置 v。若其他路径也能到达这里，需要判断标记的有效期。
                            vis[v] = true;
                            q.push(v);
                        }
                    }
                }
            }
        };
        vector<int> ans;
        for (const auto& q : queries) {
            g[q[0]].push_back(q[1]);
            ans.push_back(bfs(0));
        }
        return ans;
    }
};
}

// 解法 2 · 按节点编号做 DAG 最短路
// 道路一律从小编号指向大编号，节点编号本身就是拓扑序。每次插边后从左向右松弛一次，交叉捷径也能正确处理。
// q 次查询总时间 O(q(n+q))，辅助 O(n+q)。
// 本版依据题面独立实现
namespace method2 {
class Solution {
public:
    vector<int> shortestDistanceAfterQueries(int n,vector<vector<int>>& qs){
        vector<vector<int>> g(n);for(int i=1;i<n;i++)g[i-1].push_back(i);vector<int> ans;
        for(auto&q:qs){g[q[0]].push_back(q[1]);vector<int>d(n);iota(d.begin(),d.end(),0);
            for(int i=0;i<n;i++)for(int j:g[i])d[j]=min(d[j],d[i]+1);
            ans.push_back(d.back());}return ans;
    }
};
}

// 解法 3 · 增量传播发生改善的距离
// 保留从 0 到每个节点的最短距离。新边无法让终点更近时直接返回；只有插边终点的距离下降才需要更新后续节点。按编号扫描可保证每轮每条后续边至多处理一次。
// 每次最坏 O(n+q)，总时间 O(q(n+q))，辅助 O(n+q)。
// 本版依据题面独立实现
namespace method3 {
class Solution {
public:
    vector<int> shortestDistanceAfterQueries(int n,vector<vector<int>>& qs){
        vector<vector<int>> g(n);vector<int>d(n),ans;iota(d.begin(),d.end(),0);
        for(int i=1;i<n;i++)g[i-1].push_back(i);
        for(auto&q:qs){int a=q[0],b=q[1];g[a].push_back(b);
            if(d[a]+1<d[b]){d[b]=d[a]+1;for(int u=b;u<n;u++)for(int v:g[u])d[v]=min(d[v],d[u]+1);}
            ans.push_back(d.back());}return ans;
    }
};
}

using Solution = method1::Solution;
