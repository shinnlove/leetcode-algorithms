// LeetCode 1203 · 项目管理 / Sort Items by Groups Respecting Dependencies · Hard
// 配套笔记  ../LT_1203_图与网格搜索_项目管理.md
// 手算样例 1（参数列表 → 参考结果）  [8,2,[-1,-1,1,0,0,1,0,-1],[[],[6],[5],[6],[3,6],[],[],[]]] → [6,3,4,1,5,2,0,7]
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #1247
// https://leetcode.cn/problems/sort-items-by-groups-respecting-dependencies/
// 拓扑排序、Topological Sort (DFS)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1203.Sort%20Items%20by%20Groups%20Respecting%20Dependencies/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-items-by-groups-respecting-dependencies.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 拓扑排序
// 仅对项目做一次拓扑排序会打散同一小组，无法保证组内项目相邻。 $n ≤ 3× 10^4$，需要线性级的构图与排序。 约束分两层：组与组之间有先后，组内项目之间另有先后。无组项目可各成一组，使每个项目都属于某个组。组间边来自跨组依赖，组内边来自同组依赖。 为此先对组图拓扑，再按组序对组内项目拓扑。任一层出现环则无解。两层图把「组必须成块」与「项目先后」拆开，各做一次 Kahn 算法即可。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是项目总数和小组总数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1203.Sort%20Items%20by%20Groups%20Respecting%20Dependencies/README.md
namespace method1 {
class Solution {
public:
    vector<int> sortItems(int n, int m, vector<int>& group, vector<vector<int>>& beforeItems) {
        int idx = m;
        vector<vector<int>> groupItems(n + m);
        vector<int> itemDegree(n);
        vector<int> groupDegree(n + m);
        vector<vector<int>> itemGraph(n);
        vector<vector<int>> groupGraph(n + m);
        for (int i = 0; i < n; ++i) {
            if (group[i] == -1) {
                group[i] = idx++;
            }
            groupItems[group[i]].push_back(i);
        }
        for (int i = 0; i < n; ++i) {
            for (int j : beforeItems[i]) {
                if (group[i] == group[j]) {
                    ++itemDegree[i];
                    itemGraph[j].push_back(i);
                } else {
                    ++groupDegree[group[i]];
                    groupGraph[group[j]].push_back(group[i]);
                }
            }
        }
        vector<int> items(n + m);
        iota(items.begin(), items.end(), 0);
        auto topoSort = [](vector<vector<int>>& graph, vector<int>& degree, vector<int>& items) -> vector<int> {
            queue<int> q;
            for (int& i : items) {
                if (degree[i] == 0) {
                    q.push(i);
                }
            }
            vector<int> ans;
            while (!q.empty()) {
                int i = q.front();
                q.pop();
                ans.push_back(i);
                for (int& j : graph[i]) {
                    if (--degree[j] == 0) {
                        q.push(j);
                    }
                }
            }
            return ans.size() == items.size() ? ans : vector<int>();
        };
        auto groupOrder = topoSort(groupGraph, groupDegree, items);
        if (groupOrder.empty()) {
            return vector<int>();
        }
        vector<int> ans;
        for (int& gi : groupOrder) {
            items = groupItems[gi];
            auto itemOrder = topoSort(itemGraph, itemDegree, items);
            if (items.size() != itemOrder.size()) {
                return vector<int>();
            }
            ans.insert(ans.end(), itemOrder.begin(), itemOrder.end());
        }
        return ans;
    }
};
}

