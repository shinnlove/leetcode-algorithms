// LeetCode 3645 · 最优激活顺序得到的最大总和 / Maximum Total from Optimal Activation Order · Medium
// 02_双指针 / 01_相向与同向指针 · 全局 #1215
// https://leetcode.cn/problems/maximum-total-from-optimal-activation-order/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3645.Maximum%20Total%20from%20Optimal%20Activation%20Order/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序与哈希计数
// 激活一个元素会占用一个「额度」 $limit$，且同时处于激活状态的个数不能超过该额度。同类 $limit$ 互相竞争。 按 $limit$ 分组后，一组内至多保留 $limit$ 个最大价值：额度就是组的容量。 各组独立，排序后取后缀 $lim$ 个求和。不同额度之间没有交叉约束。
// 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3645.Maximum%20Total%20from%20Optimal%20Activation%20Order/README.md
namespace method1 {
class Solution {
public:
    long long maxTotal(vector<int>& value, vector<int>& limit) {
        unordered_map<int, vector<int>> g;
        int n = value.size();
        for (int i = 0; i < n; ++i) {
            g[limit[i]].push_back(value[i]);
        }
        long long ans = 0;
        for (auto& [lim, vs] : g) {
            // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            sort(vs.begin(), vs.end(), greater<int>());
            for (int i = 0; i < min(lim, (int) vs.size()); ++i) {
                ans += vs[i];
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序, 贪心
// 与首解相比，省去散列表。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(nlogn)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-total-from-optimal-activation-order.cpp
namespace method2 {
// Time:  O(nlogn)
// Space: O(n)

// sort, greedy
class Solution {
public:
    long long maxTotal(vector<int>& value, vector<int>& limit) {
        vector<int> idxs(size(value));
        iota(begin(idxs), end(idxs), 0);
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(begin(idxs), end(idxs), [&](const auto& a, const auto& b) {
            return limit[a] != limit[b] ? limit[a] < limit[b] : value[a] > value[b];
        });
        int64_t result = 0;
        for (int i = 0, cnt = 0, prev = 0; i < size(idxs); ++i) {
            const auto& l = limit[idxs[i]];
            const auto& v = value[idxs[i]];
            if (l != prev) {
                cnt = 0;
                prev = l;
            }
            if (cnt < l) {
                result += v;
                ++cnt;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;
