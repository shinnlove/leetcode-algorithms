// LeetCode 1743 · 从相邻元素对还原数组 / Restore the Array From Adjacent Pairs · Medium
// 配套笔记  ../LT_1743_数组与哈希_从相邻元素对还原数组.md
// 手算样例 1（参数列表 → 参考结果）  [[[2,1],[3,4],[3,2]]] → [1,2,3,4]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1086
// https://leetcode.cn/problems/restore-the-array-from-adjacent-pairs/
// 哈希表、DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1743.Restore%20the%20Array%20From%20Adjacent%20Pairs/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 先从 ans[0] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
// 相邻对构成一条路径图，两端度数为 $1$。从任一端点沿邻接顺序走即可还原。 建无向邻接表，找到度为 $1$ 的点作为 $ans[0]$，其唯一邻居为 $ans[1]$。之后每个位置取邻居中不等于再前一个的那个。
// 时间复杂度 O(n)，空间复杂度 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1743.Restore%20the%20Array%20From%20Adjacent%20Pairs/README.md
namespace method1 {
class Solution {
public:
    vector<int> restoreArray(vector<vector<int>>& adjacentPairs) {
        int n = adjacentPairs.size() + 1;
        unordered_map<int, vector<int>> g;
        for (auto& e : adjacentPairs) {
            int a = e[0], b = e[1];
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<int> ans(n);
        for (auto& [k, v] : g) {
            if (v.size() == 1) {
                ans[0] = k;
                ans[1] = v[0];
                break;
            }
        }
        for (int i = 2; i < n; ++i) {
            auto v = g[ans[i - 1]];
            ans[i] = v[0] == ans[i - 2] ? v[1] : v[0];
        }
        return ans;
    }
};
}

// 解法 2 · DFS
// 以 dfs(j, i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 方法一按线性邻接递推。也可用 DFS 从度为 $1$ 的端点沿边深入，访问顺序即为还原数组，适合写成递归。
// n 个元素形成一条路径。建邻接表并沿路径访问，期望时间 O(n)，空间 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1743.Restore%20the%20Array%20From%20Adjacent%20Pairs/README.md
namespace method2 {
class Solution {
public:
    vector<int> restoreArray(vector<vector<int>>& adjacentPairs) {
        unordered_map<int, vector<int>> g;
        for (auto& e : adjacentPairs) {
            int a = e[0], b = e[1];
            g[a].emplace_back(b);
            g[b].emplace_back(a);
        }
        int n = adjacentPairs.size() + 1;
        vector<int> ans;
        function<void(int, int)> dfs = [&](int i, int fa) {
            ans.emplace_back(i);
            for (int& j : g[i]) {
                if (j != fa) {
                    dfs(j, i);
                }
            }
        };
        for (auto& [i, v] : g) {
            if (v.size() == 1) {
                dfs(i, 1e6);
                break;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;
