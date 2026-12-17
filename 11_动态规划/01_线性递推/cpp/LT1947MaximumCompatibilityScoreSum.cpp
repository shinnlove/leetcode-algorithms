// LeetCode 1947 · 最大兼容性评分和 / Maximum Compatibility Score Sum · Medium
// 配套笔记  ../LT_1947_动态规划_最大兼容性评分和.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,1,0],[1,0,1],[0,0,1]],[[1,0,0],[0,0,1],[1,1,0]]] → 8
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1661
// https://leetcode.cn/problems/maximum-compatibility-score-sum/
// 预处理 + 回溯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1947.Maximum%20Compatibility%20Score%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理 + 回溯
// 以 dfs(i + 1, s + g[i][j]) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 学生与导师一一匹配，最大化答案之和。 $m≤ 8$，全排列 $8!$ 可接受，不必费用流。 先算每对学生与导师的相同题数 $g[i][j]$，再回溯分配未使用的导师，记录最大和。 $vis$ 避免重复占用，搜完 $m$ 个学生即更新答案。
// 时间复杂度 O(m!)，空间复杂度 O(m^2)。其中 m 为学生和导师的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1947.Maximum%20Compatibility%20Score%20Sum/README.md
namespace method1 {
class Solution {
public:
    int maxCompatibilitySum(vector<vector<int>>& students, vector<vector<int>>& mentors) {
        int m = students.size();
        int n = students[0].size();
        vector<vector<int>> g(m, vector<int>(m));
        vector<bool> vis(m);
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < m; ++j) {
                for (int k = 0; k < n; ++k) {
                    g[i][j] += students[i][k] == mentors[j][k];
                }
            }
        }
        int ans = 0;
        auto dfs = [&](this auto&& dfs, int i, int s) {
            if (i >= m) {
                // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s);
                return;
            }
            for (int j = 0; j < m; ++j) {
                if (!vis[j]) {
                    vis[j] = true;
                    dfs(i + 1, s + g[i][j]);
                    vis[j] = false;
                }
            }
        };
        dfs(0, 0);
        return ans;
    }
};
}

// 解法 2 · weighted bipartite matching solution
// 时间 O(m^2 * (n + m))，空间 O(m^2)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-compatibility-score-sum.cpp
namespace method2 {
// Time:  O(m^2 * (n + m))
// Space: O(m^2)

// weighted bipartite matching solution
class Solution {
public:
    int maxCompatibilitySum(vector<vector<int>>& students, vector<vector<int>>& mentors) {
        vector<vector<int>> cost(size(students), vector<int>(size(mentors)));
        for (int i = 0; i < size(students); ++i) {
            for (int j = 0; j < size(mentors); ++j) {
                cost[i][j] = -score(students[i], mentors[j]);
            }
        }
        return -hungarian(cost).first;
    }

private:
    int score(const vector<int>& s, const vector<int>& m) {
        int result = 0;
        for (int i = 0; i < size(s); ++i) {
            result += int(s[i] == m[i]);
        }
        return result;
    }

    // Template modified from:
    // https://github.com/kth-competitive-programming/kactl/blob/main/content/graph/WeightedMatching.h
    pair<int, vector<int>> hungarian(const vector<vector<int>> &a) {  // Time: O(n^2 * m), Space: O(n + m)
        if (a.empty()) return {0, {}};
        int n = size(a) + 1, m = size(a[0]) + 1;
        vector<int> u(n), v(m), p(m), ans(n - 1);
        for (int i = 1; i < n; ++i) {
            p[0] = i;
            int j0 = 0; // add "dummy" worker 0
            vector<int> dist(m, numeric_limits<int>::max()), pre(m, -1);
            vector<bool> done(m + 1);
            do { // dijkstra
                done[j0] = true;
                int i0 = p[j0], j1, delta = numeric_limits<int>::max();
                for (int j = 1; j < m; ++j) {
                    if (!done[j]) {
                        auto cur = a[i0 - 1][j - 1] - u[i0] - v[j];
                        if (cur < dist[j]) dist[j] = cur, pre[j] = j0;
                        if (dist[j] < delta) delta = dist[j], j1 = j;
                    }
                }
                for (int j = 0; j < m; ++j) {
                    if (done[j]) u[p[j]] += delta, v[j] -= delta;
                    else dist[j] -= delta;
                }
                j0 = j1;
            } while (p[j0]);
            while (j0) { // update alternating path
                int j1 = pre[j0];
                p[j0] = p[j1], j0 = j1;
            }
        }
        for (int j = 1; j < m; ++j) if (p[j]) ans[p[j] - 1] = j - 1;
        return {-v[0], ans}; // min cost
    }
};
}

// 解法 3 · 动态规划 solution
// 时间 O(m * (n + 2^m))，空间 O(2^m)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-compatibility-score-sum.cpp
namespace method3 {
class Solution {
public:
    int maxCompatibilitySum(vector<vector<int>>& students, vector<vector<int>>& mentors) {
        const auto& nums1 = masks(students);
        const auto& nums2 = masks(mentors);
        vector<pair<int, int>> dp(1 << size(nums2));
        for (int mask = 0; mask < size(dp); ++mask) {
            for (int i = 0, bit = 1; i < size(nums2); ++i, bit <<= 1) {
                if ((mask & bit) == 0) {
                    // 写入 dp[mask | bit] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[mask | bit] = max(dp[mask | bit],
                                         {dp[mask].first + (size(students[0]) - __builtin_popcount(nums1[dp[mask].second] ^ nums2[i])),
                                          dp[mask].second + 1});
                }
            }
        }
        return dp.back().first;
    }

private:
    vector<int> masks(const vector<vector<int>>& vvi) {
        vector<int> result;
        for (const auto& vi : vvi) {
            int mask = 0;
            for (int i = 0, bit = 1; i < size(vi); ++i, bit <<= 1) {
                if (vi[i]) {
                    mask |= bit;
                }
            }
            result.emplace_back(mask);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
