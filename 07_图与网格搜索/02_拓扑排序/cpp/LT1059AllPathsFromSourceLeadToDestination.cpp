// LeetCode 1059 · 从起点到终点的所有路径 / All Paths from Source Lead to Destination · Medium
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #1736
// https://leetcode.cn/problems/all-paths-from-source-lead-to-destination/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1059.All%20Paths%20from%20Source%20Lead%20to%20Destination/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 要确认从 $source$ 出发的每条路径都停在 $destination$ 且图中无环通向别处。 $n,m≤ 10^4$，应对每个点记忆「正在访问 / 已确认可达终点」，以免重复搜索。 终点若仍有出边则不能作为终止。DFS 遇状态 $1$ 为环；无出边则必须等于终点；否则先标 $1$ 再要求所有后继成功，最后标 $2$。 从 $source$ 出发的搜索结果即为答案。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别为节点数和边数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1059.All%20Paths%20from%20Source%20Lead%20to%20Destination/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> g;
    vector<int> st;
    int destination;

    bool leadsToDestination(int n, vector<vector<int>>& edges, int source, int destination) {
        this->destination = destination;
        g.assign(n, {});
        for (auto& e : edges) {
            g[e[0]].push_back(e[1]);
        }
        if (!g[destination].empty()) {
            return false;
        }
        st.assign(n, 0);
        return dfs(source);
    }

    bool dfs(int i) {
        if (st[i] != 0) {
            return st[i] == 2;
        }
        if (g[i].empty()) {
            return i == destination;
        }
        st[i] = 1;
        for (int j : g[i]) {
            if (!dfs(j)) {
                return false;
            }
        }
        st[i] = 2;
        return true;
    }
};
}

// 解法 2 · 深度优先搜索、哈希计数
// 代码使用散列表。 递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n + e)，空间 O(n + e)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/all-paths-from-source-lead-to-destination.cpp
namespace method2 {
// Time:  O(n + e)
// Space: O(n + e)

class Solution {
public:
    enum Status { UNVISITED, VISITING, DONE };
    
    bool leadsToDestination(int n, vector<vector<int>>& edges, int source, int destination) {
        unordered_map<int, vector<int>> children;
        for (const auto& edge : edges) {
            children[edge[0]].emplace_back(edge[1]);
        }
        vector<Status> status(n);
        return dfs(children, source, destination, &status);
    }

private:
    bool dfs(const unordered_map<int, vector<int>>& children,
             int node,
             int destination,
             vector<Status> *status) {

        if ((*status)[node] == DONE) {
            return true;
        }
        if ((*status)[node] == VISITING) {
            return false;
        }
        (*status)[node] = VISITING;
        if (!children.count(node) && node != destination) {
            return false;
        }
        if (children.count(node)) {
            for (const auto& child : children.at(node)) {
                if (!dfs(children, child, destination, status)) {
                    return false;
                }
            }
        }
        (*status)[node] = DONE;
        return true;
    }
};
}

using Solution = method1::Solution;
