// LeetCode 3605 · 数组的最小稳定性因子 / Minimum Stability Factor of Array · Hard
// 配套笔记  ../LT_3605_二分查找_数组的最小稳定性因子.md
// 手算样例 1（参数列表 → 参考结果）  [[3,5,10],1] → 1
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1881
// https://leetcode.cn/problems/minimum-stability-factor-of-array/
// 二分答案与区间 GCD
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-stability-factor-of-array.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分答案与区间 GCD
// 对候选长度 L 检查每个 L+1 窗口。GCD 大于 1 的坏窗口必须被修改，从左到右选择其右端点可同时覆盖最多后续窗口。
// 时间 O(nlogn * logr)，空间 O(nlogn)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-stability-factor-of-array.cpp
namespace method1 {
// Time:  O(nlogn * logr)
// Space: O(nlogn)

// number theory, binary search, rmq, sparse table, greedy
class Solution {
public:
    int minStable(vector<int>& nums, int maxC) {
        const auto& binary_search_right = [&](int left, int right, const auto& check) {
            while (left <= right) {
                // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
                const int mid = left + (right - left) / 2;
                if (!check(mid)) {
                    right = mid - 1;
                } else {
                    // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                    left = mid + 1;
                }
            }
            return right;
        };

        SparseTable rmq(nums, gcd<int, int>);
        const auto& check = [&](int l) {
            int cnt = 0;
            for (int i = 0; i + l - 1 < size(nums);) {
                if (rmq.query(i, i + l - 1) >= 2) {
                    ++cnt;
                    i += l;
                } else {
                    ++i;
                }
            }
            return cnt > maxC;
        };

        return binary_search_right(1, size(nums), check);
    }

private:
    // Reference: https://cp-algorithms.com/data_structures/sparse-table.html
    class SparseTable {
    public:
        SparseTable(const vector<int>& arr, function<int (int, int)> fn)
         :  fn(fn) {  // Time: O(nlogn) * O(fn) = O(nlogn * logr), Space: O(nlogn)
            const int n = size(arr);
            const int k = __lg(n);
            st.assign(k + 1, vector<int64_t>(n));
            st[0].assign(cbegin(arr), cend(arr));
            for (int i = 1; i <= k; ++i) {
                for (int j = 0; j + (1 << i) <= n; ++j) {
                    st[i][j] = fn(st[i - 1][j], st[i - 1][j + (1 << (i - 1))]);
                }
            }
         }

        int64_t query(int L, int R) const {
            const int i = __lg(R - L + 1);
            return fn(st[i][L], st[i][R - (1 << i) + 1]);  // Time: O(fn) = O(logr)
        }
    
    private:
        vector<vector<int64_t>> st;
        const function<int (int, int)>& fn;
    };
};
}

// 解法 2 · 优化前
// 一个月前，出过类似的题目 3574. 最大子数组 GCD 分数。 看到最小化最大值，想到二分答案。关于二分算法的原理，请看 二分查找 红蓝染色法【基础算法精讲 04】。 原问题转化成一个判定性问题： - 给定上界 $upper$，能否通过至多 $maxC$ 次修改，让 $nums$ 的稳定性因子（最长稳定子数组的长度）不超过 $upper$？ 如果可以做到，说明答案 $≤ upper$（上界可能更小），否则答案 $> upper$（上界必须增大）。这也是为什么我们可以二分答案。 前置知识：LogTrick 入门教程。 遍历 $nums$，遍历到 $nums[i]$ 时，计算以 $i$ 为右端点的所有子数组的最大公因数（GCD）。对于 GCD $≥ 2$ 的以 $i$ 为右端点的最长子数组，如果其长度 $> upper$，那么必须修改。 修改谁呢？ 如果修改 $i$ 左边的元素，那么 $nums[i]$ 可能与后续元素组成不符合要求的子数组。
// 时间复杂度：O(nlog Ulog M)，其中 n 是 nums 的长度，U=max(nums)，M=n/maxC。每次二分是 O(nlog U)。外层循环每次会增加一个区间，这个区间在整个算法过程中，要么合并到其他区间中（消失啦），要么其 GCD 一共减少 O(log U) 次，所以每个区间的 GCD 的计算过程会贡献 O(log U) 个循环次数，所以每次二分的循环次数是 O(nlog U)。 空间复杂度：O(log U)。intervals 的长度为 O(log U)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/160/d/README.md
namespace method2 {
class Solution {
public:
    int minStable(vector<int>& nums, int maxC) {
        int n = nums.size();

        auto check = [&](int upper) -> bool {
            vector<pair<int, int>> intervals; // pair{子数组 GCD，最小左端点}
            int c = maxC;
            for (int i = 0; i < n; i++) {
                int x = nums[i];
                // 计算以 i 为右端点的子数组 GCD
                for (auto& [g, _] : intervals) {
                    g = gcd(g, x);
                }
                // nums[i] 单独一个数作为子数组
                intervals.emplace_back(x, i);

                // 去重（合并 GCD 相同的区间）
                int idx = 1;
                for (int j = 1; j < intervals.size(); j++) {
                    if (intervals[j].first != intervals[j - 1].first) {
                        intervals[idx++] = intervals[j];
                    }
                }
                intervals.resize(idx);

                // intervals 的性质：越靠左，GCD 越小

                // 我们只关心 GCD >= 2 的子数组
                if (intervals[0].first == 1) {
                    intervals.erase(intervals.begin());
                }

                // intervals[0] 的 GCD >= 2 且最长，取其区间左端点作为子数组的最小左端点
                if (!intervals.empty() && i - intervals[0].second + 1 > upper) {
                    if (c == 0) {
                        return false;
                    }
                    c--;
                    intervals.clear(); // 修改后 GCD 均为 1，直接清空
                }
            }
            return true;
        };

        int left = -1, right = n / (maxC + 1);
        while (left + 1 < right) {
            // 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = left + (right - left) / 2;
            (check(mid) ? right : left) = mid;
        }
        return right;
    }
};
}

using Solution = method1::Solution;
