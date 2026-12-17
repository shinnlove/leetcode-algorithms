// LeetCode 207 · 课程表 / Course Schedule · Medium
// 配套笔记  ../LT_0207_图与网格搜索_课程表.md
// 手算样例 1（参数列表 → 参考结果）  [2,[[1,0]]] → true
// 自测  先修关系 [a,b] 表示先读 b 再读 a。没有依赖的课程也要计入总数。
// 07_图与网格搜索 / 02_拓扑排序 · 全局 #11
// https://leetcode.cn/problems/course-schedule/
// 拓扑排序、Cycle Detection (DFS)、Kosaraju 强连通分量判环
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0207.Course%20Schedule/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule.md
// 本版依据题面独立实现
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 拓扑排序
// 先修关系构成有向图，能修完所有课当且仅当图中无环。枚举排列检查约束在课程数较大时不可行。 拓扑排序不断取出入度为 $0$ 的课并减少其后继入度；若全部结点都能入队则无环，否则存在环。 对于本题，我们可以将课程看作图中的节点，先修课程看作图中的边，那么我们可以将本题转化为判断有向图中是否存在环。 具体地，我们可以使用拓扑排序的思想，对于每个入度为 $0$ 的节点，我们将其出度的节点的入度减 $1$，直到所有节点都被遍历到。 如果所有节点都被遍历到，说明图中不存在环，那么我们就可以完成所有课程的学习；否则，我们就无法完成所有课程的学习。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别为课程数和先修课程数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0207.Course%20Schedule/README.md
namespace method1 {
class Solution {
public:
    bool canFinish(int numCourses, vector<vector<int>>& prerequisites) {
        vector<vector<int>> g(numCourses);
        vector<int> indeg(numCourses);
        for (auto& p : prerequisites) {
            int a = p[0], b = p[1];
            // 1. b 是先修课，完成它之后才能减少 a 尚需满足的条件数。
            g[b].push_back(a);
            ++indeg[a];
        }
        queue<int> q;
        for (int i = 0; i < numCourses; ++i) {
            // 2. 此时所有前置条件已满足，可以加入待修课程。
            if (indeg[i] == 0) {
                q.push(i);
            }
        }
        while (!q.empty()) {
            int i = q.front();
            q.pop();
            --numCourses;
            for (int j : g[i]) {
                if (--indeg[j] == 0) {
                    q.push(j);
                }
            }
        }
        // 3. 尚有未完成的课程说明依赖环使它们无法全部解锁。
        return numCourses == 0;
    }
};
}

// 解法 2 · 三色 DFS 判环
// 以 dfs(c) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// Each course is a node, and each prerequisite is a directed edge. You can finish all courses only if there is no cycle in this directed graph. A cycle means: - Course A needs B - B needs C - C needs A So you’re stuck forever. We use DFS with cycle detection: - While doing DFS, keep track of courses in the current recursion path. - If we visit a course already in the current path → cycle found. - If a course has no prerequisi…
// 时间: O(V + E) 空间: O(V + E)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/course-schedule.md
namespace method2 {
class Solution {
    // Map each course to its prerequisites
    unordered_map<int, vector<int>> preMap;
    // Store all courses along the current DFS path
    unordered_set<int> visiting;

public:
    bool canFinish(int numCourses, vector<vector<int>>& prerequisites) {
        for (int i = 0; i < numCourses; i++) {
            preMap[i] = {};
        }
        for (const auto& prereq : prerequisites) {
            preMap[prereq[0]].push_back(prereq[1]);
        }

        for (int c = 0; c < numCourses; c++) {
            if (!dfs(c)) {
                return false;
            }
        }
        return true;
    }

    bool dfs(int crs) {
        if (visiting.count(crs)) {
            // Cycle detected
            return false;
        }
        if (preMap[crs].empty()) {
            return true;
        }

        visiting.insert(crs);
        for (int pre : preMap[crs]) {
            if (!dfs(pre)) {
                return false;
            }
        }
        visiting.erase(crs);
        preMap[crs].clear();
        return true;
    }
};
}

// 解法 3 · Kosaraju 强连通分量判环
// 先按完成时刻保存节点，再沿反图按完成时刻降序收集强连通分量。含至少两个节点的分量或自环都会让课程无法完成。两趟都使用显式栈。
// 时间 O(V+E)，辅助 O(V+E)。
// 本版依据题面独立实现
namespace method3 {
class Solution {
public:
    bool canFinish(int n,vector<vector<int>>& edges){
        vector<vector<int>>g(n),rev(n);for(auto&e:edges){int u=e[1],v=e[0];if(u==v)return false;g[u].push_back(v);rev[v].push_back(u);}
        vector<char>seen(n);vector<int>order,st;
        for(int root=0;root<n;root++){if(seen[root])continue;st.push_back(root);
            while(!st.empty()){int u=st.back();st.pop_back();if(u<0){order.push_back(~u);continue;}
                if(seen[u])continue;seen[u]=1;st.push_back(~u);for(int v:g[u])if(!seen[v])st.push_back(v);}}
        fill(seen.begin(),seen.end(),0);
        for(auto it=order.rbegin();it!=order.rend();++it){int u=*it;if(seen[u])continue;seen[u]=1;for(int v:rev[u])if(!seen[v])return false;}
        return true;
    }
};
}

using Solution = method1::Solution;