// 解法 2 · Topological Sort (DFS)
// 以 dfs(neighbor) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// This problem requires ordering items while respecting two types of constraints: dependencies between items and group membership. Items in the same group must appear consecutively. The key insight is to perform two separate topological sorts: one for items within their groups, and one for the groups themselves. If item A depends on item B from a different group, then B's group must come before A's group.
// 时间: O(V + E) 空间: O(V + E)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-items-by-groups-respecting-dependencies.md
namespace method2 {
class Solution {
public:
    vector<int> sortItems(int n, int m, vector<int>& group, vector<vector<int>>& beforeItems) {
        for (int i = 0; i < n; ++i) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        vector<vector<int>> itemAdj(n), groupAdj(m);
        for (int i = 0; i < n; ++i) {
            for (int parent : beforeItems[i]) {
                itemAdj[parent].push_back(i);
                if (group[i] != group[parent]) {
                    groupAdj[group[parent]].push_back(group[i]);
                }
            }
        }

        vector<int> itm = topoSort(itemAdj, n);
        if (itm.empty()) return {};
        vector<int> grp = topoSort(groupAdj, m);
        if (grp.empty()) return {};

        unordered_map<int, vector<int>> grouping;
        for (int i : itm) {
            grouping[group[i]].push_back(i);
        }

        vector<int> res;
        for (int& g : grp) {
            res.insert(res.end(), grouping[g].begin(), grouping[g].end());
        }

        return res;
    }

private:
    vector<int> topoSort(const vector<vector<int>>& adj, int N) {
        vector<int> visited(N, 0), topo;
        function<bool(int)> dfs = [&](int node) {
            if (visited[node] == 1) return true;
            if (visited[node] == 2) return false;
            // 记录已访问的位置 node。若其他路径也能到达这里，需要判断标记的有效期。
            visited[node] = 1;
            for (int neighbor : adj[node]) {
                if (dfs(neighbor)) return true;
            }
            topo.push_back(node);
            visited[node] = 2;
            return false;
        };

        for (int i = 0; i < N; ++i) {
            if (visited[i] == 0 && dfs(i)) {
                return {};
            }
        }

        reverse(topo.begin(), topo.end());
        return topo;
    }
};
}

// 解法 3 · 广度优先搜索、排序、哈希计数
// 时间 O(n + e)，空间 O(n + e)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sort-items-by-groups-respecting-dependencies.cpp
namespace method3 {
// Time:  O(n + e)
// Space: O(n + e)

class Solution {    
public:
    vector<int> sortItems(int n, int m, vector<int>& group_id, vector<vector<int>>& beforeItems) {
        for (int i = 0; i < n; ++i) {
            if (group_id[i] == -1) {
                group_id[i] = m++;
            }
        }
        Topo global_group;
        for (int i = 0; i < m; ++i) {
            global_group.addNode(i);
        }
        unordered_map<int, Topo> local_groups;
        for (int i = 0; i < n; ++i) {
            local_groups[group_id[i]].addNode(i);
        }
        for (int i = 0; i < n; ++i) {
            for (const auto& j : beforeItems[i]) {
                if (group_id[i] == group_id[j]) {
                    local_groups[group_id[i]].addEdge(j, i);
                } else {
                    global_group.addEdge(group_id[j], group_id[i]);
                }
            }
        }
        vector<int> result;
        const auto& global_order = global_group.sort();
        if (!global_order) {
            return {};
        }        
        for (const auto& i : *global_order) {
            const auto& local_order = local_groups[i].sort();
            if (!local_order) {
                return {};
            }
            for (const auto& x : *local_order) {
                result.emplace_back(x);
            }
        }
        return result;
    }
    
private:
    class Topo {
    public:
        void addNode(int node) {
            nodes_.emplace(node);
        }
        
        void addEdge(int from, int to) {
            addNode(from), addNode(to);
            in_degree_[to].emplace(from);
            out_degree_[from].emplace(to);
        }
        
        unique_ptr<vector<int>> sort() {
            queue<int> q;
            auto result = make_unique<vector<int>>();
            for (const auto& node : nodes_) {
                if (!in_degree_.count(node)) {
                    q.emplace(node);
                }
            }
            while (!q.empty()) {
                auto node = q.front(); q.pop();
                result->emplace_back(node);
                for (const auto& nei : out_degree_[node]) {
                    in_degree_[nei].erase(node);
                    if (in_degree_[nei].empty()) {
                        in_degree_.erase(nei);
                        q.emplace(nei);
                    }
                }
            }            
            if (result->size() < nodes_.size()) {
                return nullptr;
            }
            return result;
        }

    private:
        unordered_set<int> nodes_;
        unordered_map<int, unordered_set<int>> in_degree_;
        unordered_map<int, unordered_set<int>> out_degree_;
    };
};
}

using Solution = method1::Solution;
