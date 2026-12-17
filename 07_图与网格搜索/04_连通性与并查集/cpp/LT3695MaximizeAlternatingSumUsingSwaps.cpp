// LeetCode 3695 · 交换元素后的最大交替和 / Maximize Alternating Sum Using Swaps · Hard
// 配套笔记  ../LT_3695_图与网格搜索_交换元素后的最大交替和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[[0,2],[1,2]]] → 4
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1994
// https://leetcode.cn/problems/maximize-alternating-sum-using-swaps/
// 连通分量内分配正负位置
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximize-alternating-sum-using-swaps.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 连通分量内分配正负位置
// 交换图的每个连通分量能实现任意排列。偶数下标拿本分量中最大的相应数量，剩余值落在负号上。Java 排序，Python/C++ 使用选择划分。
// Java 时间 O(n log n + m)，空间 O(n+m)。Python/C++ 使用线性期望时间划分，期望 O(n+m)，空间 O(n+m)。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximize-alternating-sum-using-swaps.cpp
namespace method1 {
// Time:  O(n + s)
// Space: O(n + s)

// bfs, flood fill, quick select
class Solution {
public:
    long long maxAlternatingSum(vector<int>& nums, vector<vector<int>>& swaps) {
        vector<vector<int>> adj(size(nums));
        for (const auto& s : swaps) {
            adj[s[0]].emplace_back(s[1]);
            adj[s[1]].emplace_back(s[0]);
        }
        vector<bool> lookup(size(adj));
        const auto& bfs = [&](int u) {
            vector<int> q;
            if (lookup[u]) {
                return q;
            }
            lookup[u] = true;
            q.emplace_back(u);
            for (int i = 0; i < size(q); ++i) {
                for (const auto& v : adj[q[i]]) {
                    if (lookup[v]) {
                        continue;
                    }
                    lookup[v] = true;
                    q.emplace_back(v);
                }
            }
            return q;
        };

        int64_t result = accumulate(cbegin(nums), cend(nums), 0ll);
        for (int u = 0; u < size(nums); ++u) {
            const auto& g = bfs(u);
            if (empty(g)) {
                continue;
            }
            const int l = accumulate(cbegin(g), cend(g), 0, [](const auto& total, const auto& x) {
                return total + x % 2;
            });
            vector<int> arr;
            arr.reserve(size(g));
            for (const auto& i : g) {
                arr.emplace_back(nums[i]);
            }
            nth_element(begin(arr), begin(arr) + l, end(arr));
            result -= 2 * accumulate(cbegin(arr), cbegin(arr) + l, 0ll);
        }
        return result;
    }
};
}

using Solution = method1::Solution;
