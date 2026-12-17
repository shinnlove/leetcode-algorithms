// LeetCode 2050 · 并行课程 III / Parallel Courses III · Hard
// 配套笔记  ../LT_2050_图与网格搜索_并行课程_III.md
// 手算样例 1（参数列表 → 参考结果）  [3,[[1,3],[2,3]],[3,2,5]] → 8
// 自测  分别画出一条依赖链与一个环。确认每条边的方向，以及没有任何依赖的节点怎样进入流程。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #886
// https://leetcode.cn/problems/parallel-courses-iii/
// 拓扑排序 + 动态规划、深度优先搜索、迭代 DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2050.Parallel%20Courses%20III/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/parallel-courses-iii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 拓扑排序 + 动态规划
// 课程带先修关系与学时，完成时间为最长依赖链上的学时和。 $n ≤ 5 × 10^4$，不能枚举路径。入度为零的课可立即开始，其完成时间为自身学时。 拓扑序下， $f[j] = max(f[j], f[i]+time[j])$，即所有先修都结束后再学 $j$。答案为所有 $f$ 的最大。 队列处理入度，保证每个点在先修齐全后更新一次。 我们首先根据给定的先修课程关系，构建出一个有向无环图，对该图进行拓扑排序，然后根据拓扑排序的结果，使用动态规划求出完成所有课程所需要的最少时间。
// 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 是数组 relations 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2050.Parallel%20Courses%20III/README.md
namespace method1 {
class Solution {
public:
    int minimumTime(int n, vector<vector<int>>& relations, vector<int>& time) {
        vector<vector<int>> g(n);
        vector<int> indeg(n);
        for (auto& e : relations) {
            int a = e[0] - 1, b = e[1] - 1;
            g[a].push_back(b);
            ++indeg[b];
        }
        queue<int> q;
        vector<int> f(n);
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int v = indeg[i], t = time[i];
            if (v == 0) {
                q.push(i);
                f[i] = t;
                // 1. ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                ans = max(ans, t);
            }
        }
        while (!q.empty()) {
            int i = q.front();
            q.pop();
            for (int j : g[i]) {
                // 2. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。
                if (--indeg[j] == 0) {
                    q.push(j);
                }
                // 3. 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[j] = max(f[j], f[i] + time[j]);
                ans = max(ans, f[j]);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 深度优先搜索
// Each course has a duration, and we can take courses in parallel as long as prerequisites are satisfied. The minimum time to finish all courses equals the longest path in the dependency graph, where path length is the sum of course durations along that path. For each course, we need to find the maximum time required to complete it and all its dependent courses. Using DFS with memoization, we compute the total time starting f…
// 时间: O(V + E) 空间: O(V + E)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/parallel-courses-iii.md
namespace method2 {
class Solution {
public:
    unordered_map<int, int> maxTime;
    vector<vector<int>> adj;
    vector<int> time;

    int minimumTime(int n, vector<vector<int>>& relations, vector<int>& time) {
        this->time = time;
        adj.resize(n + 1);

        for (auto& relation : relations) {
            adj[relation[0]].push_back(relation[1]);
        }

        for (int i = 1; i <= n; i++) {
            dfs(i);
        }

        int res = 0;
        for (auto& [key, value] : maxTime) {
            // 1. res 是滚动维护的历史最大值。新候选 value 不能改进时保留原值。
            res = max(res, value);
        }
        return res;
    }

private:
    int dfs(int src) {
        if (maxTime.count(src)) {
            return maxTime[src];
        }

        int res = time[src - 1];
        for (int nei : adj[src]) {
            // 2. res 是滚动维护的历史最大值。新候选 time[src - 1] + dfs(nei) 不能改进时保留原值。
            res = max(res, time[src - 1] + dfs(nei));
        }
        maxTime[src] = res;
        return res;
    }
};
}

// 解法 3 · 迭代 DFS
// The recursive DFS can be converted to an iterative version using an explicit stack. This avoids potential stack overflow for deep recursion and gives more control over the traversal order. We use a two-phase approach: first push a node onto the stack, then when we pop it again after processing its children, we compute its final value. A "processed" flag distinguishes between these two phases.
// 时间: O(V + E) 空间: O(V + E)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/parallel-courses-iii.md
namespace method3 {
class Solution {
public:
    int minimumTime(int n, vector<vector<int>>& relations, vector<int>& time) {
        vector<vector<int>> adj(n);
        for (auto& rel : relations) {
            adj[rel[0] - 1].push_back(rel[1] - 1);
        }

        vector<int> maxTime(n, -1);
        vector<bool> processed(n, false);

        for (int i = 0; i < n; i++) {
            if (maxTime[i] == -1) {
                stack<int> stk;
                stk.push(i);
                while (!stk.empty()) {
                    int node = stk.top(); stk.pop();
                    if (processed[node]) {
                        int best = 0;
                        for (int nei : adj[node]) {
                            // best 是滚动维护的历史最大值。新候选 maxTime[nei] 不能改进时保留原值。
                            best = max(best, maxTime[nei]);
                        }
                        maxTime[node] = time[node] + best;
                    } else {
                        processed[node] = true;
                        stk.push(node);
                        for (int nei : adj[node]) {
                            if (maxTime[nei] == -1) {
                                stk.push(nei);
                            }
                        }
                    }
                }
            }
        }
        return *max_element(maxTime.begin(), maxTime.end());
    }
};
}

using Solution = method1::Solution;
