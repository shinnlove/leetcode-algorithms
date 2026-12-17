// LeetCode 332 · 重新安排行程 / Reconstruct Itinerary · Hard
// 配套笔记  ../LT_0332_图与网格搜索_重新安排行程.md
// 要求用完每张机票一次，是欧拉路径而非普通 DFS 到达。
// 手算样例 1（参数列表 → 参考结果）  [[["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]] → ["JFK","MUC","LHR","SFO","SJC"]
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #403
// https://leetcode.cn/problems/reconstruct-itinerary/
// 欧拉路径、Hierholzer's Algorithm (Iteration)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0332.Reconstruct%20Itinerary/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reconstruct-flight-path.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 欧拉路径
// 以 dfs(t) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 每张机票用且仅用一次，行程字典序最小。这是有向图的欧拉路径，Hierholzer 从 `JFK` 出发即可。 先按终点逆序存边，弹出时即得字典序最小的下一条。后序把结点写入答案再反转，保证死胡同先记下、主干后走。题目保证有解。 题目实际上是给定 $n$ 个点和 $m$ 条边，要求从指定的起点出发，经过所有的边恰好一次，使得路径字典序最小。这是一个典型的欧拉路径问题。 由于本题保证了至少存在一种合理的行程，因此，我们直接利用 Hierholzer 算法，输出从起点出发的欧拉路径即可。
// 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 是边的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0332.Reconstruct%20Itinerary/README.md
namespace method1 {
class Solution {
public:
    vector<string> findItinerary(vector<vector<string>>& tickets) {
        sort(tickets.rbegin(), tickets.rend());
        unordered_map<string, vector<string>> g;
        for (const auto& ticket : tickets) {
            g[ticket[0]].push_back(ticket[1]);
        }
        vector<string> ans;
        auto dfs = [&](this auto&& dfs, string& f) -> void {
            while (!g[f].empty()) {
                string t = g[f].back();
                g[f].pop_back();
                dfs(t);
            }
            ans.emplace_back(f);
        };
        string f = "JFK";
        dfs(f);
        reverse(ans.begin(), ans.end());
        return ans;
    }
};
}

// 解法 2 · Hierholzer's Algorithm (迭代推进)
// This is the iterative version of Hierholzer’s Algorithm for finding an Eulerian Path. We must: - use every ticket exactly once, - start from `"JFK"`, - and return the lexicographically smallest valid itinerary. Instead of recursion, we simulate the DFS using a stack: - Keep moving forward while tickets exist. - When stuck (no outgoing flights), backtrack and record the airport. Key idea: > Airports are added to the answer o…
// 时间: O(Elog E) 空间: O(E)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reconstruct-flight-path.md
namespace method2 {
class Solution {
public:
    vector<string> findItinerary(vector<vector<string>>& tickets) {
        unordered_map<string, vector<string>> adj;
        for (const auto& ticket : tickets) {
            adj[ticket[0]].push_back(ticket[1]);
        }
        for (auto& [src, destinations] : adj) {
            sort(destinations.rbegin(), destinations.rend());
        }

        vector<string> res;
        stack<string> stk;
        stk.push("JFK");

        while (!stk.empty()) {
            string curr = stk.top();
            if (adj[curr].empty()) {
                res.push_back(curr);
                stk.pop();
            } else {
                string next = adj[curr].back();
                adj[curr].pop_back();
                stk.push(next);
            }
        }

        reverse(res.begin(), res.end());
        return res;
    }
};
}

// 解法 3 · 排序、哈希计数
// 时间 O(t! / (n1! * n2! * ... nk!)), t is the total number of tickets,，空间 O(t)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/reconstruct-itinerary.cpp
namespace method3 {
class Solution {
public:
   vector<string> findItinerary(vector<vector<string>>& tickets) {
        unordered_map<string, map<string, int>> graph;
        for (const auto& ticket : tickets) {
            ++graph[ticket[0]][ticket[1]];
        }
        const string from{"JFK"};
        vector<string> ans{from};
        routeHelper(from, tickets.size(), &graph, &ans);
        return ans;
    }

private:
    bool routeHelper(const string& from, const int ticket_cnt,
                     unordered_map<string, map<string, int>> *graph, vector<string> *ans) {

        if (ticket_cnt == 0) {
            return true;
        }

        for (auto& to : (*graph)[from]) {
            if (to.second) {
                --to.second;
                ans->emplace_back(to.first);
                if (routeHelper(to.first, ticket_cnt - 1, graph, ans)) {
                    return true;
                }
                ans->pop_back();
                ++to.second;
            }
        }
        return false;
    }
};
}

using Solution = method1::Solution;
