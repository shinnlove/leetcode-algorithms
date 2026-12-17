// LeetCode 2092 · 找出知晓秘密的所有专家 / Find All People With Secret · Hard
// 配套笔记  ../LT_2092_图与网格搜索_找出知晓秘密的所有专家.md
// 手算样例 1（参数列表 → 参考结果）  [6,[[1,2,5],[2,3,8],[1,5,10]],1] → [0,1,2,3,5]
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1836
// https://leetcode.cn/problems/find-all-people-with-secret/
// 模拟 + 图遍历、深度优先搜索、迭代 DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2092.Find%20All%20People%20With%20Secret/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-people-with-secret.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟 + 图遍历
// 秘密只在同一时刻的会议上沿连通块传播， $n$ 与会议数均为 $10^5$。按时间排序后，同一时刻的边构成一张临时图，只从已经知情的人 BFS。 不同时刻互不影响：本时刻传播结束才进入下一时刻。 $vis$ 一旦为真则永久知情。
// 时间复杂度 O(m log m + n)，空间复杂度 O(n)。其中 m 和 n 分别是会议数量和专家数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2092.Find%20All%20People%20With%20Secret/README.md
namespace method1 {
class Solution {
public:
    vector<int> findAllPeople(int n, vector<vector<int>>& meetings, int firstPerson) {
        vector<bool> vis(n);
        // 1. 记录已访问的位置 firstPerson。若其他路径也能到达这里，需要判断标记的有效期。
        vis[0] = vis[firstPerson] = true;
        sort(meetings.begin(), meetings.end(), [&](const auto& x, const auto& y) {
            return x[2] < y[2];
        });
        for (int i = 0, m = meetings.size(); i < m;) {
            int j = i;
            for (; j + 1 < m && meetings[j + 1][2] == meetings[i][2];) {
                ++j;
            }
            unordered_map<int, vector<int>> g;
            unordered_set<int> s;
            for (int k = i; k <= j; ++k) {
                int x = meetings[k][0], y = meetings[k][1];
                g[x].push_back(y);
                g[y].push_back(x);
                s.insert(x);
                s.insert(y);
            }
            queue<int> q;
            for (int u : s) {
                if (vis[u]) {
                    q.push(u);
                }
            }
            while (!q.empty()) {
                int u = q.front();
                q.pop();
                for (int v : g[u]) {
                    if (!vis[v]) {
                        // 2. 记录已访问的位置 v。若其他路径也能到达这里，需要判断标记的有效期。
                        vis[v] = true;
                        q.push(v);
                    }
                }
            }
            i = j + 1;
        }
        vector<int> ans;
        for (int i = 0; i < n; ++i) {
            if (vis[i]) {
                ans.push_back(i);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 深度优先搜索
// 以 dfs(src, time_map[t]) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// The secret spreads through meetings in chronological order. At each point in time, all meetings happening simultaneously form a graph where people can share secrets with each other. If anyone in a connected group already knows the secret, everyone in that group learns it by the end of that time slot. We process meetings time by time, using DFS to propagate the secret through connected components.
// 时间: O(m log m + n) 空间: O(m + n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-people-with-secret.md
namespace method2 {
class Solution {
public:
    unordered_set<int> secrets, visit;

    vector<int> findAllPeople(int n, vector<vector<int>>& meetings, int firstPerson) {
        secrets = {0, firstPerson};
        unordered_map<int, unordered_map<int, vector<int>>> time_map;

        for (auto& meet : meetings) {
            int src = meet[0], dst = meet[1], t = meet[2];
            time_map[t][src].push_back(dst);
            time_map[t][dst].push_back(src);
        }

        vector<int> timeKeys;
        for (auto& [t, _] : time_map) {
            timeKeys.push_back(t);
        }
        // 直接重排 timeKeys 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(timeKeys.begin(), timeKeys.end());

        for (int& t : timeKeys) {
            visit.clear();
            for (auto& [src, _] : time_map[t]) {
                if (secrets.count(src)) {
                    dfs(src, time_map[t]);
                }
            }
        }

        return vector<int>(secrets.begin(), secrets.end());
    }

private:
    void dfs(int src, unordered_map<int, vector<int>>& adj) {
        if (!visit.insert(src).second) return;
        secrets.insert(src);
        for (int& nei : adj[src]) {
            dfs(nei, adj);
        }
    }
};
}

// 解法 3 · 迭代 DFS
// Instead of using recursion for DFS, we can use an explicit stack. This approach sorts all meetings by time first, then processes groups of meetings with the same timestamp together. For each group, we build an adjacency list and use a stack-based DFS starting from all current secret-holders.
// 时间: O(m log m + n) 空间: O(m + n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-people-with-secret.md
namespace method3 {
class Solution {
public:
    vector<int> findAllPeople(int n, vector<vector<int>>& meetings, int firstPerson) {
        sort(meetings.begin(), meetings.end(), [](auto& a, auto& b) {
            return a[2] < b[2];
        });

        vector<bool> secrets(n, false);
        secrets[0] = secrets[firstPerson] = true;

        int i = 0, m = meetings.size();
        // 边界自测  令 i 恰好等于 m，不会进入循环体。若改变比较符号，最小反例是什么？
        while (i < m) {
            int time = meetings[i][2];
            unordered_map<int, vector<int>> adj;
            unordered_set<int> visited;

            while (i < m && meetings[i][2] == time) {
                int u = meetings[i][0], v = meetings[i][1];
                adj[u].push_back(v);
                adj[v].push_back(u);
                if (secrets[u]) visited.insert(u);
                if (secrets[v]) visited.insert(v);
                i++;
            }

            stack<int> stack(visited.begin(), visited.end());
            while (!stack.empty()) {
                int node = stack.top(); stack.pop();
                for (int& nei : adj[node]) {
                    if (!visited.count(nei)) {
                        visited.insert(nei);
                        stack.push(nei);
                        secrets[nei] = true;
                    }
                }
            }
        }

        vector<int> res;
        for (int j = 0; j < n; j++) {
            if (secrets[j]) res.push_back(j);
        }
        return res;
    }
};
}

using Solution = method1::Solution;
